// Auto-generated - do not edit
package meridian.protocol.packets.asseteditor;

import meridian.protocol.io.ProtocolException;

public enum AssetEditorWorkspaceInsertLocation {
    TabPanel(0),
    Center(1),
    Top(2),
    Left(3),
    Right(4),
    Bottom(5),
    DocumentTop(6),
    DocumentLeft(7),
    DocumentRight(8),
    DocumentBottom(9),
    RootTop(10),
    RootLeft(11),
    RootRight(12),
    RootBottom(13);

    public static final AssetEditorWorkspaceInsertLocation[] VALUES = values();

    private final int value;

    AssetEditorWorkspaceInsertLocation(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static AssetEditorWorkspaceInsertLocation fromValue(int value) {
        if (value >= 0 && value < VALUES.length) {
            return VALUES[value];
        }
        throw ProtocolException.invalidEnumValue("AssetEditorWorkspaceInsertLocation", value);
    }
}