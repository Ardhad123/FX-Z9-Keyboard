# FX Z-9 Keyboard

A native Android custom keyboard (IME). It can be selected alongside Gboard and used in messaging apps.

## Build the APK

### Android Studio
1. Extract this ZIP.
2. Open the `FX-Z9-Keyboard` folder in Android Studio.
3. Allow Gradle sync to finish. Install Android SDK Platform 35 if Android Studio asks.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. The debug APK is created at:
   `app/build/outputs/apk/debug/app-debug.apk`

### Command line
From the project folder, with Android SDK and Gradle installed:
```bash
gradle assembleDebug
```
The APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

## Enable on your phone
1. Install the APK.
2. Open **FX Z-9 Keyboard**.
3. Tap **Enable Keyboard** and enable FX Z-9 Keyboard in Android settings.
4. Return to the app and tap **Select Keyboard**.
5. Choose **FX Z-9 Keyboard**.
6. Open any text field and type.

## Cipher mapping
A ◈, B △, C ⊗, D ◆, E ⌖, F ⊕, G ∇, H ⌗, I ⟟, J ⟒, K ⌁, L ⊙, M ⧫, N ∆, O ⌘,
P ⊛, Q ⊞, R ⊠, S ⊡, T ⊚, U ⊓, V ⊔, W ⊕̇, X ⊖, Y ⊜, Z ⊝.

Numbers, punctuation and spaces are typed unchanged. The keyboard does not send messages or access the internet; it only inserts text into the active text field.

## Notes
- This is a debug-build project, suitable for installing and testing. A release APK needs a signing key.
- Some apps may apply their own text transformations or font rendering. The W symbol uses a combining dot and may look slightly different depending on the font.
