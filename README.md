# SparkyRooms

**A tablet-first Muse smart display, built for big screens, clear text and tap-to-talk that actually works.**

SparkyRooms is a fork of [MuseRooms](https://github.com/muserooms/android). It keeps the official Muse Gadget SDK connection, pairing and "Hey Muse" voice route, and reworks the experience around a large Android tablet used as a room display or screensaver.

No widgets. No quick actions. No blurred swipe card trapping you away from the conversation. Just the room, big Talk and Type buttons, captions, and a screensaver that can start while the tablet is unplugged.

> **Status: v1.1, first build.** The APK is debug-signed and has not yet been fully device-tested. Install it beside MuseRooms, not instead of it, until it has proved itself on your tablet.

## Download

### [Download SparkyRooms v1.1 APK](https://github.com/ImTheRealMark/sparkyrooms/releases/tag/v1.1)

- **Version:** 1.0
- **Package:** `io.github.sparkyrooms`
- **Size:** about 16 MB
- **Signing:** debug-signed first build
- **SHA-256:** `ab5eb96190dafd8bdc90abcbf166a2f18f6a17b4b02a77f4ee6b9a58ad8562af`
- **Installs beside:** the original MuseRooms app, so the original stays available as a rollback

Android may warn that the APK came from outside an app store. That is expected for a direct GitHub release. Only install it if you downloaded it from this repository's Releases page, and check the SHA-256 above if you want to verify the file.

## What SparkyRooms changes

### Tap to talk, fixed

The upstream tap target was effectively limited to the character area. Taps elsewhere could pan sideways into a widget or Talk card instead of starting a conversation.

SparkyRooms changes that:

- Tap anywhere on the room to talk
- Large **Talk** button at the bottom centre
- Large **Type** button beside it
- The blurred swipe-to-talk card is removed
- Swipe gestures no longer trap you on a card that does not start a conversation

### Type as well as talk

SparkyRooms adds a keyboard route using the Gadget SDK `sendChat` function found in the upstream code.

- Tap **Type**
- Type your message
- Press Enter to send
- The message goes to the device chat in Muse

Honest limit: a typed message is not the same as a voice call. The reply lands in Muse chat; it is not spoken back through the call captions in v1.1.

### Conversation captions

The existing MuseRooms call card and captions are kept, so a voice conversation can show the words on screen while you talk.

### Screensaver mode

SparkyRooms registers an Android screensaver, also called a DreamService.

- Can start after idle time whether the tablet is charging or not
- Battery guard exits below 20% when unplugged
- OLED pixel shift every minute to reduce burn-in risk
- Tap wakes back into the app

Honest limit: the v1.1 screensaver shows clock text, not the full animated room video. Showing the room itself in screensaver mode is a later step.

### Crisp text

Text views are forced to native rendering with anti-aliasing and subpixel text, instead of scaled bitmap layers. Talk and Type buttons use native text rendering.

The upstream scaled design canvas remains in v1.1, so final sharpness still needs a screenshot zoom check on a real tablet.

### Deliberately removed

SparkyRooms is intentionally narrower than MuseRooms:

- **No widgets:** widget commands and the widget swipe stop are removed
- **No quick actions:** quick actions are off and their commands are removed
- **No swipe Talk card:** removed completely
- **No self-update from upstream:** disabled, so an upstream release cannot overwrite this fork

## What stays the same

SparkyRooms does not replace the Muse connection itself.

- Muse Gadget SDK v0.8.2, untouched
- Same SDK token and pairing model
- Same "Hey Muse" wake-word route
- Same device commands for scenes, notices, speaking and reaching out, apart from the removed widget and quick-action commands
- Token and pairing data sealed with the Android Keystore
- Android backup disabled for the app

Because SparkyRooms uses a different package name, it needs its own SDK token entry and its own pairing. It does not copy the token from MuseRooms.

## Install

1. Download the APK from the [v1.1 release](https://github.com/ImTheRealMark/sparkyrooms/releases/tag/v1.1).
2. Install it on the Android tablet. Allow installation from your browser or file manager if Android asks.
3. Open **SparkyRooms**.
4. Create a Muse Gadget SDK token at [gadgets.muse.ai](https://gadgets.muse.ai/settings/sdk-tokens).
5. Paste the token into SparkyRooms and save it. Never post the token in GitHub, chat, screenshots or issues.
6. In the Muse phone app, open **Settings > Devices**, enable developer/community device access if asked, and pair the new gadget.
7. Grant microphone permission when SparkyRooms asks.
8. Test **Talk**, tap-anywhere, **Type**, swipe left and right, and "Hey Muse".

Keep the original MuseRooms installed during testing. If SparkyRooms misbehaves, the original app is still there.

## Set up the screensaver

On most Android tablets:

1. Open **Settings**.
2. Search for **Screen saver** or **Screensaver**.
3. Choose **SparkyRooms**.
4. Set when it should start, including while unplugged if your tablet offers that choice.
5. Leave the tablet idle and check that it starts, then tap to wake.

Menu names vary by manufacturer. Samsung tablets may place the option under display or lock-screen settings.

## First device test checklist

v1.1 needs real-device proof. A useful test report covers:

- [ ] APK installs beside MuseRooms
- [ ] SDK token saves without error
- [ ] Pairing completes in the Muse phone app
- [ ] Standby room fills the tablet screen sensibly
- [ ] Captions and settings text stay sharp when zoomed in a screenshot
- [ ] Tap left, centre and right of the room each starts talking
- [ ] **Talk** button starts a conversation
- [ ] "Hey Muse" wakes it
- [ ] Swipe left and right shows no card and does not trap you
- [ ] **Type** sends a message and the reply appears in Muse chat
- [ ] Screensaver starts while unplugged
- [ ] Screensaver exits or warns sensibly below 20% battery
- [ ] Tap wakes from the screensaver
- [ ] Battery use over several idle hours is acceptable

Please report the tablet model, Android version, what you tapped, what happened, and a screenshot with any token, email address or other private detail hidden.

## Known limits in v1.1

- **Not fully device-tested yet.** Install, pairing, wake word, tap call, captions, typed send, Samsung screensaver behaviour, font zoom and battery use all need confirmation on hardware.
- **Debug-signed.** This is a first test build, not a store release.
- **Typed replies are not spoken.** Type sends to Muse chat; the answer appears there rather than in spoken call captions.
- **Screensaver is clock text.** The animated room is not shown by the v1.1 DreamService yet.
- **Scaled canvas remains.** Native crisp text is forced, but the upstream 960-wide design canvas still scales up on a large tablet.
- **Permissions are still broad.** v1.1 keeps upstream permissions such as microphone, Bluetooth, location, overlay, wake lock and install packages. Trimming them safely is later work.
- **Unit tests were blocked on the build host.** The APK compiled and packaged, but the test task could not run in that environment.
- **Some repository assets are missing.** Binary images, sounds and workflow files could not be pushed through the connector used for the first source upload, so building from this repository alone may not yet reproduce the release APK exactly.
- **Room refresh is planned, not in v1.1.** Weekly colour changes, a more technical room style, different creature colours and more creature actions are design goals for later versions, not features of this APK.

## Privacy and security

- Your SDK token is personal. Never share it, publish it, or embed it in a public APK or repository.
- SparkyRooms stores token and pairing data sealed with the Android Keystore.
- Android backup is disabled for the app.
- Wake-word listening is handled by the Gadget SDK on the device; microphone audio is for the conversation you start by wake word, tap or typing route.
- This is an unofficial community fork. It is not made or endorsed by Meta.
- Use your own Muse account and your own devices. Do not sell devices with your token embedded, and do not use the SDK to bypass usage limits or safety controls.

Read the Muse Gadget SDK terms before distributing anything built with a token: [gadgets.muse.ai/sdk-terms](https://gadgets.muse.ai/sdk-terms).

## Discussions

Questions, device test reports, feature ideas and screenshots belong in [GitHub Discussions](https://github.com/ImTheRealMark/sparkyrooms/discussions).

Good discussion posts include:

- Tablet model and Android version
- SparkyRooms version
- Exact steps you took
- What you expected
- What actually happened
- Screenshot or photo with private details hidden

Never post an SDK token, password, email address, device serial number or home network detail.

## Roadmap

Planned directions, in rough order:

1. Prove v1.1 on a large tablet and fix install, pairing, tap, captions and screensaver faults found there
2. Show the animated room in screensaver mode, with the same battery and OLED guards
3. Proper conversation history with clearer back-and-forth captions
4. Keyboard shortcuts for talk, type, send and end conversation
5. Wake-word sensitivity testing and settings
6. Trim permissions to the minimum the tablet build really needs
7. Restore the missing binary assets and workflow files so the repository builds cleanly from source
8. Day and night rooms, plus listen, think, speak, connect and sleep call clips
9. Weekly room refresh: new colour palette, more technical style, different creature colours and proper creature actions
10. Settings for quiet hours and how Muse may reach out: silent notice, spoken message, or urgent only

Roadmap items are not promises. Device testing decides what gets fixed first.

## Building from source

The source is an Android Gradle project forked from MuseRooms v0.3.3.

```sh
./gradlew :app:assembleDebug
```

Known caveat: the first public source upload is missing some binary assets and the GitHub workflow files, because the upload route used could not push them. Until those are restored, a clean checkout may not build the same APK as the v1.1 release.

Never commit an SDK token, keystore, password, local properties file or personal detail.

## Credits

SparkyRooms is a fork of [MuseRooms](https://github.com/muserooms/android), which itself builds on earlier community work and the Muse Gadget SDK.

Upstream copyright notices are preserved in [LICENSE](LICENSE).

## Licence

MIT. See [LICENSE](LICENSE).

The Muse name, logo, avatar imagery and earcon sounds referenced by the upstream project belong to Meta and are not covered by the MIT licence. SparkyRooms is an unofficial community fork and is not made or endorsed by Meta.
