# Legacy Navigation Example - Android Deep Linking Analysis

A small Android app designed for analyzing legacy deeplinking solutions in old Android codebases.

## Project Structure

This app demonstrates legacy navigation patterns with:

### Activities
- **Activity A** (Java) - `ActivityA.java` - Implements `DeeplinkHandler`
- **Activity B** (Kotlin) - `ActivityB.kt` - Implements `DeeplinkHandler`
- **MainActivity** (Kotlin) - Main launcher with deep link testing

### Fragments
- **Fragment A1** (Java) - `FragmentA1.java`
- **Fragment A2** (Java) - `FragmentA2.java`
- **Fragment B1** (Kotlin) - `FragmentB1.kt`
- **Fragment B2** (Kotlin) - `FragmentB2.kt`

### Architecture Components

- **DeeplinkHandler** - Interface with 6 specific navigation methods
- **DeeplinkHelper** - Centralized routing logic with path switching

## Deep Linking Architecture

The app uses a **3-layer deep linking architecture**:

1. **DeeplinkHelper** - Handles URI parsing and routing logic
2. **DeeplinkHandler Interface** - Defines 6 specific navigation methods
3. **Activity Implementations** - Execute the actual navigation

### DeeplinkHandler Interface

```kotlin
interface DeeplinkHandler {
    fun navigateToActivityA()
    fun navigateToActivityAFragmentA1()
    fun navigateToActivityAFragmentA2()
    fun navigateToActivityB()
    fun navigateToActivityBFragmentB1()
    fun navigateToActivityBFragmentB2()
}
```

### DeeplinkHelper Class

```kotlin
class DeeplinkHelper(
    private val activity: AppCompatActivity,
    private val deeplinkHandler: DeeplinkHandler
) {
    fun handleDeepLink(intent: Intent)
    fun handleDeepLink(uri: Uri)
}
```

The helper contains a comprehensive switch statement for all supported paths:

- `/activity_a` → `navigateToActivityA()`
- `/activity_a/fragment_a1` → `navigateToActivityAFragmentA1()`
- `/activity_a/fragment_a2` → `navigateToActivityAFragmentA2()`
- `/activity_b` → `navigateToActivityB()`
- `/activity_b/fragment_b1` → `navigateToActivityBFragmentB1()`
- `/activity_b/fragment_b2` → `navigateToActivityBFragmentB2()`

## Deep Linking Setup

The app uses a custom URL scheme: `legacynavigation://example.com/[path]`

### Supported Deep Links

| URL                                                     | Destination              | Implementation                                       |
|---------------------------------------------------------|--------------------------|------------------------------------------------------|
| `legacynavigation://example.com/activity_a`             | Activity A               | `navigateToActivityA()`                              |
| `legacynavigation://example.com/activity_a/fragment_a1` | Activity A → Fragment A1 | `navigateToActivityAFragmentA1()`                    |
| `legacynavigation://example.com/activity_a/fragment_a2` | Activity A → Fragment A2 | `navigateToActivityAFragmentA2()`                    |
| `legacynavigation://example.com/activity_b`             | Activity B               | `navigateToActivityB()`                              |
| `legacynavigation://example.com/activity_b/fragment_b1` | Activity B → Fragment B1 | `navigateToActivityBFragmentB1()`                    |
| `legacynavigation://example.com/activity_b/fragment_b2` | Activity A → Fragment A2 | `navigateToActivityBFragmentB2()` **Cross-activity** |

### Special Deep Link Behavior

The deep link `/activity_b/fragment_b2` demonstrates **cross-activity navigation**:
- When triggered, it navigates from Activity B to Activity A
- Automatically loads Fragment A2 in Activity A
- Shows how legacy deep linking can redirect between different activities

## Architecture Benefits

### **Separation of Concerns**

- **DeeplinkHelper**: Handles URI parsing and routing logic
- **DeeplinkHandler**: Defines navigation contract
- **Activities**: Implement specific navigation behavior

### **Type Safety**

- 6 specific methods instead of generic string-based routing
- Compile-time checking of navigation methods
- Clear method signatures for each navigation case

### **Centralized Routing**

- All path switching logic in one place (`DeeplinkHelper`)
- Easy to add new routes or modify existing ones
- Consistent error handling and logging

### **Testability**

- Interface-based design allows easy mocking
- Helper class can be unit tested independently
- Clear dependencies between components

## Testing Deep Links

### From the App
1. Launch the app
2. Use the "Deep Link Testing" buttons on the main screen
3. Observe how the app navigates to specific activities and fragments
4. Test the special B2 → A2 cross-activity navigation

### From ADB Command Line
```bash
# Test Activity A with Fragment A1
adb shell am start -W -a android.intent.action.VIEW -d "legacynavigation://example.com/activity_a/fragment_a1" blog.tsalikis.kotlin.legacynavigationexample

# Test cross-activity navigation (B2 → A2)
adb shell am start -W -a android.intent.action.VIEW -d "legacynavigation://example.com/activity_b/fragment_b2" blog.tsalikis.kotlin.legacynavigationexample
```

### From Browser/External App
You can test deep links by creating an HTML file with links:
```html
<a href="legacynavigation://example.com/activity_a/fragment_a1">Test Deep Link</a>
<a href="legacynavigation://example.com/activity_b/fragment_b2">Test Cross-Activity Link</a>
```

## Fragment Management

Both activities use the legacy `FragmentManager` approach:
- Fragments are added via `FragmentTransaction`
- Uses `replace()` and `addToBackStack()`
- Demonstrates typical legacy fragment management patterns

## Legacy Navigation Patterns Demonstrated

1. **Intent-based navigation** between Activities
2. **FragmentManager** usage for fragment management
3. **Custom URL scheme** deep linking
4. **Interface-based deep link handling** with specific methods
5. **Centralized routing logic** with helper classes
6. **Mixed Java/Kotlin** codebase (common in legacy apps)
7. **Single Activity pattern** with fragment containers
8. **Cross-activity deep link navigation**
9. **Dependency injection** of helper classes

## Architecture Notes

This app demonstrates **modern interface design** applied to **legacy navigation patterns**:

- **Interface-driven architecture** for deep link handling
- **Helper class pattern** for centralized logic
- **Type-safe navigation methods** instead of string-based routing
- **Clear separation of concerns** between parsing and execution
- Mixed language codebase (Java + Kotlin)
- Cross-activity navigation patterns

## Building and Running

1. Open in Android Studio
2. Sync Gradle files
3. Build and run on device/emulator
4. Test deep linking functionality using the provided buttons or ADB commands
5. Pay special attention to the B2 → A2 cross-activity navigation

## Use Cases for Analysis

This app can help analyze:

- **Interface-based deep link handling** architectures
- **Centralized routing patterns** in legacy codebases
- **Helper class patterns** for navigation logic
- **Type-safe navigation** vs string-based routing
- Fragment lifecycle management patterns
- Intent handling and data parsing
- Mixed Java/Kotlin navigation patterns
- Legacy architecture migration strategies
- **Cross-activity navigation patterns**
- **Dependency injection** in legacy Android apps
