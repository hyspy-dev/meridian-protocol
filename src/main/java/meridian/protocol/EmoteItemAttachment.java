// Auto-generated - do not edit
package meridian.protocol;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import meridian.protocol.io.PacketIO;
import meridian.protocol.io.ProtocolException;
import meridian.protocol.io.ReadCursor;
import meridian.protocol.io.VarInt;


public class EmoteItemAttachment {
    public static final int NULLABLE_BIT_FIELD_SIZE = 1;
    public static final int FIXED_BLOCK_SIZE = 1;
    public static final int VARIABLE_FIELD_COUNT = 2;
    public static final int VARIABLE_BLOCK_START = 9;
    public static final int MAX_SIZE = 32768019;

    @Nullable public String itemId;
    @Nullable public String attachmentPoint;

    public EmoteItemAttachment() {
    }

    public EmoteItemAttachment(@Nullable String itemId, @Nullable String attachmentPoint) {
        this.itemId = itemId;
        this.attachmentPoint = attachmentPoint;
    }

    public EmoteItemAttachment(@Nonnull EmoteItemAttachment other) {
        this.itemId = other.itemId;
        this.attachmentPoint = other.attachmentPoint;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("EmoteItemAttachment", offset, (int) mem.byteSize());
        long needed = (long) offset + 9;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("EmoteItemAttachment", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    @Nullable
    public static String getItemId(MemorySegment mem) {
        return getItemId(mem, 0);
    }
    
    @Nullable
    public static String getItemId(MemorySegment mem, int offset) {
        return hasItemId(mem, offset) ? PacketIO.readVarString("ItemId", mem, offset + getValidatedOffset(mem, offset, 1, 9, "ItemId"), 4096000): null;
    }
    
    @Nullable
    public static String getAttachmentPoint(MemorySegment mem) {
        return getAttachmentPoint(mem, 0);
    }
    
    @Nullable
    public static String getAttachmentPoint(MemorySegment mem, int offset) {
        return hasAttachmentPoint(mem, offset) ? PacketIO.readVarString("AttachmentPoint", mem, offset + getValidatedOffset(mem, offset, 5, 9, "AttachmentPoint"), 4096000): null;
    }
    
    public static boolean hasItemId(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x01) != 0;
    }
    
    public static boolean hasAttachmentPoint(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x02) != 0;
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
    
    public static EmoteItemAttachment toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static EmoteItemAttachment toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one EmoteItemAttachment and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static EmoteItemAttachment toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 9;
        var varPos = 0;
        String v0 = null;
        if (hasItemId(mem, offset)) {
            requireSlot(mem, offset + 1, varPos, "ItemId");
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v0 = PacketIO.readVarString("ItemId", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        } else {
            requireSlot(mem, offset + 1, -1, "ItemId");
        }
        
        String v1 = null;
        if (hasAttachmentPoint(mem, offset)) {
            requireSlot(mem, offset + 5, varPos, "AttachmentPoint");
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v1 = PacketIO.readVarString("AttachmentPoint", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        } else {
            requireSlot(mem, offset + 5, -1, "AttachmentPoint");
        }
        var result = new EmoteItemAttachment(
            v0,
            v1
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        byte nullBits;
        nullBits = 0;
        if (this.itemId != null) nullBits |= 0x01;
        if (this.attachmentPoint != null) nullBits |= 0x02;
        mem.set(PacketIO.PROTO_BYTE, offset + 0, nullBits);
        
        
        var varOffset = offset + 9;
        if (this.itemId != null) {
            mem.set(PacketIO.PROTO_INT, offset + 1, varOffset - offset - 9);
            varOffset += PacketIO.writeVarString(mem, varOffset, this.itemId, 4096000);
        } else {
            mem.set(PacketIO.PROTO_INT, offset + 1, -1);
        }
        if (this.attachmentPoint != null) {
            mem.set(PacketIO.PROTO_INT, offset + 5, varOffset - offset - 9);
            varOffset += PacketIO.writeVarString(mem, varOffset, this.attachmentPoint, 4096000);
        } else {
            mem.set(PacketIO.PROTO_INT, offset + 5, -1);
        }
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 9;
        if (itemId != null) size += PacketIO.stringSize(itemId);
    if (attachmentPoint != null) size += PacketIO.stringSize(attachmentPoint);

        return size;
    }

    public EmoteItemAttachment clone() {
        EmoteItemAttachment copy = new EmoteItemAttachment();
        copy.itemId = this.itemId;
        copy.attachmentPoint = this.attachmentPoint;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof EmoteItemAttachment other)) return false;
        return java.util.Objects.equals(this.itemId, other.itemId) && java.util.Objects.equals(this.attachmentPoint, other.attachmentPoint);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(itemId, attachmentPoint);
    }

}