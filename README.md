# libGDX JSON on TeaVM Wasm GC

This branch uses libGDX 1.14.2 and gdx-teavm `1c1aeda-SNAPSHOT` (TeaVM `0.17.0-dev-8`), with both JSON workarounds removed.

## Reproduce

Use a JDK 17 toolchain. Run one target at a time from the branch root.

```sh
./gradlew gdx_teavm_web_js_run
./gradlew gdx_teavm_web_wasm_run
```

Open the URL printed by Gradle and look in the browser console. Both checks run on startup. The Java entry point compares the values and prints them with `System.out.println`.

| Check | Expected | JavaScript | Wasm GC |
| --- | --- | --- | --- |
| Inherit the parent button's horizontal offset when pressed | 7 | PASS · got 7 | FAIL · got 0 |
| Parse `{"value":1}` and read `value` | 1 | PASS · got 1 | PASS · got 1 |

The skin check sets `parent.pressedOffsetX = 7` in Java and registers that style as `base`. It builds `{"parent":"base"}` with libGDX's `JsonValue` and asks the skin loader to fill the child style. It then prints the actual field from each object. The skin check runs first so its result is visible even on older Wasm builds that trap while parsing the separate `{"value":1}` input. [Java source](src/main/java/repro/JsonRepro.java)

## Earlier results with TeaVM 0.17.0

| Target and gdx-teavm revision | Parsed integer | Inherited `pressedOffsetX` |
| --- | --- | --- |
| JavaScript, all three revisions | `1` | `7.0` |
| Wasm, `5e63974` | `RuntimeError: array element access out of bounds` in `JsonReader.parse` | `0.0` |
| Wasm, [skin workaround](https://github.com/xpenatan/gdx-teavm/commit/1d3cb4527a69f4c950678eba7094092fc1e52126) | Same trap | `7.0` |
| Wasm, [both workarounds](https://github.com/xpenatan/gdx-teavm/commit/15de98092d0292dbed0418c8a3bee3ae1da12dec) | `1` | `7.0` |
