# PreferenceKit Android 🛡️

[![Kotlin](https://img.shields.io/badge/Kotlin-2.1.0-blue.svg?style=flat&logo=kotlin)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Android-API%2024%2B-green.svg?style=flat&logo=android)](https://developer.android.com)
[![Clean Architecture](https://img.shields.io/badge/Architecture-Clean-orange.svg?style=flat)](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
[![License](https://img.shields.io/badge/License-MIT-lightgrey.svg?style=flat)](LICENSE)

**PreferenceKit Android** is a production-ready, highly secure, and architecturally sound boilerplate for managing user preferences in Android applications. It leverages **Jetpack DataStore**, **AES-256 Encryption** via Android KeyStore, and **Kotlin Serialization** to provide a seamless "type-safe and secure" storage experience.

---

## 🌟 Why PreferenceKit?

Managing sensitive data like Auth Tokens, API Keys, or PII (Personally Identifiable Information) in local storage is often an afterthought or involves complex, manual encryption logic. 

**PreferenceKit** solves this by introducing a **"Security-by-Type"** approach. You mark a field as `Secret`, and the library handles the rest—transparently encrypting it before disk write and decrypting it upon read.

### Key Highlights:
-   **Selective Field-Level Encryption**: Encrypt only what needs to be encrypted. Keep non-sensitive data (e.g., UI theme, User ID) as plain-text for performance.
-   **Zero-Boilerplate Security**: No manual `Cipher` calls in your business logic. Just use the `Secret` type.
-   **Hardware-Backed Security**: Uses the **Android KeyStore** to store AES keys, ensuring they never leave the TEE (Trusted Execution Environment).
-   **Predictable State Management**: Implements a strict **MVI (Model-View-Intent)** pattern for the presentation layer.

---

## 🔒 The Magic: The `Secret` Type

The cornerstone of this project is the `Secret` value class. By utilizing a custom `KSerializer`, encryption becomes a property of the data type itself.

```kotlin
@Serializable
data class UserPreferences(
    val token: Secret? = null,        // 🔒 Automatically Encrypted
    val userId: String? = null,       // 📄 Plain Text
    val appTheme: Int = 0             // 📄 Plain Text
)
```

### How it works under the hood:
1.  **Serialization**: When DataStore saves `UserPreferences`, the `SecretSerializer` is triggered for `Secret` fields.
2.  **Encryption**: It fetches the AES key from **KeyStore**, generates a random **IV**, and encrypts the string.
3.  **Storage**: The Base64 encoded `IV + Ciphertext` is stored in the DataStore file.
4.  **Deserialization**: Upon reading, the serializer automatically decrypts the value back into the `Secret` wrapper.

---

## 🏗 Architecture & Flow

This project strictly adheres to **Clean Architecture** principles, ensuring that business logic is decoupled from frameworks and UI.

### Layer Breakdown:
-   **Domain**: 100% Pure Kotlin. Contains `UserPreferences` model, `Repository` interfaces, and granular `UseCases`.
-   **Data**: Implementation of `PreferencesRepository`, DataStore setup, and the `Crypto` engine.
-   **Presentation (MVI)**: 
    -   **State**: Immutable UI state.
    -   **Intent**: User actions transformed into operations.
    -   **Effect**: One-time side effects (Toasts, Navigation).

### Data Flow Diagram:
`UI (Intent)` ➔ `ViewModel` ➔ `UseCase` ➔ `Repository` ➔ `DataStore (SecretSerializer)` ➔ `Encrypted Disk`

---

## 🛠 Tech Stack

-   **Jetpack DataStore**: Modern replacement for SharedPreferences.
-   **Kotlin Serialization**: Type-safe JSON/ProtoBuf serialization.
-   **Dagger Hilt**: Dependency Injection for modularity and testability.
-   **Jetpack Compose**: Declarative UI.
-   **Coroutines & Flow**: Reactive data streams.
-   **Android KeyStore**: Secure cryptographic key management.

---

## 📂 Project Structure

```text
com.ms.datastorepreferenceskit
├── data
│   ├── repository    # PreferencesRepository implementation
│   ├── serializer    # Custom serializers (Secret, UserPreferences)
│   └── util          # Crypto logic (KeyStore & AES)
├── di                # Hilt Modules
├── domain
│   ├── model         # Secret class & Data models
│   ├── repository    # Interface definitions
│   └── use_case      # Business logic (Save, Get, Logout)
├── presentation      # MVI (ViewModel, Contract)
└── ui                # Jetpack Compose UI & Theme
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Ladybug (2024.2.1) or newer.
- JDK 17+
- Min SDK: 24 (Android 7.0)

### Installation
1.  **Clone the Repo**:
    ```bash
    git clone https://github.com/mohit-siddhapura/preferences-kit-android.git
    ```
2.  **Sync Gradle**: Open in Android Studio and let the sync complete.
3.  **Run**: Hit `Run 'app'` to see the demo in action.

### Adding New Fields
1.  Open `UserPreferences.kt`.
2.  Add your field:
    ```kotlin
    val apiKey: Secret? = null // For encryption
    // or
    val isFirstLaunch: Boolean = true // For plain text
    ```
3.  Update `SaveTokenUseCase` or create a new one to update the value.

---

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

---

## 📬 Contact

**Mohit Siddhapura** - [LinkedIn](https://www.linkedin.com/in/mohit-siddhapura/) - [GitHub](https://github.com/mohit-siddhapura)

*Built with ❤️ to make Android storage secure and easy.*
