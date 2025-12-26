# Lewis - Android Application

Lewis is a modern Android application built using Jetpack Compose, following clean architecture principles. It features a complete authentication flow and a product management system.

## 🚀 Features

- **Authentication System**:
    - User Login with UI state management.
    - Sign-up with OTP verification.
- **Product Management**:
    - Product listing with real-time updates.
    - Loading states and error handling.
    - Ability to add new products (Navigation set up).
- **Modern UI/UX**:
    - Fully built with Jetpack Compose.
    - Material 3 Design components.
    - Responsive layouts with `Scaffold`, `LazyColumn`, and `Box`.
    - Dark mode support (via `LewisTheme`).
- **Networking**:
    - REST API integration using Retrofit.
    - Coroutines and Flow for asynchronous operations.

## 🛠 Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Dependency Injection**: [Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- **Networking**: [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/)
- **JSON Parsing**: [Gson](https://github.com/google/gson) / [Kotlin Serialization](https://kotlinlang.org/docs/serialization.html)
- **Image Loading**: [Coil](https://coil-kt.github.io/coil/)
- **Navigation**: [Compose Navigation](https://developer.android.com/jetpack/compose/navigation)
- **Local Storage**: [DataStore Preferences](https://developer.android.com/topic/libraries/architecture/datastore)
- **Architecture**: MVVM (Model-View-ViewModel)

## 📁 Project Structure

The project follows a standard modular package structure:

- `data`: Contains API definitions (Retrofit), DTOs (Data Transfer Objects), and Repository implementations.
- `di`: Hilt modules for dependency injection.
- `ui`:
    - `screens`: Feature-based Composable screens (Auth, Dashboard/Product).
    - `components`: Reusable UI components (AppButton, AppText, etc.).
    - `theme`: Theme definitions (Color, Type, Shape).
    - `navigation`: Navigation graph and route definitions.
- `utils`: Utility classes and extension functions.

## 🏁 Getting Started

### Prerequisites

- Android Studio Ladybug or newer.
- JDK 17+.
- Android SDK 24+ (Min SDK).

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/Chaos10001/Lewis-Mobile-app.git
   ```
2. Open the project in Android Studio.
3. Sync Project with Gradle Files.
4. Run the app on an emulator or a physical device.

## 🏗 Build

To build the project, run:
```bash
./gradlew assembleDebug
```

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.
