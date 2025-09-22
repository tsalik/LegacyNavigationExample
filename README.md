# Legacy Navigation Example - Android Deep Linking Analysis

A small Android app designed for analyzing legacy deeplinking solutions in old Android codebases.

## Project Structure

This app demonstrates legacy navigation patterns with:

### Activities

- **Activity A** (Java) - `ActivityA.java`
- **Activity B** (Kotlin) - `ActivityB.kt`
- **MainActivity** (Kotlin) - Main launcher with deep link testing

### Fragments

- **Fragment A1** (Java) - `FragmentA1.java`
- **Fragment A2** (Java) - `FragmentA2.java`
- **Fragment B1** (Kotlin) - `FragmentB1.kt`
- **Fragment B2** (Kotlin) - `FragmentB2.kt`

## Deep Linking Setup

The app uses a custom URL scheme: `legacynavigation://example.com/[path]`

### Supported Deep Links

| URL | Destination |
|-----|-------------|
| `legacynavigation://example.com/activity_a` | Activity A |
| `legacynavigation://example.com/activity_a/fragment_a1` | Activity A → Fragment A1 |
| `legacynavigation://example.com/activity_a/fragment_a2` | Activity A → Fragment A2 |
| `legacynavigation://example.com/activity_b` | Activity B |
| `legacynavigation://example.com/activity_b/fragment_b1` | Activity B → Fragment B1 |
| `legacynavigation://example.com/activity_b/fragment_b2` | Activity B → Fragment B2 |

## Testing Deep Links

### From the App

1. Launch the app
2. Use the "Deep Link Testing" buttons on the main screen
3. Observe how the app navigates to specific activities and fragments

### From ADB Command Line

```bash
# Test Activity A with Fragment A1
adb shell am start -W -a android.intent.action.VIEW -d "legacynavigation://example.com/activity_a/fragment_a1" blog.tsalikis.kotlin.legacynavigationexample

# Test Activity B with Fragment B2
adb shell am start -W -a android.intent.action.VIEW -d "legacynavigation://example.com/activity_b/fragment_b2" blog.tsalikis.kotlin.legacynavigationexample
```

### From Browser/External App

You can test deep links by creating an HTML file with links:

```html
<a href="legacynavigation://example.com/activity_a/fragment_a1">Test Deep Link</a>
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
4. **Manual deep link parsing** in `onNewIntent()`
5. **Mixed Java/Kotlin** codebase (common in legacy apps)
6. **Single Activity pattern** with fragment containers

## Architecture Notes

This app intentionally uses legacy patterns for analysis purposes:

- No Navigation Component
- No modern architectural patterns (MVVM, etc.)
- Direct fragment management
- Manual deep link handling
- Mixed language codebase

## Building and Running

1. Open in Android Studio
2. Sync Gradle files
3. Build and run on device/emulator
4. Test deep linking functionality using the provided buttons or ADB commands

## Use Cases for Analysis

This app can help analyze:

- Deep link routing mechanisms in legacy codebases
- Fragment lifecycle management patterns
- Intent handling and data parsing
- Mixed Java/Kotlin navigation patterns
- Legacy architecture migration strategies
