# Retrying a caught exception on TeaVM Wasm GC

[CatchRetry.java](src/main/java/repro/CatchRetry.java) is a standalone Java program. Its `retry` method makes at most two attempts and stops as soon as a call succeeds. The first call throws, the second succeeds, and `main` prints the attempt count.

| TeaVM 0.17.0-dev-8 | JVM 17 | JavaScript | Wasm GC |
| --- | --- | --- | --- |
| Current two-attempt `for` loop | 2 | 2 | 2 |
| [Original `while (true)` loop](https://github.com/xpenatan/teavm-issues/blob/b565aaa01b47468ee043741854797834585c1392/src/main/java/repro/CatchRetry.java) | 2 | 2 | 1 |

## Run

From the project root with JDK 17, choose a Gradle task. All three launch `repro.CatchRetry.main`.

| Target | Windows command | Where to see the output |
| --- | --- | --- |
| JVM | `.\gradlew.bat runJvm` | Terminal |
| JavaScript | `.\gradlew.bat gdx_teavm_web_js_run` | Browser console at [localhost:8086](http://localhost:8086/) |
| Wasm GC | `.\gradlew.bat gdx_teavm_web_wasm_run` | Browser console at [localhost:8087](http://localhost:8087/) |

Each web task compiles the program and prints its localhost URL. Leave the task running while using the browser. On Linux or macOS, use `./gradlew` in place of `.\gradlew.bat`.

All three targets print `Expected 2 attempts, got 2` for the bounded loop. The web tasks use gdx-teavm `1c1aeda-SNAPSHOT`, which includes TeaVM `0.17.0-dev-8`.

## How this affects libGDX

When a skin requests a named style, a lookup can miss on the first type. The skin loader catches that exception and retries with the superclass. In the original example Wasm skips the retry, so a button offset that should be copied as `7` stays at its default of `0`. [Original skin reproducer](https://github.com/xpenatan/teavm-issues/tree/libgdx-json-wasm) · [libGDX lookup loop](https://github.com/libgdx/libgdx/blob/1.14.2/gdx/src/com/badlogic/gdx/scenes/scene2d/ui/Skin.java#L492-L511)
