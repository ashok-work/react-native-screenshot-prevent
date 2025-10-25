declare module "react-native-screenshot-prevent" {
  export interface ScreenshotEvent {
    timestamp?: number;
    status?: "started" | "stopped";
  }

  interface ScreenshotPrevent {
    enable(): void;
    disable(): void;
    addScreenshotListener(callback: (event: ScreenshotEvent) => void): void;
    addRecordingListener(callback: (event: ScreenshotEvent) => void): void;
    removeAllListeners(): void;
  }

  const ScreenshotPrevent: ScreenshotPrevent;
  export default ScreenshotPrevent;
}