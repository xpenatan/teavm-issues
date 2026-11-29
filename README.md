# TeaVM null cast to ArrayBufferView

This one-class reproducer requires no WebGL context. It pins the gdx-teavm Gradle plugin to 1.6.2 (TeaVM 0.15.0) and enables strict checks for JavaScript and Wasm GC. [gdx-teavm issue #194](https://github.com/xpenatan/gdx-teavm/issues/194)

## Run

Run either task with JDK 17 available to Gradle. On Windows, replace `./gradlew` with `.\gradlew.bat`.

```sh
./gradlew gdx_teavm_web_js_run
./gradlew gdx_teavm_web_wasm_run
```

Open [JavaScript on port 8088](http://localhost:8088/) or [Wasm on port 8089](http://localhost:8089/) and check the browser console.

## Result

Both calls in `ArrayBufferViewCast.main` should log `Received null: true`. In both targets, the typed local variable logs that message and the explicit cast throws `ReferenceError: ArrayBufferView is not defined` before the JavaScript method runs.

The explicit cast produces a JVM `checkcast` instruction. In JavaScript output, the strict cast check references the missing global directly. In Wasm GC, the JavaScript runtime looks it up. The typed local avoids the check, matching the [gdx-teavm workaround](https://github.com/xpenatan/gdx-teavm/commit/a018c2a59a3151bf0a8ad9b14519e93d1d52a636).
