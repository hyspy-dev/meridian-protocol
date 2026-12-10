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
import java.util.HashMap;

public class ItemSoundSet {
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 0;
    public static final int VARIABLE_FIELD_COUNT = 2;
    public static final int VARIABLE_BLOCK_START = 8;
    public static final int MAX_SIZE = 36864018;

    @Nonnull public String id = "";
    @Nonnull public java.util.Map<ItemSoundEvent, Integer> soundEventIndices = new java.util.HashMap<>();

    public ItemSoundSet() {
    }

    public ItemSoundSet(@Nonnull String id, @Nonnull java.util.Map<ItemSoundEvent, Integer> soundEventIndices) {
        this.id = id;
        this.soundEventIndices = soundEventIndices;
    }

    public ItemSoundSet(@Nonnull ItemSoundSet other) {
        this.id = other.id;
        this.soundEventIndices = other.soundEventIndices;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("ItemSoundSet", offset, (int) mem.byteSize());
        long needed = (long) offset + 8;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("ItemSoundSet", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static String getId(MemorySegment mem) {
        return getId(mem, 0);
    }
    
    public static String getId(MemorySegment mem, int offset) {
        return PacketIO.readVarString("Id", mem, offset + getValidatedOffset(mem, offset, 0, 8, "Id"), 4096000);
    }
    
    public static java.util.Map<ItemSoundEvent, Integer> getSoundEventIndices(MemorySegment mem) {
        return getSoundEventIndices(mem, 0);
    }
    
    public static java.util.Map<ItemSoundEvent, Integer> getSoundEventIndices(MemorySegment mem, int offset) {
        var off = offset + getValidatedOffset(mem, offset, 4, 8, "SoundEventIndices");
        var packed = VarInt.getWithLength(mem, off);
        if (packed == -1L) throw ProtocolException.invalidVarInt("SoundEventIndices");
        var len = (int) packed;
        if (len > 4096000) throw ProtocolException.dictionaryTooLarge("SoundEventIndices", len, 4096000);
        
        off += (int) (packed >>> 32);
        if (off + (long) len * 5 > mem.byteSize()) throw ProtocolException.bufferTooSmall("SoundEventIndices", (int) java.lang.Math.min(off + (long) len * 5, Integer.MAX_VALUE), (int) mem.byteSize());
        java.util.Map<ItemSoundEvent, Integer> data = new HashMap<>(len);
        for (var i = 0; i < len; i++) {
            var key = ItemSoundEvent.fromValue(mem.get(PacketIO.PROTO_BYTE, off));
                off += 1;
            var value = mem.get(PacketIO.PROTO_INT, off);
                off += 4;
            if (data.put(key, value) != null) {
                throw ProtocolException.duplicateKey("SoundEventIndices", key);
            }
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
    
    public static ItemSoundSet toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static ItemSoundSet toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one ItemSoundSet and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static ItemSoundSet toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 8;
        var varPos = 0;
        String v0;
        requireSlot(mem, offset + 0, varPos, "Id");
        {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v0 = PacketIO.readVarString("Id", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        
        java.util.Map<ItemSoundEvent, Integer> v1;
        requireSlot(mem, offset + 4, varPos, "SoundEventIndices");
        {
            var off = varBase + varPos;
            var packed = VarInt.getWithLength(mem, off);
            if (packed == -1L) throw ProtocolException.invalidVarInt("SoundEventIndices");
            var len = (int) packed;
            if (len > 4096000) throw ProtocolException.dictionaryTooLarge("SoundEventIndices", len, 4096000);
            
            off += (int) (packed >>> 32);
            if (off + (long) len * 5 > mem.byteSize()) throw ProtocolException.bufferTooSmall("SoundEventIndices", (int) java.lang.Math.min(off + (long) len * 5, Integer.MAX_VALUE), (int) mem.byteSize());
            v1 = new HashMap<>(len);
            for (var i = 0; i < len; i++) {
                var key = ItemSoundEvent.fromValue(mem.get(PacketIO.PROTO_BYTE, off));
                    off += 1;
                var value = mem.get(PacketIO.PROTO_INT, off);
                    off += 4;
                if (v1.put(key, value) != null) {
                    throw ProtocolException.duplicateKey("SoundEventIndices", key);
                }
            }
            varPos = off - varBase;
        }
        var result = new ItemSoundSet(
            v0,
            v1
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        
        var varOffset = offset + 8;
        mem.set(PacketIO.PROTO_INT, offset + 0, varOffset - offset - 8);
        varOffset += PacketIO.writeVarString(mem, varOffset, this.id, 4096000);
        mem.set(PacketIO.PROTO_INT, offset + 4, varOffset - offset - 8);
        if (this.soundEventIndices.size() > 4096000) throw ProtocolException.dictionaryTooLarge("SoundEventIndices", soundEventIndices.size(), 4096000);
        varOffset += VarInt.set(mem, varOffset, this.soundEventIndices.size());
        for (var e : this.soundEventIndices.entrySet()) {
            mem.set(PacketIO.PROTO_BYTE, varOffset, (byte) e.getKey().getValue());
            varOffset += 1;
            mem.set(PacketIO.PROTO_INT, varOffset, e.getValue());
            varOffset += 4;
        }
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 8;
        size += PacketIO.stringSize(id);
    size += VarInt.size(soundEventIndices.size()) + soundEventIndices.size() * (1 + 4);

        return size;
    }

    public ItemSoundSet clone() {
        ItemSoundSet copy = new ItemSoundSet();
        copy.id = this.id;
        copy.soundEventIndices = new java.util.HashMap<>(this.soundEventIndices);
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ItemSoundSet other)) return false;
        return java.util.Objects.equals(this.id, other.id) && java.util.Objects.equals(this.soundEventIndices, other.soundEventIndices);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, soundEventIndices);
    }

}