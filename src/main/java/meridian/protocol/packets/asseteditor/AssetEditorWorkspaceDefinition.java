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


public class AssetEditorWorkspaceDefinition {
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 0;
    public static final int VARIABLE_FIELD_COUNT = 3;
    public static final int VARIABLE_BLOCK_START = 12;
    public static final int MAX_SIZE = 1677721600;

    @Nonnull public String id = "";
    @Nonnull public String titleKey = "";
    @Nonnull public AssetEditorWorkspaceDockItem[] dockItems = new AssetEditorWorkspaceDockItem[0];

    public AssetEditorWorkspaceDefinition() {
    }

    public AssetEditorWorkspaceDefinition(@Nonnull String id, @Nonnull String titleKey, @Nonnull AssetEditorWorkspaceDockItem[] dockItems) {
        this.id = id;
        this.titleKey = titleKey;
        this.dockItems = dockItems;
    }

    public AssetEditorWorkspaceDefinition(@Nonnull AssetEditorWorkspaceDefinition other) {
        this.id = other.id;
        this.titleKey = other.titleKey;
        this.dockItems = other.dockItems;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("AssetEditorWorkspaceDefinition", offset, (int) mem.byteSize());
        long needed = (long) offset + 12;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("AssetEditorWorkspaceDefinition", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static String getId(MemorySegment mem) {
        return getId(mem, 0);
    }
    
    public static String getId(MemorySegment mem, int offset) {
        return PacketIO.readVarString("Id", mem, offset + getValidatedOffset(mem, offset, 0, 12, "Id"), 4096000);
    }
    
    public static String getTitleKey(MemorySegment mem) {
        return getTitleKey(mem, 0);
    }
    
    public static String getTitleKey(MemorySegment mem, int offset) {
        return PacketIO.readVarString("TitleKey", mem, offset + getValidatedOffset(mem, offset, 4, 12, "TitleKey"), 4096000);
    }
    
    public static AssetEditorWorkspaceDockItem[] getDockItems(MemorySegment mem) {
        return getDockItems(mem, 0);
    }
    
    public static AssetEditorWorkspaceDockItem[] getDockItems(MemorySegment mem, int offset) {
        var walkCursor = new ReadCursor();
        var off = offset + getValidatedOffset(mem, offset, 8, 12, "DockItems");
        var packed = VarInt.getWithLength(mem, off);
        if (packed == -1L) throw ProtocolException.invalidVarInt("DockItems");
        var len = (int) packed;
        if (len > 4096000) throw ProtocolException.arrayTooLong("DockItems", len, 4096000);
        var lenOffset = (int) (packed >>> 32);
        if (off + lenOffset + (long) len * 24 > mem.byteSize()) throw ProtocolException.bufferTooSmall("DockItems", (int) java.lang.Math.min(off + lenOffset + (long) len * 24, Integer.MAX_VALUE), (int) mem.byteSize());
        off += lenOffset;
        var data = new AssetEditorWorkspaceDockItem[len];
        for (var i = 0; i < len; i++) {
            data[i] = AssetEditorWorkspaceDockItem.toObject(mem, off, walkCursor);
            off = walkCursor.position;
        }
        return data;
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
    
    public static AssetEditorWorkspaceDefinition toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static AssetEditorWorkspaceDefinition toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one AssetEditorWorkspaceDefinition and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static AssetEditorWorkspaceDefinition toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 12;
        var varPos = 0;
        var walkCursor = cursor != null ? cursor : new ReadCursor();
        String v0;
        requireSlot(mem, offset + 0, varPos, "Id");
        {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v0 = PacketIO.readVarString("Id", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        
        String v1;
        requireSlot(mem, offset + 4, varPos, "TitleKey");
        {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v1 = PacketIO.readVarString("TitleKey", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        
        AssetEditorWorkspaceDockItem[] v2;
        requireSlot(mem, offset + 8, varPos, "DockItems");
        {
            var off = varBase + varPos;
            var packed = VarInt.getWithLength(mem, off);
            if (packed == -1L) throw ProtocolException.invalidVarInt("DockItems");
            var len = (int) packed;
            if (len > 4096000) throw ProtocolException.arrayTooLong("DockItems", len, 4096000);
            var lenOffset = (int) (packed >>> 32);
            if (off + lenOffset + (long) len * 24 > mem.byteSize()) throw ProtocolException.bufferTooSmall("DockItems", (int) java.lang.Math.min(off + lenOffset + (long) len * 24, Integer.MAX_VALUE), (int) mem.byteSize());
            off += lenOffset;
            v2 = new AssetEditorWorkspaceDockItem[len];
            for (var i = 0; i < len; i++) {
                v2[i] = AssetEditorWorkspaceDockItem.toObject(mem, off, walkCursor);
                off = walkCursor.position;
            }
            varPos = off - varBase;
        }
        var result = new AssetEditorWorkspaceDefinition(
            v0,
            v1,
            v2
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        
        var varOffset = offset + 12;
        mem.set(PacketIO.PROTO_INT, offset + 0, varOffset - offset - 12);
        varOffset += PacketIO.writeVarString(mem, varOffset, this.id, 4096000);
        mem.set(PacketIO.PROTO_INT, offset + 4, varOffset - offset - 12);
        varOffset += PacketIO.writeVarString(mem, varOffset, this.titleKey, 4096000);
        mem.set(PacketIO.PROTO_INT, offset + 8, varOffset - offset - 12);
        if (dockItems.length > 4096000) throw ProtocolException.arrayTooLong("DockItems", dockItems.length, 4096000);
        varOffset += VarInt.set(mem, varOffset, this.dockItems.length);
        
        var dockItemsValueOffset = 0;
        for (var i = 0; i < this.dockItems.length; i++) {
            dockItemsValueOffset += this.dockItems[i].serialize(mem, varOffset + dockItemsValueOffset);
        }
        varOffset += dockItemsValueOffset;
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 12;
        size += PacketIO.stringSize(id);
    size += PacketIO.stringSize(titleKey);
    int dockItemsSize = 0;
for (var elem : dockItems) dockItemsSize += elem.computeSize();
size += VarInt.size(dockItems.length) + dockItemsSize;

        return size;
    }

    public AssetEditorWorkspaceDefinition clone() {
        AssetEditorWorkspaceDefinition copy = new AssetEditorWorkspaceDefinition();
        copy.id = this.id;
        copy.titleKey = this.titleKey;
        copy.dockItems = java.util.Arrays.stream(this.dockItems).map(e -> e.clone()).toArray(AssetEditorWorkspaceDockItem[]::new);
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof AssetEditorWorkspaceDefinition other)) return false;
        return java.util.Objects.equals(this.id, other.id) && java.util.Objects.equals(this.titleKey, other.titleKey) && java.util.Arrays.equals(this.dockItems, other.dockItems);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + java.util.Objects.hashCode(id);
        result = 31 * result + java.util.Objects.hashCode(titleKey);
        result = 31 * result + java.util.Arrays.hashCode(dockItems);
        return result;
    }

}