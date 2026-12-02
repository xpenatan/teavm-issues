# Retrying a caught exception on TeaVM Wasm GC

This standalone Java example reproduces the retry that TeaVM Wasm GC skips when libGDX `Skin` looks up a named style.

## The loop in libGDX Skin

When a style names a parent, the skin loader starts with the style's class. A failed lookup throws, and the catch block moves the search to the superclass. A successful lookup copies the fields and breaks out of the loop. The excerpt omits the error-reporting code that throws when the search reaches `Object.class`. [libGDX 1.14.2 source](https://github.com/libgdx/libgdx/blob/1.14.2/gdx/src/com/badlogic/gdx/scenes/scene2d/ui/Skin.java#L492-L511)

```java
while (true) {
    try {
        copyFields(get(parentName, parentType), object);
        break;
    } catch (GdxRuntimeException ex) {
        parentType = parentType.getSuperclass();
        // Throw if the search has reached Object.class.
    }
}
```

In the original skin example, the lookup for `TextButtonStyle` throws. The retry should find the style registered under `ButtonStyle` and copy its button offset of `7`. In the standalone example, the first call to `lookup()` throws and the second returns `7`. It uses the same `while (true)` and `try/catch` structure with a two-attempt limit. On Wasm GC, the catch branches out of the loop in both examples, leaving the destination at `0`. [CatchRetry.java](src/main/java/repro/CatchRetry.java)

## Results

| gdx-teavm snapshot | TeaVM | JVM 17 | JavaScript | Wasm GC |
| --- | --- | --- | --- | --- |
| `52342a2-SNAPSHOT` | `0.17.0-dev-8` | 2 attempts, value 7 | 2 attempts, value 7 | 1 attempt, value 0 |
| `4f1a507-SNAPSHOT` | `0.17.0-dev-9` | 2 attempts, value 7 | 2 attempts, value 7 | 1 attempt, value 0 |

Standalone TeaVM 0.17.0-dev-9 also skipped the retry on Wasm GC with async support enabled and disabled.

The original libGDX Skin example on TeaVM 0.17.0-dev-8 produced a button offset of 7 on the JVM and JavaScript and 0 on Wasm GC. [Original skin example](https://github.com/xpenatan/teavm-issues/blob/05e53b847b81e611c788a0606eb308ae6c1e39dc/src/main/java/repro/JsonRepro.java)

## Run

From the project root with JDK 17, choose a Gradle task. All three launch `repro.CatchRetry.main`.

| Target | Windows command | Where to see the output |
| --- | --- | --- |
| JVM | `.\gradlew.bat runJvm` | Terminal |
| JavaScript | `.\gradlew.bat gdx_teavm_web_js_run` | Browser console at [localhost:8086](http://localhost:8086/) |
| Wasm GC | `.\gradlew.bat gdx_teavm_web_wasm_run` | Browser console at [localhost:8087](http://localhost:8087/) |

Each web task compiles the program and prints its localhost URL. Leave the task running while using the browser. On Linux or macOS, use `./gradlew` in place of `.\gradlew.bat`.

The expected Wasm console output when the bug is present is `FAIL Expected attempts=2, value=7 | got attempts=1, value=0`. The web tasks use gdx-teavm `4f1a507-SNAPSHOT`, which resolves TeaVM `0.17.0-dev-9`.
