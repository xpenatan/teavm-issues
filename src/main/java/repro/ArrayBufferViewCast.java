package repro;

import org.teavm.jso.JSBody;
import org.teavm.jso.typedarrays.ArrayBufferView;

public final class ArrayBufferViewCast {
    public static void main(String[] args) {
        ArrayBufferView view = null;
        logNull(view);
        logNull((ArrayBufferView) null);
    }

    @JSBody(params = "view", script = "console.log('Received null:', view === null);")
    private static native void logNull(ArrayBufferView view);
}
