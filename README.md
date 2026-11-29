# TeaVM JavaScript null cast to ArrayBufferView

This one-class reproducer requires no WebGL context. It pins the gdx-teavm Gradle plugin to 1.6.2 (TeaVM 0.15.0) and enables strict JavaScript checks. [gdx-teavm issue #194](https://github.com/xpenatan/gdx-teavm/issues/194)

## Run

Run the web task with JDK 17 available to Gradle.

```sh
./gradlew gdx_teavm_web_js_run
```

On Windows, use `.\gradlew.bat gdx_teavm_web_js_run`. Open <http://localhost:8088/> and check the browser console.

Both calls in `ArrayBufferViewCast.main` should log `Received null: true`. The typed local variable does. The explicit cast throws `ReferenceError: ArrayBufferView is not defined` before the JavaScript method runs.

The explicit cast produces a JVM `checkcast` instruction. TeaVM emits a strict cast check that evaluates the missing JavaScript global `ArrayBufferView`. The typed local avoids the check, matching the [gdx-teavm workaround](https://github.com/xpenatan/gdx-teavm/commit/a018c2a59a3151bf0a8ad9b14519e93d1d52a636).
