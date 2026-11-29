# Retrying a caught exception on TeaVM Wasm GC

[CatchRetry.java](src/main/java/repro/CatchRetry.java) is a standalone Java program with a `while (true)` loop shaped like the one in libGDX's skin loader. Its first lookup throws. A second lookup should return `7` and assign it to `value`. A successful lookup breaks out of the loop. A second miss reaches the two-attempt limit and rethrows the exception.

| Observed on TeaVM 0.17.0-dev-8 | JVM 17 | JavaScript | Wasm GC |
| --- | --- | --- | --- |
| Number of lookups in this program | 2 | 2 | 1 |
| Value stored by this program | 7 | 7 | 0 |
| Button offset in the [original skin example](https://github.com/xpenatan/teavm-issues/blob/05e53b847b81e611c788a0606eb308ae6c1e39dc/src/main/java/repro/JsonRepro.java) | 7 | 7 | 0 |

## Run

From the project root with JDK 17, choose a Gradle task. All three launch `repro.CatchRetry.main`.

| Target | Windows command | Where to see the output |
| --- | --- | --- |
| JVM | `.\gradlew.bat runJvm` | Terminal |
| JavaScript | `.\gradlew.bat gdx_teavm_web_js_run` | Browser console at [localhost:8086](http://localhost:8086/) |
| Wasm GC | `.\gradlew.bat gdx_teavm_web_wasm_run` | Browser console at [localhost:8087](http://localhost:8087/) |

Each web task compiles the program and prints its localhost URL. Leave the task running while using the browser. On Linux or macOS, use `./gradlew` in place of `.\gradlew.bat`.

The expected Wasm console output when the bug is present is `FAIL Expected attempts=2, value=7 | got attempts=1, value=0`. The web tasks use gdx-teavm `1c1aeda-SNAPSHOT` with both libGDX workarounds removed.

## How this affects libGDX

The named style is registered under `ButtonStyle`. The first lookup under `TextButtonStyle` throws, and the skin loader should retry under `ButtonStyle` to copy the offset of `7`. In the generated Wasm for both the skin loader's `readFields` and this program's `retry`, the matching exception branches outside the loop. Execution leaves the destination at its default of `0`. [libGDX lookup loop](https://github.com/libgdx/libgdx/blob/1.14.2/gdx/src/com/badlogic/gdx/scenes/scene2d/ui/Skin.java#L492-L511)
