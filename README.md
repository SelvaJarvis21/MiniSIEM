# 📱 Android Mini-SIEM (Proof of Concept)

A lightweight security event monitor built for Android to track system state changes, configuration drift, and potential unauthorized hardware manipulation in real-time.

## 🚀 What It Does
* **Endpoint Monitoring:** Hooks into Android system broadcasts to monitor critical hardware state transitions.
* **Log Ingestion:** Detects and captures immediate system tweaks, including:
  * Wi-Fi state alterations (On/Off)
  * Bluetooth state adjustments (On/Off)
* **Live Telemetry:** Outputs structured event logs detailing exactly when a hardware boundary was crossed.

## 🧠 System Architecture & Flow
Instead of relying on heavy enterprise agents, this demo showcases how endpoint logging can be achieved locally:
1. **System Tweak:** A hardware setting is toggled (manually or by a background process).
2. **Broadcast Receiver:** The application catches the native Android intent intent system broadcast.
3. **SIEM Log Generation:** The app processes the event packet, assigns a timestamp, and appends it to the running security log dashboard.

## 🛠️ Tech Stack
* **Framework:** Android SDK
* **Language:** Kotlin / Java
* **Core Concepts:** Android Broadcast Receivers, Intent Filters, Local Log Ingestion
