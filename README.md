# LSPosed API 101 Template

A clean, minimal LSPosed module template by **Aazim Ameen**, built on the
modern libxposed API 101.

This is a starting point for your own module. It contains no root-check
bypass, no banking-app hooks, and no target-specific logic. The only hook
is a smoke test that logs when the scoped app's `Application.onCreate()`
runs, then calls the original method unchanged.

## What's inside

- `MainModule` extending `io.github.libxposed.api.XposedModule`
- `onModuleLoaded()` and `onPackageReady()` lifecycle callbacks
- One interceptor-chain hook example: `hook(method).intercept(chain -> ...)`
- `META-INF/xposed/module.prop` with `minApiVersion=101` and
  `targetApiVersion=101`
- `META-INF/xposed/java_init.list` pointing at the entry class
- `staticScope=false`, so you choose the scope in LSPosed yourself
- `io.github.libxposed:api:101.0.1` as `compileOnly` from Maven Central

## Build

```bash
./gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Then enable **LSPosed API 101 Template** in LSPosed, pick a scope app you
own or are authorized to test, force-stop that app, and check logcat for
the `LSPosedTemplate` tag.

## Make it yours

1. Rename the package `com.aazim.lsposedtemplate` everywhere, including
   `app/build.gradle.kts`, the manifest, and `java_init.list`.
2. Change the app label and description in `AndroidManifest.xml`.
3. Replace the smoke-test hook in `MainModule.java` with your own logic.
4. Add a package-name check in `onPackageReady()` so your hooks only run
   in the app you intend.
5. Optional: add `app/src/main/resources/META-INF/xposed/scope.list`
   (one package name per line) and set `staticScope=true` in
   `module.prop` if the scope should be fixed.

## Notes

- API 100 modules do not load on an API 101 framework. The entry class,
  lifecycle callbacks, and hook model all changed, so an old module needs
  a real migration, not just a version-number bump.
- Keep the libxposed API as `compileOnly`. It is provided by the
  framework at runtime and must not be packaged into the module APK.
- Use modules only on your own device, with apps you own or are
  authorized to test.
