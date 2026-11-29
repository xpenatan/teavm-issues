# Plain libGDX JSON on TeaVM

[SimpleJsonRepro.java](src/main/java/repro/SimpleJsonRepro.java) starts with `{"value":7}`. It reads `7` with `JsonReader.parse`, loads the same JSON into a plain Java object with `Json.fromJson`, and copies the object's field with `Json.copyFields`. The Java program prints the value after each step and throws if it differs from `7`.

## Run

From the project root on Windows, run either command and open the browser console.

| Target | Gradle command | URL |
| --- | --- | --- |
| JavaScript | `.\gradlew.bat gdx_teavm_web_js_run` | http://localhost:8084/ |
| Wasm GC | `.\gradlew.bat gdx_teavm_web_wasm_run` | http://localhost:8085/ |

## Results

JDK 17, TeaVM JavaScript, and TeaVM Wasm GC all printed the same output with libGDX `1.14.2`, TeaVM `0.17.0-dev-8`, and gdx-teavm `1c1aeda-SNAPSHOT` (both workarounds reverted).

```text
Input: {"value":7}
PASS JsonReader.parse expected 7, got 7
PASS Json.fromJson expected 7, got 7
PASS Json.copyFields expected 7, got 7
```

In the [separate skin test](https://github.com/xpenatan/teavm-issues/blob/05e53b847b81e611c788a0606eb308ae6c1e39dc/src/main/java/repro/JsonRepro.java), the skin loader looks up a named style to copy its button offset. That test produced `7` on the JVM and JavaScript and `0` on Wasm. Calling `Json.copyFields` directly on the same two style types produced `7` on all three targets.
