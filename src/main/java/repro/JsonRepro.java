package repro;

import com.badlogic.gdx.scenes.scene2d.ui.Button.ButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import org.teavm.jso.browser.Location;

public class JsonRepro {
    public static void main(String[] args) {
        if ("#skin".equals(Location.current().getHash())) {
            System.out.println("Inherited pressedOffsetX = " + new TestSkin().inheritedOffset());
        } else {
            System.out.println("Parsed value = " + new JsonReader().parse("{\"value\":1}").getInt("value"));
        }
    }

    private static class TestSkin extends Skin {
        float inheritedOffset() {
            ButtonStyle parent = new ButtonStyle();
            parent.pressedOffsetX = 7;
            add("base", parent);

            // Build {"parent":"base"} directly so this case runs independently of JsonReader.
            JsonValue fields = new JsonValue(JsonValue.ValueType.object);
            fields.addChild("parent", new JsonValue("base"));
            TextButtonStyle child = new TextButtonStyle();
            getJsonLoader(null).readFields(child, fields);
            return child.pressedOffsetX;
        }
    }
}
