# TeaVM Wasm GC skips a retry after a caught exception

[CatchRetry.java](src/main/java/repro/CatchRetry.java) is a standalone Java program. Its `main` method enables a retry loop and prints the final attempt count. The first call throws, and the second should succeed.

| TeaVM 0.17.0-dev-8 | JVM 17 | JavaScript | Wasm GC |
| --- | --- | --- | --- |
| Attempts with the `if` condition true | 2 | 2 | 1 |
| Attempts after removing just the surrounding `if` | 2 | 2 | 2 |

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

The JVM and JavaScript print `Expected 2 attempts, got 2`. Wasm GC prints `Expected 2 attempts, got 1`. To repeat the second row of the table, remove `if (enabled)` and its matching brace inside `retry`, then rebuild and run from the project root.

## How this affects libGDX

When a skin requests a named style, a lookup can miss on the first type. The skin loader catches that exception and retries with the superclass. In the original example Wasm skips the retry, so a button offset that should be copied as `7` stays at its default of `0`. [Original skin reproducer](https://github.com/xpenatan/teavm-issues/tree/libgdx-json-wasm) · [libGDX lookup loop](https://github.com/libgdx/libgdx/blob/1.14.2/gdx/src/com/badlogic/gdx/scenes/scene2d/ui/Skin.java#L492-L511)
