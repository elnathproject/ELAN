# Élan

Élan is an Android timer that measures time in two consecutive phases. You set a countdown; when it reaches zero, a stopwatch starts on its own. The digits are drawn as seven-segment LED figures and fill the whole screen.

## Screenshots

<p>
  <img src="docs/screenshots/1-setup.png" width="200" alt="Setting the countdown">
  <img src="docs/screenshots/2-countdown.png" width="200" alt="Countdown running, digits filling the screen">
  <img src="docs/screenshots/5-settings.png" width="200" alt="Colour settings">
  <img src="docs/screenshots/6-about.png" width="200" alt="About panel">
</p>

From left: setting the countdown; the countdown running, with minutes above seconds in portrait; colour settings; the About panel.

<p>
  <img src="docs/screenshots/4-countdown-landscape.png" width="410" alt="Countdown in landscape">
  <img src="docs/screenshots/3-stopwatch-landscape.png" width="410" alt="Stopwatch in landscape, after the countdown has ended">
</p>

In landscape: the countdown in amber, then the stopwatch in aqua once zero has passed.

## Features

- **Countdown, then stopwatch.** Set the duration in minutes and seconds, or pick a preset (0:10, 0:30, 1:00, 3:00, 5:00, 10:00). At zero the app switches to the stopwatch without any input, with a colour change and a flash.
- **Stopwatch only.** Set the countdown to 0:00 and Start runs the stopwatch straight away, with no flash or sound.
- **Full-screen digits.** In portrait, minutes sit above seconds; in landscape they share a single row. Either way they take the full available height.
- **Foot pedal.** A Bluetooth page-turner pedal, like those used for PDF scores, works as the two buttons: forward is Start, Pause and Resume, back is Reset. Arrow keys, Page Up/Down, Space and Enter are all recognised, so any pedal mode works, as does a Bluetooth keyboard.
- **Silent by default.** Sound starts off every time the app opens. Turn it on with the Sound button at the top to get a double tone and a vibration at zero.
- **Screen stays on** for as long as the app is open.
- **Works offline.** The app does not request internet access and collects no data.
- **Controls out of the way.** While the time is running only the digits are visible; a tap brings the controls back for four seconds.
- **Colour settings.** Choose the digit colour for the countdown and for the stopwatch, from a palette or freely. The defaults are amber for the countdown and aqua for the stopwatch.
- **About.** The "i" icon on the setup screen shows the version and the author.

Time is always computed from the system clock rather than by counting ticks, so it stays accurate even if the phone slows the app down.

## Installing

Every change pushed to the `main` branch triggers an automatic build, which you can follow in the repository's **Actions** tab. Each version tagged `vX.Y` also gets a release with `Elan.apk` on the **Releases** page.

To install it on your phone:

1. Open the Releases page on the phone and download `Elan.apk`.
2. Open the downloaded file. The first time, Android asks you to allow installs from that source (your browser or file manager): allow it.
3. Google Play Protect may warn that the developer is unknown; choose to install anyway.

To update, download the new APK and install it over the old one: the colour settings stay. From version 1.0.7 the app has a new identifier, `com.alessandrociccarelli.elan`, so Android sees it as a different app from versions up to 1.0.6: uninstall the old version first, then install the new one. The colour settings of the old version are not carried over.

## For ensembles: web version

The `web/` folder holds a web version for a group of musicians: a conductor controls one timer from a password-protected page, and the performers follow it full screen on their phones or tablets by opening an address, with no app to install. All displays reach zero together. It runs on ordinary PHP web hosting; see [web/README.md](web/README.md).

## Project structure

- `app/src/main/assets/index.html`: the timer itself, meaning the interface, the digit drawing and the timing logic. It also runs in a desktop or mobile browser for quick testing.
- `app/src/main/java/com/ciccarelli/countdown/MainActivity.kt`: the Android window that hosts the timer full screen, keeps the screen on, handles vibration and opens external links in the browser.
- `app/src/main/AndroidManifest.xml`: name, icon, automatic rotation and permissions (vibration only).
- `.github/workflows/build.yml`: the automatic build on GitHub.
- `web/`: the web version for ensembles (conductor and displays), described in its own README.
- `fastlane/metadata/android/en-US/`: the store listing (title, descriptions, icon, screenshots) used by F-Droid.
- `LICENSE`: the full text of the GNU General Public License, version 3.

## Credits

Designed and built by Alessandro Ciccarelli, [alessandrociccarelli.com](https://alessandrociccarelli.com). © 2026.

## License

Élan is free software, released under the [GNU General Public License, version 3](LICENSE) or, at your option, any later version. You may use, study, change and share it; versions you distribute must remain under the same terms.
