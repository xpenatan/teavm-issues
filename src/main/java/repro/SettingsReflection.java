package repro;

import org.teavm.extension.Autoregistered;
import org.teavm.extension.spi.reflection.SimpleReflectionPolicy;

@Autoregistered
public class SettingsReflection extends SimpleReflectionPolicy {
    @Override
    protected void setup() {
        selectClass("repro.SimpleJsonRepro$Settings")
            .reflectableFields(field -> field.name().equals("value"))
            .reflectableMethods(method -> method.isConstructor() && withParameterCount(0).test(method));
    }
}
