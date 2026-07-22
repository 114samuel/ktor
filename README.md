# Ktor Multiplatform User Fetcher

This is a **Kotlin Multiplatform (KMP)** project that demonstrates networking using **Ktor** and UI sharing with **Compose Multiplatform**. The app fetches a list of users from a mock API and displays them on Android, iOS, and Desktop (JVM).

## Features
- **Shared Networking**: A common Ktor client configuration for all platforms.
- **Platform-Specific Engines**: Uses `OkHttp` for Android, `Darwin` for iOS, and `Apache` for Desktop.
- **Compose Multiplatform UI**: A single UI implementation shared across all platforms with state management.
- **Resource Management**: Implements `DisposableEffect` to properly close network clients.
- **Type-Safe Serialization**: Uses `kotlinx.serialization` to parse JSON API responses.

## Tech Stack
- **Kotlin Multiplatform**
- **Compose Multiplatform**
- **Ktor** (Client, ContentNegotiation, Logging)
- **Kotlinx Serialization**
- **Material 3**

## Project Structure
- `:shared`: Contains the core logic, networking, and UI.
    - `commonMain`: 
        - `com.sam.ktor.App`: Shared UI entry point.
        - `com.sam.ktor.networking`: Ktor client configuration and `expect` engine.
        - `com.sam.ktor.repository`: Data fetching logic.
        - `com.sam.ktor.domain`: `Serializable` data models.
    - `androidMain`, `iosMain`, `jvmMain`: Platform-specific `actual` `HttpClientEngine` implementations.
- `:androidApp`: Android-specific entry point and configuration.
- `:iosApp`: iOS-specific Xcode project and SwiftUI entry point.
- `:desktopApp`: JVM-specific entry point for the Desktop application.

## Getting Started

### Running the Applications
- **Android**: Run the `:androidApp` configuration or use:
  ```bash
  ./gradlew :androidApp:installDebug
  ```
- **Desktop**: Run the `:desktopApp` configuration or use:
  ```bash
  ./gradlew :desktopApp:run
  ```
- **iOS**: Open `iosApp/iosApp.xcworkspace` in Xcode and run the `iosApp` target on a simulator or device.

### API Used
The app fetches data from: `https://jsonplaceholder.typicode.com/users`

---
Built with ❤️ using Kotlin Multiplatform.
