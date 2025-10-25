import Foundation
import UIKit

@objc(ScreenshotPrevent)
class ScreenshotPrevent: RCTEventEmitter {
  
  private var hasListeners = false

  override static func requiresMainQueueSetup() -> Bool {
    return true
  }

  override func supportedEvents() -> [String]! {
    return ["ScreenshotTaken"]
  }

  override func startObserving() {
    hasListeners = true
    NotificationCenter.default.addObserver(
      self,
      selector: #selector(screenshotTaken),
      name: UIApplication.userDidTakeScreenshotNotification,
      object: nil
    )
  }

  override func stopObserving() {
    hasListeners = false
    NotificationCenter.default.removeObserver(self)
  }

  @objc private func screenshotTaken() {
    if hasListeners {
      sendEvent(withName: "ScreenshotTaken", body: ["timestamp": Date().timeIntervalSince1970])
    }
  }

  @objc
  func enable() {
    DispatchQueue.main.async {
      if let window = UIApplication.shared.windows.first {
        let blurEffect = UIBlurEffect(style: .regular)
        let blurView = UIVisualEffectView(effect: blurEffect)
        blurView.frame = window.bounds
        blurView.tag = 9999
        window.addSubview(blurView)
      }
    }
  }

  @objc
  func disable() {
    DispatchQueue.main.async {
      if let window = UIApplication.shared.windows.first {
        window.viewWithTag(9999)?.removeFromSuperview()
      }
    }
  }
}