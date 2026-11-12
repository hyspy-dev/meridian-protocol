// Auto-generated - do not edit
package meridian.protocol.packets.asseteditor;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import meridian.protocol.io.PacketIO;
import meridian.protocol.io.ProtocolException;
import meridian.protocol.io.ReadCursor;
import meridian.protocol.io.VarInt;


public class AssetEditorWorkspaceDockItem {
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 8;
    public static final int VARIABLE_FIELD_COUNT = 4;
    public static final int VARIABLE_BLOCK_START = 24;
    public static final int MAX_SIZE = 49153063;

    @Nonnull public String id = "";
    @Nonnull public String titleKey = "";
    @Nonnull public AssetEditorWorkspaceInsertLocation[] location = new AssetEditorWorkspaceInsertLocation[0];
    public float relativeSize = 1.0f;
    public int index = 0;
    @Nonnull public AssetEditorWorkspaceWindow window;

    public AssetEditorWorkspaceDockItem() {
    }

    public AssetEditorWorkspaceDockItem(@Nonnull String id, @Nonnull String titleKey, @Nonnull AssetEditorWorkspaceInsertLocation[] location, float relativeSize, int index, @Nonnull AssetEditorWorkspaceWindow window) {
        this.id = id;
        this.titleKey = titleKey;
        this.location = location;
        this.relativeSize = relativeSize;
        this.index = index;
        this.window = window;
    }

    public AssetEditorWorkspaceDockItem(@Nonnull AssetEditorWorkspaceDockItem other) {
        this.id = other.id;
        this.titleKey = other.titleKey;
        this.location = other.location;
        this.relativeSize = other.relativeSize;
        this.index = other.index;
        this.window = other.window;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("AssetEditorWorkspaceDockItem", offset, (int) mem.byteSize());
        long needed = (long) offset + 24;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("AssetEditorWorkspaceDockItem", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static String getId(MemorySegment mem) {
        return getId(mem, 0);
    }
    
    public static String getId(MemorySegment mem, int offset) {
        return PacketIO.readVarString("Id", mem, offset + getValidatedOffset(mem, offset, 8, 24, "Id"), 4096000);
    }
    
    public static String getTitleKey(MemorySegment mem) {
        return getTitleKey(mem, 0);
    }
    
    public static String getTitleKey(MemorySegment mem, int offset) {
        return PacketIO.readVarString("TitleKey", mem, offset + getValidatedOffset(mem, offset, 12, 24, "TitleKey"), 4096000);
    }
    
    public static AssetEditorWorkspaceInsertLocation[] getLocation(MemorySegment mem) {
        return getLocation(mem, 0);
    }
    
    public static AssetEditorWorkspaceInsertLocation[] getLocation(MemorySegment mem, int offset) {
        var off = offset + getValidatedOffset(mem, offset, 16, 24, "Location");
        var packed = VarInt.getWithLength(mem, off);
        if (packed == -1L) throw ProtocolException.invalidVarInt("Location");
        var len = (int) packed;
        if (len > 4096000) throw ProtocolException.arrayTooLong("Location", len, 4096000);
        var lenOffset = (int) (packed >>> 32);
        if (off + lenOffset + (long) len * 4 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Location", (int) java.lang.Math.min(off + lenOffset + (long) len * 4, Integer.MAX_VALUE), (int) mem.byteSize());
        off += lenOffset;
        var data = new AssetEditorWorkspaceInsertLocation[len];
        for (var i = 0; i < len; i++) {
            data[i] = AssetEditorWorkspaceInsertLocation.fromValue(mem.get(PacketIO.PROTO_INT, off + i * 4));
        }
        return data;
    }
    
    public static float getRelativeSize(MemorySegment mem) {
        return getRelativeSize(mem, 0);
    }
    
    public static float getRelativeSize(MemorySegment mem, int offset) {
        return PacketIO.requireFinite(mem.get(PacketIO.PROTO_FLOAT, offset + 0), "RelativeSize");
    }
    
    public static int getIndex(MemorySegment mem) {
        return getIndex(mem, 0);
    }
    
    public static int getIndex(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 4);
    }
    
    public static AssetEditorWorkspaceWindow getWindow(MemorySegment mem) {
        return getWindow(mem, 0);
    }
    
    public static AssetEditorWorkspaceWindow getWindow(MemorySegment mem, int offset) {
        return AssetEditorWorkspaceWindow.toObject(mem, offset + getValidatedOffset(mem, offset, 20, 24, "Window"));
    }
    
    
    
    private static int getValidatedOffset(MemorySegment buffer, int base, int slotPosition, int varBlockStart, String fieldName) {
        int offset = buffer.get(PacketIO.PROTO_INT, base + slotPosition);
        if (offset < 0 || offset > buffer.byteSize() - base - varBlockStart)
            throw ProtocolException.invalidOffset(fieldName, offset, (int) buffer.byteSize());
        return varBlockStart + offset;
    }
    
    /**
     * Rejects an offset slot that does not name the position the field-order walk reached. A
     * present field must sit where the previous field ended, and an absent field carries -1, so
     * the slot a random-access getter resolves and the walk describe the same bytes.
     */
    private static void requireSlot(MemorySegment mem, int slotPosition, int expected, String fieldName) {
        int slot = mem.get(PacketIO.PROTO_INT, slotPosition);
        if (slot != expected) throw ProtocolException.nonCanonicalLayout(fieldName, slot, expected);
    }
    
    public static AssetEditorWorkspaceDockItem toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static AssetEditorWorkspaceDockItem toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one AssetEditorWorkspaceDockItem and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static AssetEditorWorkspaceDockItem toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 24;
        var varPos = 0;
        var walkCursor = cursor != null ? cursor : new ReadCursor();
        String v0;
        requireSlot(mem, offset + 8, varPos, "Id");
        {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v0 = PacketIO.readVarString("Id", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        
        String v1;
        requireSlot(mem, offset + 12, varPos, "TitleKey");
        {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v1 = PacketIO.readVarString("TitleKey", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        
        AssetEditorWorkspaceInsertLocation[] v2;
        requireSlot(mem, offset + 16, varPos, "Location");
        {
            var off = varBase + varPos;
            var packed = VarInt.getWithLength(mem, off);
            if (packed == -1L) throw ProtocolException.invalidVarInt("Location");
            var len = (int) packed;
            if (len > 4096000) throw ProtocolException.arrayTooLong("Location", len, 4096000);
            var lenOffset = (int) (packed >>> 32);
            if (off + lenOffset + (long) len * 4 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Location", (int) java.lang.Math.min(off + lenOffset + (long) len * 4, Integer.MAX_VALUE), (int) mem.byteSize());
            off += lenOffset;
            v2 = new AssetEditorWorkspaceInsertLocation[len];
            for (var i = 0; i < len; i++) {
                v2[i] = AssetEditorWorkspaceInsertLocation.fromValue(mem.get(PacketIO.PROTO_INT, off + i * 4));
            }
            varPos = off + len * 4 - varBase;
        }
        
        AssetEditorWorkspaceWindow v5;
        requireSlot(mem, offset + 20, varPos, "Window");
        {
            v5 = AssetEditorWorkspaceWindow.toObject(mem, varBase + varPos, walkCursor);
            varPos = walkCursor.position - varBase;
        }
        var result = new AssetEditorWorkspaceDockItem(
            v0,
            v1,
            v2,
            PacketIO.requireFinite(mem.get(PacketIO.PROTO_FLOAT, offset + 0), "RelativeSize"),
            mem.get(PacketIO.PROTO_INT, offset + 4),
            v5
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        PacketIO.requireFinite(this.relativeSize, "RelativeSize"); mem.set(PacketIO.PROTO_FLOAT, offset + 0, this.relativeSize);
        mem.set(PacketIO.PROTO_INT, offset + 4, this.index);
        var varOffset = offset + 24;
        mem.set(PacketIO.PROTO_INT, offset + 8, varOffset - offset - 24);
        varOffset += PacketIO.writeVarString(mem, varOffset, this.id, 4096000);
        mem.set(PacketIO.PROTO_INT, offset + 12, varOffset - offset - 24);
        varOffset += PacketIO.writeVarString(mem, varOffset, this.titleKey, 4096000);
        mem.set(PacketIO.PROTO_INT, offset + 16, varOffset - offset - 24);
        if (location.length > 4096000) throw ProtocolException.arrayTooLong("Location", location.length, 4096000);
        varOffset += VarInt.set(mem, varOffset, this.location.length);
        
        for (var i = 0; i < this.location.length; i++) {
            mem.set(PacketIO.PROTO_INT, varOffset + i * 4, this.location[i].getValue());
        }
        varOffset += this.location.length * 4;
        mem.set(PacketIO.PROTO_INT, offset + 20, varOffset - offset - 24);
        varOffset += this.window.serializeWithTypeId(mem, varOffset);
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 24;
        size += PacketIO.stringSize(id);
    size += PacketIO.stringSize(titleKey);
    size += VarInt.size(location.length) + location.length * 4;
    size += window.computeSizeWithTypeId();

        return size;
    }

    public AssetEditorWorkspaceDockItem clone() {
        AssetEditorWorkspaceDockItem copy = new AssetEditorWorkspaceDockItem();
        copy.id = this.id;
        copy.titleKey = this.titleKey;
        copy.location = java.util.Arrays.copyOf(this.location, this.location.length);
        copy.relativeSize = this.relativeSize;
        copy.index = this.index;
        copy.window = this.window;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof AssetEditorWorkspaceDockItem other)) return false;
        return java.util.Objects.equals(this.id, other.id) && java.util.Objects.equals(this.titleKey, other.titleKey) && java.util.Arrays.equals(this.location, other.location) && this.relativeSize == other.relativeSize && this.index == other.index && java.util.Objects.equals(this.window, other.window);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + java.util.Objects.hashCode(id);
        result = 31 * result + java.util.Objects.hashCode(titleKey);
        result = 31 * result + java.util.Arrays.hashCode(location);
        result = 31 * result + Float.hashCode(relativeSize);
        result = 31 * result + Integer.hashCode(index);
        result = 31 * result + java.util.Objects.hashCode(window);
        return result;
    }

}