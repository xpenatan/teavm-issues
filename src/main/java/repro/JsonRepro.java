package repro;

import com.badlogic.gdx.scenes.scene2d.ui.Button.ButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;

public class JsonRepro {
    public static void main(String[] args) {
        // Older Wasm builds trap in JsonReader.parse, so run the independent skin check first.
        new TestSkin().checkParentInheritance();

        String json = "{\"value\":1}";
        int value = new JsonReader().parse(json).getInt("value");
        System.out.println((value == 1 ? "PASS" : "FAIL") + " JsonReader " + json
            + " (expected 1, got " + value + ")");
    }

    private static class TestSkin extends Skin {
        void checkParentInheritance() {
            ButtonStyle parent = new ButtonStyle();
            parent.pressedOffsetX = 7;
            add("base", parent);

            // Build {"parent":"base"} directly so this case runs independently of JsonReader.
            JsonValue fields = new JsonValue(JsonValue.ValueType.object);
            fields.addChild("parent", new JsonValue("base"));
            TextButtonStyle child = new TextButtonStyle();
            getJsonLoader(null).readFields(child, fields);
            boolean inherited = child.pressedOffsetX == parent.pressedOffsetX;
            System.out.println((inherited ? "PASS" : "FAIL") + " Skin inheritance (pressedOffsetX)"
                + " parent=" + parent.pressedOffsetX + ", child=" + child.pressedOffsetX);
        }
    }
}
