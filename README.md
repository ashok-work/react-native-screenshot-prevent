# react-native-screenshot-prevent

A lightweight **React Native native module** to prevent screenshots and detect screenshot/screen recording events.

- 🟢 **Android**: Prevents screenshots & screen recordings (`FLAG_SECURE`) + detects screen recording events  
- 🔵 **iOS**: Prevents app switcher snapshots (blur overlay) + detects screenshots  

---

## ✨ Features

- 🚫 Prevent screenshots & screen recordings on **Android**  
- 📸 Detect screenshots on **iOS**  
- 🎥 Detect screen recording on **Android**  
- 🔒 Blur sensitive content on **iOS** when backgrounded  
- 🛠 Works with both **JavaScript** and **TypeScript**  

---

## 📦 Installation

```sh
npm install react-native-screenshot-prevent
# or
yarn add react-native-screenshot-prevent
```

### iOS Setup

1. Run pod install:
   ```sh
   cd ios && pod install && cd ..
   ```
2. Apple **does not allow blocking screenshots**. On iOS, this library will:
   - Blur your screen when prevention is enabled  
   - Emit events when a screenshot is taken  

### Android Setup

- No extra setup required.  
- This library uses `FLAG_SECURE` to:
  - Prevent screenshots  
  - Block screen recording  
  - Hide app preview in the app switcher  

---

## ⚡ Usage

### JavaScript Example

```js
import ScreenshotPrevent from "react-native-screenshot-prevent";

// Enable protection
ScreenshotPrevent.enable();

// Listen for screenshots (iOS only)
ScreenshotPrevent.addScreenshotListener(() => {
  console.log("📸 Screenshot detected!");
});

// Listen for screen recording (Android only)
ScreenshotPrevent.addRecordingListener((event) => {
  console.log("🎥 Recording status:", event.status);
});
```

### TypeScript Example

```tsx
import React, { useEffect } from "react";
import { View, Text, Alert } from "react-native";
import ScreenshotPrevent, { ScreenshotEvent } from "react-native-screenshot-prevent";

export default function App() {
  useEffect(() => {
    ScreenshotPrevent.enable();

    ScreenshotPrevent.addScreenshotListener((event: ScreenshotEvent) => {
      Alert.alert("⚠️ Screenshot Taken", `At: ${event.timestamp}`);
    });

    ScreenshotPrevent.addRecordingListener((event: ScreenshotEvent) => {
      if (event.status === "started") {
        Alert.alert("⚠️ Screen Recording Started");
      } else {
        Alert.alert("✅ Screen Recording Stopped");
      }
    });

    return () => {
      ScreenshotPrevent.disable();
      ScreenshotPrevent.removeAllListeners();
    };
  }, []);

  return (
    <View style={{ flex: 1, justifyContent: "center", alignItems: "center" }}>
      <Text>Screenshot protection enabled</Text>
    </View>
  );
}
```

---

## 📱 Platform Behavior

| Platform  | Prevent Screenshot | Detect Screenshot | Detect Recording |
|-----------|-------------------|------------------|------------------|
| **Android** | ✅ (`FLAG_SECURE`) | ❌ | ✅ |
| **iOS**     | 🚫 (blur overlay only) | ✅ | ❌ |

---

## 🛠 API

```ts
ScreenshotPrevent.enable(): void
ScreenshotPrevent.disable(): void
ScreenshotPrevent.addScreenshotListener(callback): void
ScreenshotPrevent.addRecordingListener(callback): void
ScreenshotPrevent.removeAllListeners(): void
```

---

## 📌 Notes

- **Android**: Fully blocks screenshots & screen recording.  
- **iOS**: Apple does **not allow blocking screenshots** — instead this library blurs the app UI and detects when screenshots are taken.  

---

## 📜 License

MIT © 2025 Ashok Reddy
