import { NativeModules, NativeEventEmitter } from "react-native";

const { ScreenshotPrevent } = NativeModules;
const eventEmitter = new NativeEventEmitter(ScreenshotPrevent);

export default {
  enable: () => ScreenshotPrevent.enable(),
  disable: () => ScreenshotPrevent.disable(),
  addScreenshotListener: (callback) => eventEmitter.addListener("ScreenshotTaken", callback),
  addRecordingListener: (callback) => eventEmitter.addListener("ScreenRecording", callback),
  removeAllListeners: () => {
    eventEmitter.removeAllListeners("ScreenshotTaken");
    eventEmitter.removeAllListeners("ScreenRecording");
  },
};