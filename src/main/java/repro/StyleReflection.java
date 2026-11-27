package repro;

import org.teavm.extension.Autoregistered;
import org.teavm.extension.spi.reflection.SimpleReflectionPolicy;

@Autoregistered
public class StyleReflection extends SimpleReflectionPolicy {
    @Override
    protected void setup() {
        selectClass("com.badlogic.gdx.scenes.scene2d.ui.Button$ButtonStyle")
            .reflectableFields(field -> field.name().equals("pressedOffsetX"));
    }
}
