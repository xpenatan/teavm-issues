# Retrying a caught exception on TeaVM Wasm GC

[CatchRetry.java](src/main/java/repro/CatchRetry.java) is a standalone Java program. Its `retry` method makes at most two attempts and stops as soon as a call succeeds. The first call throws, the second succeeds, and `main` prints the attempt count.

| TeaVM 0.17.0-dev-8 | JVM 17 | JavaScript | Wasm GC |
| --- | --- | --- | --- |
| Current two-attempt `for` loop | 2 | 2 | 2 |
| [Original `while (true)` loop](https://github.com/xpenatan/teavm-issues/blob/b565aaa01b47468ee043741854797834585c1392/src/main/java/repro/CatchRetry.java) | 2 | 2 | 1 |

## Run

Run `repro.CatchRetry.main` directly in your IDE, or use Gradle from the project root. On Windows with JDK 17, this command runs the program on the JVM and builds both TeaVM targets.

```powershell
.\gradlew.bat run generateJavaScript buildWasmGC
```

On Linux or macOS, use `./gradlew` in place of `.\gradlew.bat`. These commands use Node.js 24 to start the generated JavaScript and Wasm programs.

```sh
cd build/generated/teavm
node -e "require('./js/wasm-catch-retry.js').main([])"
node -r ./wasm-gc/wasm-catch-retry.wasm-runtime.js -e "TeaVM.wasmGC.load('wasm-gc/wasm-catch-retry.wasm').then(app => app.exports.main([]))"
```

All three targets print `Expected 2 attempts, got 2`. To reproduce the skipped retry on Wasm GC, run the same commands from commit `b565aaa`.

## How this affects libGDX

When a skin requests a named style, a lookup can miss on the first type. The skin loader catches that exception and retries with the superclass. In the original example Wasm skips the retry, so a button offset that should be copied as `7` stays at its default of `0`. [Original skin reproducer](https://github.com/xpenatan/teavm-issues/tree/libgdx-json-wasm) · [libGDX lookup loop](https://github.com/libgdx/libgdx/blob/1.14.2/gdx/src/com/badlogic/gdx/scenes/scene2d/ui/Skin.java#L492-L511)
