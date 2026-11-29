# TeaVM Wasm GC skips a retry after a caught exception

The [Java test](src/test/java/repro/CatchRetryTest.java) counts calls to a method that throws on the first call and succeeds on the second. An `if` enables the retry loop. The loop catches the exception and should call the method again.

| TeaVM 0.17.0-dev-8 | JVM 17 | JavaScript | Wasm GC |
| --- | --- | --- | --- |
| Attempts with the `if` condition true | 2 | 2 | 1 |
| Attempts after removing just the surrounding `if` | 2 | 2 | 2 |

## Run

Install JDK 17 and Google Chrome. From the repository root, run the JUnit test on Windows with PowerShell.

```powershell
$env:Path = "$env:ProgramFiles\Google\Chrome\Application;$env:Path"
.\gradlew.bat test
```

On Linux or macOS, run `./gradlew test` with Google Chrome installed. TeaVM's JUnit runner runs the Java test on the JVM and compiles it for both browser targets. The Java test prints the actual count and asserts that it equals two. On dev-8 the Gradle task fails with `attempts expected:<2> but was:<1>` on Wasm GC.

To repeat the second row, remove the `if (enabled)` and its matching brace inside `retry`, leaving the loop and the assertion in place. Run the same command again.

## How this affects libGDX

When a skin requests a named style, a lookup can miss on the first type. The skin loader catches that exception and retries with the superclass. In the original example Wasm skips the retry, so a button offset that should be copied as `7` stays at its default of `0`. The reduced test uses only JUnit, TeaVM, and standard Java. [Original skin reproducer](https://github.com/xpenatan/teavm-issues/tree/libgdx-json-wasm) · [libGDX lookup loop](https://github.com/libgdx/libgdx/blob/1.14.2/gdx/src/com/badlogic/gdx/scenes/scene2d/ui/Skin.java#L492-L511)
