# Process Death Demo

This project is a demonstration of different ways to handle state in an Android Jetpack Compose application. It showcases how different approaches behave when it comes to surviving UI recomposition, configuration changes (like screen rotation), and process death.

The application has a single screen with four text fields. Each text field uses a different state management approach. You can type text into each field and then test how the state is preserved or lost in different scenarios.

## State Management Approaches Demonstrated

### 1. `remember { mutableStateOf("") }`

*   **Description:** This is the most basic way to hold state in a Composable function.
*   **Behavior:**
    *   Survives recomposition.
    *   State is **lost** on configuration changes (e.g., screen rotation).
    *   State is **lost** on process death.

### 2. `rememberSaveable { mutableStateOf("") }`

*   **Description:** This is similar to `remember`, but it automatically saves the state to a `Bundle` and restores it after configuration changes or process death.
*   **Behavior:**
    *   Survives recomposition.
    *   Survives configuration changes.
    *   Survives process death.

### 3. `ViewModel` with `MutableStateFlow`

*   **Description:** The state is held in a `ViewModel` using a `MutableStateFlow`. The `ViewModel` itself is retained across configuration changes.
*   **Behavior:**
    *   Survives recomposition.
    *   Survives configuration changes.
    *   State is **lost** on process death because the `ViewModel` instance is destroyed with the process.

### 4. `ViewModel` with `SavedStateHandle`

*   **Description:** The state is held in a `ViewModel` but is persisted and restored using the `SavedStateHandle`. This is the recommended approach for saving UI state that needs to survive process death.
*   **Behavior:**
    *   Survives recomposition.
    *   Survives configuration changes.
    *   Survives process death.

## How to Test

1.  Build and run the app on an Android device or emulator.
2.  Enter some text into each of the four text fields.
3.  **Test configuration change:** Rotate the device or emulator to see which fields retain their text.
4.  **Test process death:**
    *   Press the home button to put the app in the background.
    *   Execute the following adb command: `adb shell am kill com.codeitsolo.processdeathdemo`
    *   Re-open the app from the recent apps list.
    *   Observe which fields have retained their text.
