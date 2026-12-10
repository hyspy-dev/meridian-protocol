// Auto-generated - do not edit
package meridian.protocol;

import meridian.protocol.io.ProtocolException;

public enum InputActionTrigger {
    Started(0),
    Completed(1),
    Canceled(2);

    public static final InputActionTrigger[] VALUES = values();

    private final int value;

    InputActionTrigger(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static InputActionTrigger fromValue(int value) {
        if (value >= 0 && value < VALUES.length) {
            return VALUES[value];
        }
        throw ProtocolException.invalidEnumValue("InputActionTrigger", value);
    }
}