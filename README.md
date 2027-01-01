<a id="top"></a>

# Daymark

<img alt="Logo" src="assets/images/ic_launcher_web.webp" width="120" height="120" />

![Continuous Integration](https://github.com/ASPTechInc/Daymark/actions/workflows/ci.yml/badge.svg)

[![Open Source](https://img.shields.io/badge/Open%20Source-MIT%20License-green.svg)](LICENSE)

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Screenshots](#screenshots)
- [Requirements](#requirements)
- [Setup and installation](#setting-up-and-running-the-kotlin-android-application)
- [Running the application](#running-the-application)
- [Testing the application](#testing-the-application)
- [Releasing the application](#releasing-the-application)
- [Application usage](#application-usage)
- [F-Droid Metadata](#f-droid-metadata)
- [Contributing](#contributing)
- [Licence](#licence)
- [Other projects](#other-projects)
- [Support](#support)

---

[⬇️ Go to bottom](#bottom)

## Overview

Daymark is a free open source (FOSS) Android application written in Kotlin that counts the number of
days since or until a given date for events. It is released under the [MIT licence](#licence).

It builds on the original
[Count The Days Android application](https://github.com/sreich/android-count-the-days)
created by [sreich](https://github.com/sreich) by preserving the foundation of the
original project while introducing modern enhancements like Material 3, widgets and advanced
notifications.

---

## Features

|     | Feature                   | Description                                                                         |
| --- | :------------------------ | :---------------------------------------------------------------------------------- |
| ✅   | **Activity tracking**     | Create day counters for activities, events, milestones and reminders.               |
| ✅   | **Date range support**    | Optional end dates to track durations in addition to single-day events.             |
| ✅   | **Relative time display** | View time as "3 weeks ago" or "in 2 months" based on your preferences.              |
| ✅   | **Home screen widgets**   | **1x1 Quick add** for fast entry and **4x4 list** to view all counters at a glance. |
| ✅   | **Rich notifications**    | Get notified on your device the moment an activity reaches its end date.            |
| ✅   | **Data sovereignty**      | Export your data to human-readable **CSV** or technical **JSON** formats.           |
| ✅   | **Flexible viewing**      | Switch between **List** and **Grid** layouts to suit your style.                    |
| ✅   | **Privacy lock**          | Protect your data with an optional **Application PIN** (between 4 and 16 digits).   |
| ✅   | **Organisation**          | Use **Categories** and **Tags** to keep your activities organised.                  |
| ✅   | **Reorder & sort**        | Manually **drag-and-drop** activities or sort them alphabetically.                  |
| ✅   | **Quick item actions**    | Edit, duplicate, share, archive and delete via simple menus.                        |
| ✅   | **Modern UI**             | Full **Material 3** interface with support for **Dynamic Colour** and Dark Mode.    |
| ✅   | **Offline-first**         | No tracking, no ads and no internet connection required for core features.          |

### Future features

- **Translation support**: Community-driven localisations for non-English speakers.

---

## Screenshots

### Dark mode

|                          **Landing screen**                         |                              **Activity menu actions**                              |                          **Activity list widget**                         |                   **Application lock screen**                    |
| :-----------------------------------------------------------------: | :---------------------------------------------------------------------------------: | :-----------------------------------------------------------------------: | :--------------------------------------------------------------: |
| <img src="assets/screenshots/dark-theme/landing-screen-dark.png" /> | <img src="assets/screenshots/dark-theme/activity-dialogue-menu-actions-dark.png" /> | <img src="assets/screenshots/dark-theme/widget-activity-list-dark.png" /> | <img src="assets/screenshots/dark-theme/lock-screen-dark.png" /> |

|                        **New activity screen (1)**                        |                        **New activity screen (2)**                        |                        **Edit activity screen (1)**                        |                        **Edit activity screen (2)**                        |
|:-------------------------------------------------------------------------:|:-------------------------------------------------------------------------:|:--------------------------------------------------------------------------:|:--------------------------------------------------------------------------:|
| <img src="assets/screenshots/dark-theme/new-activity-screen1-dark.png" /> | <img src="assets/screenshots/dark-theme/new-activity-screen2-dark.png" /> | <img src="assets/screenshots/dark-theme/edit-activity-screen1-dark.png" /> | <img src="assets/screenshots/dark-theme/edit-activity-screen2-dark.png" /> |

|                        **Search activities**                         |                        **Filter activities**                         |                         **Sort by dialogue**                          |                              **Manage categories**                              |                              **Manage tags**                              |
|:--------------------------------------------------------------------:|:--------------------------------------------------------------------:|:---------------------------------------------------------------------:|:-------------------------------------------------------------------------------:|:-------------------------------------------------------------------------:|
| <img src="assets/screenshots/dark-theme/search-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/filter-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/sort-by-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/manage-categories-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/manage-tags-dialogue-dark.png" /> |

|                              **Date calculator**                              |                              **Days calculator**                              |                                **Time unit dialogue**                                |                         **Device notification**                          |
|:-----------------------------------------------------------------------------:|:-----------------------------------------------------------------------------:|:------------------------------------------------------------------------------------:|:------------------------------------------------------------------------:|
| <img src="assets/screenshots/dark-theme/date-calculator-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/days-calculator-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/time-unit-notification-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/device-notification-dark.png" /> |

|                        **Settings screen (1)**                        |                        **Settings screen (2)**                        |                        **Settings screen (3)**                        |                        **Settings screen (4)**                        |
|:---------------------------------------------------------------------:|:---------------------------------------------------------------------:|:---------------------------------------------------------------------:|:---------------------------------------------------------------------:|
| <img src="assets/screenshots/dark-theme/settings-screen1-dark.png" /> | <img src="assets/screenshots/dark-theme/settings-screen2-dark.png" /> | <img src="assets/screenshots/dark-theme/settings-screen3-dark.png" /> | <img src="assets/screenshots/dark-theme/settings-screen4-dark.png" /> |

|                        **Settings screen (5)**                        |                          **Set theme dialogue**                         |                     **Application layout dialogue**                      |                    **Set application PIN dialogue**                   |
| :-------------------------------------------------------------------: | :---------------------------------------------------------------------: | :----------------------------------------------------------------------: | :-------------------------------------------------------------------: |
| <img src="assets/screenshots/dark-theme/settings-screen5-dark.png" /> | <img src="assets/screenshots/dark-theme/set-theme-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/app-layout-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/set-pin-dialogue-dark.png" /> |

|                          **Storage & backup**                         |                              **Clear all activities**                              |                      **Reset application dialogue**                     |                      **Application updater dialogue**                     |
| :-------------------------------------------------------------------: | :--------------------------------------------------------------------------------: | :---------------------------------------------------------------------: | :-----------------------------------------------------------------------: |
| <img src="assets/screenshots/dark-theme/storage-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/clear-all-activities-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/reset-app-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/app-updater-dialogue-dark.png" /> |

|                         **Changelog dialogue**                          |                              **OS licence dialogue**                              |                         **Application version dialogue**                          | |
|:-----------------------------------------------------------------------:|:---------------------------------------------------------------------------------:|:-------------------------------------------------------------------------:|:-:|
| <img src="assets/screenshots/dark-theme/changelog-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/open-source-licence-dialogue-dark.png" /> | <img src="assets/screenshots/dark-theme/app-version-dialogue-dark.png" /> | |

### Light mode

|                           **Landing screen**                          |                               **Activity menu actions**                               |                           **Activity list widget**                          |                    **Application lock screen**                     |
| :-------------------------------------------------------------------: | :-----------------------------------------------------------------------------------: | :-------------------------------------------------------------------------: | :----------------------------------------------------------------: |
| <img src="assets/screenshots/light-theme/landing-screen-light.png" /> | <img src="assets/screenshots/light-theme/activity-dialogue-menu-actions-light.png" /> | <img src="assets/screenshots/light-theme/widget-activity-list-light.png" /> | <img src="assets/screenshots/light-theme/lock-screen-light.png" /> |

|                         **New activity screen (1)**                         |                         **New activity screen (2)**                         |                         **Edit activity screen (1)**                         |                         **Edit activity screen (2)**                         |
|:---------------------------------------------------------------------------:|:---------------------------------------------------------------------------:|:----------------------------------------------------------------------------:|:----------------------------------------------------------------------------:|
| <img src="assets/screenshots/light-theme/new-activity-screen1-light.png" /> | <img src="assets/screenshots/light-theme/new-activity-screen2-light.png" /> | <img src="assets/screenshots/light-theme/edit-activity-screen1-light.png" /> | <img src="assets/screenshots/light-theme/edit-activity-screen2-light.png" /> |

|                         **Search activities**                          |                         **Filter activities**                          |                          **Sort by dialogue**                           |                               **Manage categories**                               |                               **Manage tags**                               |
|:----------------------------------------------------------------------:|:----------------------------------------------------------------------:|:-----------------------------------------------------------------------:|:---------------------------------------------------------------------------------:|:---------------------------------------------------------------------------:|
| <img src="assets/screenshots/light-theme/search-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/filter-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/sort-by-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/manage-categories-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/manage-tags-dialogue-light.png" /> |

|                               **Date calculator**                               |                               **Days calculator**                               |                          **Time unit dialogue**                           |                          **Device notification**                           |
|:-------------------------------------------------------------------------------:|:-------------------------------------------------------------------------------:|:-------------------------------------------------------------------------:|:--------------------------------------------------------------------------:|
| <img src="assets/screenshots/light-theme/date-calculator-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/days-calculator-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/time-unit-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/device-notification-light.png" /> |

|                         **Settings screen (1)**                         |                         **Settings screen (2)**                         |                         **Settings screen (3)**                         |                         **Settings screen (4)**                         |
|:-----------------------------------------------------------------------:|:-----------------------------------------------------------------------:|:-----------------------------------------------------------------------:|:-----------------------------------------------------------------------:|
| <img src="assets/screenshots/light-theme/settings-screen1-light.png" /> | <img src="assets/screenshots/light-theme/settings-screen2-light.png" /> | <img src="assets/screenshots/light-theme/settings-screen3-light.png" /> | <img src="assets/screenshots/light-theme/settings-screen4-light.png" /> |

|                         **Settings screen (5)**                         |                           **Set theme dialogue**                          |                      **Application layout dialogue**                       |                       **Set application PIN dialogue**                      |
| :---------------------------------------------------------------------: | :-----------------------------------------------------------------------: | :------------------------------------------------------------------------: | :-------------------------------------------------------------------------: |
| <img src="assets/screenshots/light-theme/settings-screen5-light.png" /> | <img src="assets/screenshots/light-theme/set-theme-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/app-layout-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/set-app-pin-dialogue-light.png" /> |

|                           **Storage & backup**                          |                               **Clear all activities**                               |                       **Reset application dialogue**                      |                       **Application updater dialogue**                      |
| :---------------------------------------------------------------------: | :----------------------------------------------------------------------------------: | :-----------------------------------------------------------------------: | :-------------------------------------------------------------------------: |
| <img src="assets/screenshots/light-theme/storage-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/clear-all-activities-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/reset-app-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/app-updater-dialogue-light.png" /> |

|                          **Changelog dialogue**                           |                               **OS licence dialogue**                               |                          **Application version dialogue**                           | |
|:-------------------------------------------------------------------------:|:-----------------------------------------------------------------------------------:|:---------------------------------------------------------------------------:|:-:
| <img src="assets/screenshots/light-theme/changelog-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/open-source-licence-dialogue-light.png" /> | <img src="assets/screenshots/light-theme/app-version-dialogue-light.png" /> | |

### Retake the screenshots

After changing the interface, run this to replace the screenshots:

```bash
./scripts/take_screenshots.sh
```

It installs the debug build on an Android emulator, opens every screen and removes the application afterwards.
It needs the Android SDK, Python 3 and Pillow (`python3 -m pip install Pillow`).
If a screen is added or renamed, update the list in [`scripts/screenshots_app.py`](scripts/screenshots_app.py).

The picture of the activity list widget has to be taken by hand, because only a person can put a widget on the
home screen.

---

## Requirements

- Kotlin
- Java 17+
- Room database (SQLite)

---

## Setting up and running the Kotlin Android application

### 1. Install Java (JDK)

Recommended: Install a standalone JDK (17+ recommended) or use the one bundled with Android Studio.

```bash
java -version
```

### 2. Install Android Studio

Download and install Android Studio from https://developer.android.com/studio. Ensure the Android
SDK, Platform Tools and Emulator are selected during setup.

### 3. Configure Android SDK paths (optional)

Add the Android SDK environment variables.

Example for Linux/macOS:

```bash
export ANDROID_HOME=$HOME/Android/Sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools
export PATH=$PATH:$ANDROID_HOME/emulator
```

Verify:

```bash
adb --version
```

---

## Running the application

### Using Android Studio

1. Clone the repository: `git clone https://github.com/ASPTechInc/Daymark.git`
2. Open the project and wait for Gradle sync to complete.
3. Select a device and click **Run ▶**.

### Using the command line

```bash
./gradlew assembleDebug
./gradlew installDebug
adb shell monkey -p com.asptechinc.daymark 1
```

### Using VS Code launch.json

VS Code can be downloaded from https://code.visualstudio.com/download.

#### Install VS Code extensions

- [Kotlin (by JetBrains or the Kotlin Language extension)](https://marketplace.visualstudio.com/items?itemName=fwcd.kotlin)
- [Extension Pack for Java (Microsoft)](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)

#### Launch application

1. Open VS Code command palette using `Ctrl` + `Shift` + `P`.

   Then, click **Debug: Select and Start Debugging** or click the dropdown menu next to the green ▶
   Run button (upper-left)

2. Pick any of the following launch configurations from the list:
    - **Run Android application (emulator)**

      > This calls the **Launch Android application (emulator)** task, which will start the emulator and run
      > the application.

    - **Run Android application (connected device)**

      > This calls the **Launch Android application (connected device)** task, which will run the application on a
      > connected device.

    - **Run Android application (automatically detect device)**

      > This calls the **Launch Android application (auto)** task, which will run the application on an
      > automatically detected device.

    - **Stop Android emulator**

      > This calls the **Stop Android emulator** task, which will stop the running emulator.

3. To stop the server, press `Ctrl` + `C` in the terminal or click the red square stop button in the
   debug panel.

---

## Testing the application

```bash
./gradlew :app:testDebugUnitTest     # Local unit tests
./gradlew connectedDebugAndroidTest  # Instrumented device tests

# Check for warnings (optional)
./gradlew :app:help --warning-mode all
```

---

## Releasing the application

This project uses GitHub Actions for automated releases. Pushing a tag matching `v*` to the `main`
branch will trigger a build and create a draft release with signed APKs.

---

## Application usage

### Home screen widgets

Daymark provides two widgets to keep your milestones visible without opening the application:

- **Quick add (1x1)**: Tapping this opens the application directly to the "New Activity" screen.
- **Activity list (4x4)**: Displays a scrollable list of your active counters with their relative
  time.

### Creating & Editing activities

- Click the **Floating action button (+)** to create a new activity.
- Enter a name, optional notes and choose a start date.
- Choose an end date if the activity has one. **Clear** removes it again.
- Use the **Ellipsis (⋮)** on any activity card to access the **Edit** screen.

### Activity actions

- **Long Press**: activates rearrange mode. Drag items to change their position in the list. Tap the
  tick in the top bar or go back to finish.
- **Menu Options**:
    - **Duplicate**: creates a copy of an existing activity and places it directly before the original.
    - **Share**: exports the details of an activity as plain text to other applications.
    - **Archive**: Hide completed activities from the main list.
    - **Reset**: Set the start date to "Now" and clear the end date.

### Search & Filtering

Use the top toolbar to find specific activities:

- **Search**: Search by activity name.
- **Filter**: Narrow down the list by category, month, year or status (archived or completed).
- **Sort**: Toggle between manual reordering and sorting by name, category or date. Dragging an
  activity changes the list back to the manual order.

The filter and sort order stay on when you close the application.

### Notifications

You can enable or disable notifications for activities with end dates in **Settings > General**. If
enabled, Daymark will alert you the moment an activity reaches its scheduled completion.

---

## Data storage & Backup

- **JSON backup**: A full technical backup of your database, perfect for restoring data on a new
  device. It includes the filter and sort order of the activity list, which are applied again on
  import.
- **CSV export**: A human-readable export that allows you to view your data in spreadsheet software
  like Google Sheets or LibreOffice.
- **Privacy**: All data remains on your device. Daymark does not use cloud storage or third-party
  analytics.

---

## F-Droid Metadata

This project includes [Fastlane](https://docs.fastlane.tools/getting-started/android/metadata/)
compatible metadata. This ensures that the application's listing, descriptions and changelogs are
maintained directly within source control for FOSS repository compatibility.

Location: `fastlane/metadata/android/en-GB/`

---

## Resources

*Naming convention for resource files*

- **`activity_`**: Entire screen layouts.
- **`fragment_`**: Entire fragment screen
- **`item_`**: Individual list item layouts.
- **`view_`**: Reusable UI components.
- **`row_`**: One row in a list
- **`dialogue_`**: Custom dialogue layouts.

---

## Contributing

Contributions are welcome! Please read [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines on code
style, testing and PR submission.

For useful notes, refer to [DEVELOPER_NOTES.md](docs/DEVELOPER_NOTES.md)

---

## Licence

The project is open-source under the [MIT Licence](LICENSE).

---

## Other projects

View the [other projects by ASPTechnologies Incorporation](docs/FOSS_PROJECTS.md) on GitHub.

---

## Support

Developed by [**ASPTechnologies Incorporation**](https://github.com/ASPTechInc 'GitHub ASPTechInc').
If you find Daymark useful,
consider [Supporting the Developer](https://www.buymeacoffee.com/asptechinc). Daymark is and will
always be ad-free.

[!["Buy Me A Coffee"](https://www.buymeacoffee.com/assets/img/custom_images/orange_img.png)](https://buymeacoffee.com/asptechinc)

[🔝 Back to top](#top)

<a id="bottom"></a>
