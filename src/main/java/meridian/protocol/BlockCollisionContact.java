// Auto-generated - do not edit
package meridian.protocol;

import meridian.protocol.io.ProtocolException;

public enum BlockCollisionContact {
    Fluid(0),
    Block(1);

    public static final BlockCollisionContact[] VALUES = values();

    private final int value;

    BlockCollisionContact(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static BlockCollisionContact fromValue(int value) {
        if (value >= 0 && value < VALUES.length) {
            return VALUES[value];
        }
        throw ProtocolException.invalidEnumValue("BlockCollisionContact", value);
    }
}