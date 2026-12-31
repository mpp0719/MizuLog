# MizuLog

A daily water intake calculator for Android. Enter your name, age, weight and activity level, and MizuLog tells you how much water to drink each day, with hydration tips for your activity level.

*Mizu* (水) is Japanese for water.

## Features

- Four screens: Splash, Personal Information, Input and Calculate, and Result
- Daily water intake from body weight, shown in millilitres and litres
- Hydration tips that change with the chosen activity level
- Input checks with Toast messages for missing or invalid values
- Material 3 design with light and dark mode that follow the phone's setting
- Edge-to-edge layout that stays clear of the system bars and the keyboard

## How it works

The app uses this formula:

```
daily water intake (ml) = weight (kg) × 35
```

For example, a weight of 68 kg gives 2,380 ml, or about 2.38 litres per day.

> This is a simple estimate, not medical advice.

## Screens

| # | Screen | What it does |
|---|---|---|
| 1 | Splash | Shows the app name, an illustration and a short description. **Get Started** opens the next screen. |
| 2 | Personal Information | Asks for the user's name and age. **START** checks them and continues. |
| 3 | Input and Calculate | Asks for weight and activity level. **CALCULATE** works out the intake. **LOGOUT** returns to the splash screen. |
| 4 | Result | Shows the user's details, the recommended intake and the hydration tips. **BACK** returns to screen 3. **LOGOUT** returns to the splash screen. |

The screens pass values to each other with `Intent` extras. Nothing is saved on the device: logging out closes all screens, which clears the details.

### Input checks

| Field | Rule | Message |
|---|---|---|
| Name | Required | Please enter your name |
| Age | Required, whole number from 1 to 120 | Please enter your age / Please enter a valid age (1 to 120) |
| Weight | Required, from 1 to 500 kg | Please enter your weight / Please enter a valid weight (1 to 500 kg) |
| Activity level | One must be selected | Please select an activity level |

### Activity levels

| Level | Examples | Tip |
|---|---|---|
| Low | Study, office work | Keep a bottle nearby while you work. |
| Moderate | Walking, cycling | Drink more on hot days or long walks. |
| High | Sports, training | Drink extra before and after training. |

## Design

- **Material 3** theme (`Theme.Material3.DayNight.NoActionBar`) with custom colour roles
- **Catppuccin** colour palette: Latte in light mode, Mocha in dark mode
- All illustrations and icons are vector drawables, so they stay sharp at any screen size and change colour with the theme

## Tech stack

| | |
|---|---|
| Language | Kotlin |
| UI | XML layouts with Material Components |
| Min SDK | 28 (Android 9) |
| Target SDK | 36 |
| Compile SDK | 37 |
| Build | Android Gradle Plugin 9.2.1, Gradle 9.4.1 |
| JDK | 21 (Gradle daemon toolchain) |

Main libraries: Material Components, AppCompat, Activity KTX and Core KTX. Versions are in [`gradle/libs.versions.toml`](gradle/libs.versions.toml).

## Project structure

```
app/src/main/
├── java/com/mad_assignment/mizulog/
│   ├── SplashActivity.kt         # Screen 1
│   ├── PersonalInfoActivity.kt   # Screen 2: name and age
│   ├── CalculateActivity.kt      # Screen 3: weight and activity level
│   ├── ResultActivity.kt         # Screen 4: result and tips
│   ├── WaterCalculator.kt        # Formula and ActivityLevel enum
│   └── AppHelpers.kt             # Intent keys, Toast, logout, edge-to-edge
├── res/
│   ├── layout/                   # One layout per screen
│   ├── drawable/                 # Backgrounds, illustrations and icons
│   ├── values/                   # Light colours, strings, theme and styles
│   └── values-night/             # Dark colours
└── AndroidManifest.xml
```

## Getting started

### Requirements

- Android Studio with support for Android Gradle Plugin 9.2
- Android SDK Platform 37
- A device or emulator running Android 9 or later

### Run in Android Studio

1. Clone the repository and open the project folder in Android Studio.
2. Wait for the Gradle sync to finish.
3. Select a device or emulator and click **Run**.

### Build from the command line

```bash
./gradlew assembleDebug   # build the debug APK
./gradlew installDebug    # install it on a connected device
```

The APK is written to `app/build/outputs/apk/debug/`.

## Testing

Manual checks:

1. Leave the name empty and tap **START**. A Toast says "Please enter your name".
2. Enter 68 kg, choose an activity level and tap **CALCULATE**. The result is 2,380 ml (≈ 2.38 litres).
3. Tap **LOGOUT** on the result screen. The app returns to the splash screen.
4. Switch the phone to dark mode. The app changes to the dark colours.

## Branches

Work is done on short-lived branches and merged into `master` through pull requests:

| Prefix | Used for |
|---|---|
| `chore/` | Setup and maintenance |
| `feat/` | New screens and features |
| `docs/` | Documentation |
| `fix/` | Bug fixes |
