package repro;

import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonReader;

public class SimpleJsonRepro {
    public static class Settings {
        public int value;
    }

    public static void main(String[] args) {
        String input = "{\"value\":7}";
        System.out.println("Input: " + input);
        check("JsonReader.parse", new JsonReader().parse(input).getInt("value"));

        Json json = new Json();
        Settings loaded = json.fromJson(Settings.class, input);
        check("Json.fromJson", loaded.value);

        Settings copy = new Settings();
        json.copyFields(loaded, copy);
        check("Json.copyFields", copy.value);
    }

    private static void check(String operation, int actual) {
        if (actual != 7) {
            throw new AssertionError(operation + " expected 7, got " + actual);
        }
        System.out.println("PASS " + operation + " expected 7, got " + actual);
    }
}
