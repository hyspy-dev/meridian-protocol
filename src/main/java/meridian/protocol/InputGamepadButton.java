// Auto-generated - do not edit
package meridian.protocol;

import meridian.protocol.io.ProtocolException;

public enum InputGamepadButton {
    South(0),
    East(1),
    West(2),
    North(3),
    Back(4),
    Guide(5),
    Start(6),
    LeftStick(7),
    RightStick(8),
    LeftShoulder(9),
    RightShoulder(10),
    DpadUp(11),
    DpadDown(12),
    DpadLeft(13),
    DpadRight(14),
    Misc1(15),
    RightPaddle1(16),
    LeftPaddle1(17),
    RightPaddle2(18),
    LeftPaddle2(19),
    Touchpad(20);

    public static final InputGamepadButton[] VALUES = values();

    private final int value;

    InputGamepadButton(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static InputGamepadButton fromValue(int value) {
        if (value >= 0 && value < VALUES.length) {
            return VALUES[value];
        }
        throw ProtocolException.invalidEnumValue("InputGamepadButton", value);
    }
}