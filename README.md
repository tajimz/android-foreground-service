
---

# Android Foreground Service Example

This project demonstrates how to implement an **Android Foreground Service** — a service that can continue running even when the app is in the background or killed.

It is designed as a **learning example** for developers who want to understand, experiment with, or copy foreground service implementation in their own projects.

---

## Overview

* Uses a **foreground service** to perform operations continuously.
* Includes a **persistent notification**, required for foreground services.
* Demonstrates how to handle **media playback** in the background.
* Handles **modern Android permissions** (Android 13+ notifications, Android 15+ foreground service types).
* Shows proper **MediaPlayer lifecycle management**.

---

## Key Concepts Covered

* Creating a foreground service using `startForeground()`.
* Creating a **notification channel** for foreground service notifications.
* Using `MediaPlayer` in a service to stream audio.
* Properly stopping foreground services with `stopForeground(true)` and `stopSelf()`.
* Handling Android runtime notification permissions (`POST_NOTIFICATIONS`) for Android 13+.
* Using **foreground service type permissions** (`FOREGROUND_SERVICE_MEDIA_PLAYBACK`) for Android 15+.

---

## How to Use

1. Open this project in **Android Studio**.
2. Add necessary permissions in `AndroidManifest.xml`:

```xml
<uses-permission android:name="android.permission.INTERNET"/>
<uses-permission android:name="android.permission.POST_NOTIFICATIONS"/>
<uses-permission android:name="android.permission.FOREGROUND_SERVICE_MEDIA_PLAYBACK"/>
```

3. Build and run on an Android device (API 29+ recommended).
4. Enter a music URL (or any media stream) and tap **Start** to launch the foreground service.
5. The service will continue running in the background with a persistent notification.
6. Tap **Stop** to stop the service and remove the notification.

---

## Learning Goals

This project is intended to help developers:

* Understand the **foreground service lifecycle**.
* Learn how to **display and update persistent notifications**.
* Properly manage **background audio playback**.
* Follow **modern Android permission requirements**.
* Implement safe start/stop logic for services.

---

## Notes

* This is **example code** for learning purposes — not intended for production release.
* Focus is on **foreground service implementation**, not the music player itself.
* Users can **modify or copy** this code to experiment with other types of foreground services.

---

