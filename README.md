# jetpack-compose-examples

Jetpack Compose favorite toggle with saveable selection.

**Developer preview · MIT**

Place Favorites() in setContent. Choose Tea and Cocoa, rotate the screen, then remove Tea. Only Cocoa should remain selected.

Android library module. Build with SDK 35, Gradle 8.9 and JDK 17. The unit test covers the reducer. Test the UI in an Android host.

## Check locally

```sh
gradle testDebugUnitTest assembleDebug
```

See [next steps](ROADMAP.md) and [contribution guidance](CONTRIBUTING.md).
