# DataStorePreferencesKit 🛡️

A production-ready, highly secure, and architecturally sound Android boilerplate for managing user preferences using **Jetpack DataStore**, **AES Encryption**, and **Clean Architecture**.

This project demonstrates industry-standard practices for handling sensitive data (like Auth Tokens) alongside non-sensitive data, all while maintaining a scalable **MVI (Model-View-Intent)** presentation layer.

---

## 🚀 Key Features

-   **Selective Field-Level Encryption**: Encrypt only sensitive data (Tokens, API Keys) while keeping non-sensitive data (User IDs, App Settings) as plain-text for performance and easy debugging.
-   **Automated Security**: Uses a custom `KSerializer` and Kotlin **Value Classes** to handle encryption/decryption automatically based on data types.
-   **Clean Architecture**: Strict separation of concerns across `Domain`, `Data`, and `Presentation` layers.
-   **MVI Pattern**: Predictable state management using `StateFlow` for UI state and `Channels` for one-time side effects.
-   **Hilt Dependency Injection**: Fully decoupled components with automated lifecycle management.
-   **Android KeyStore Integration**: AES encryption keys are stored securely in the hardware-backed Android KeyStore.
-   **Boilerplate Ready**: Designed to be dropped into any new project to set up secure local storage in minutes.

---

## 🛠 Tech Stack

-   **Language**: Kotlin (2.1.0)
-   **UI**: Jetpack Compose
-   **DI**: Dagger Hilt
-   **Storage**: Jetpack DataStore (Type-safe via Kotlin Serialization)
-   **Serialization**: Kotlinx Serialization
-   **Security**: AES/CBC/PKCS7Padding via Android KeyStore
-   **Async**: Kotlin Coroutines & Flow

---

## 🏗 Architecture Overview

The project follows the **Clean Architecture** principles to ensure the business logic is independent of UI and Frameworks:

1.  **Domain Layer**: Contains the `UserPreferences` model, `Repository` interfaces, and granular `UseCases`. Pure Kotlin, no Android dependencies.
2.  **Data Layer**: Implements the Repository, handles DataStore serialization, and manages the `Crypto` logic.
3.  **Presentation Layer (MVI)**: 
    -   **State**: Single source of truth for the UI.
    -   - **Intent**: User actions (e.g., `SaveToken`, `Logout`) dispatched to the ViewModel.
    -   - **Effect**: Side-effects like Toast messages or Navigation.

---

## 🔒 Security Implementation: The "Secret" Type

One of the standout features of this project is the `Secret` value class. It allows developers to mark any field as sensitive by simply changing its type.

```kotlin
@Serializable
data class UserPreferences(
    val token: Secret? = null,        // Automatically Encrypted 🔒
    val userId: String? = null,       // Plain Text (Searchable/Debuggable) 📄
    val appTheme: Int = 0             // Plain Text 📄
)
```

The `SecretSerializer` intercepts the serialization process to perform AES encryption before writing to the disk, ensuring that even if a device is compromised, the sensitive data remains unreadable.

---

## 🌐 Real-World Usage: Auth Interceptor

When using this pattern with networking libraries like Retrofit/OkHttp, you can easily access the decrypted token in an `Interceptor`:

```kotlin
class AuthInterceptor @Inject constructor(
    private val repository: PreferencesRepository
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        // Retrieve preferences synchronously (Interceptor runs on background thread)
        val preferences = runBlocking { repository.getPreferences().first() }
        
        // Simply access .value - it's already decrypted for you!
        val token = preferences.token?.value 

        val request = chain.request().newBuilder().apply {
            token?.let { addHeader("Authorization", "Bearer $it") }
        }.build()

        return chain.proceed(request)
    }
}
```

---

## 📖 How to Use

### 1. Define your Preferences
Add fields to `UserPreferences.kt`. Use `Secret` for sensitive data and `String/Int/Boolean` for others.

### 2. Inject the Use Case
```kotlin
class MyViewModel @Inject constructor(
    private val saveTokenUseCase: SaveTokenUseCase
) : ViewModel() {
    fun onSave(token: String) {
        viewModelScope.launch {
            saveTokenUseCase(token, secretKey = "...")
        }
    }
}
```

### 3. Partial Clear (Logout)
The project includes a `LogoutUseCase` that demonstrates how to clear session data while preserving local settings like `appTheme`.

---

## 📈 Portfolio & Professional Value
This project demonstrates a senior-level understanding of:
- **Security First Design**: Implementing encryption at the architectural level rather than as an afterthought.
- **Performance Optimization**: Avoiding unnecessary CPU cycles by not encrypting non-sensitive data.
- **Modern UI Patterns**: Using MVI to create a robust and testable UI.
- **Boilerplate Efficiency**: Creating reusable code that accelerates the development lifecycle.

---

## 📥 Installation

1. Clone the repository.
2. Ensure you have Android Studio Ladybug or newer.
3. Sync Gradle and run the `:app` module.

---

**Developed with ❤️ by Mohit**
*Feel free to use this boilerplate in your projects or reach out for collaborations!*
