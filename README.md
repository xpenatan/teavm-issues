# libGDX JSON on TeaVM Wasm GC

With TeaVM 0.17.0 and libGDX 1.14.2, the same Java code gives different results in JavaScript and Wasm GC. This branch pins gdx-teavm `5e63974-SNAPSHOT`, the revision before the two workarounds. Both targets compile successfully.

## Reproduce

Use a JDK 17 toolchain. Run one target at a time from the branch root.

```sh
./gradlew gdx_teavm_web_js_run
./gradlew gdx_teavm_web_wasm_run
```

Open the URL printed by Gradle with the browser console visible. The default page parses `{"value":1}`. Open the same URL with `#skin` in a new tab to test skin inheritance. This case constructs `{"parent":"base"}` as a `JsonValue` so it can reach the skin loader even when the parser traps. [Java source](src/main/java/repro/JsonRepro.java)

## Observed in Chrome

| Target and gdx-teavm revision | Parsed integer | Inherited `pressedOffsetX` |
| --- | --- | --- |
| JavaScript, all three revisions | `1` | `7.0` |
| Wasm, `5e63974` | `RuntimeError: array element access out of bounds` in `JsonReader.parse` | `0.0` |
| Wasm, [skin workaround](https://github.com/xpenatan/gdx-teavm/commit/1d3cb4527a69f4c950678eba7094092fc1e52126) | Same trap | `7.0` |
| Wasm, [both workarounds](https://github.com/xpenatan/gdx-teavm/commit/15de98092d0292dbed0418c8a3bee3ae1da12dec) | `1` | `7.0` |
