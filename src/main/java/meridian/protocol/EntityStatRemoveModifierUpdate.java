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


public class EntityStatRemoveModifierUpdate extends EntityStatUpdate {
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 1;
    public static final int VARIABLE_FIELD_COUNT = 1;
    public static final int VARIABLE_BLOCK_START = 1;
    public static final int MAX_SIZE = 16384006;

    @Nonnull public String key = "";

    public EntityStatRemoveModifierUpdate() {
    }

    public EntityStatRemoveModifierUpdate(boolean predictable, @Nonnull String key) {
        this.predictable = predictable;
        this.key = key;
    }

    public EntityStatRemoveModifierUpdate(@Nonnull EntityStatRemoveModifierUpdate other) {
        this.predictable = other.predictable;
        this.key = other.key;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("EntityStatRemoveModifierUpdate", offset, (int) mem.byteSize());
        long needed = (long) offset + 1;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("EntityStatRemoveModifierUpdate", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static boolean getPredictable(MemorySegment mem) {
        return getPredictable(mem, 0);
    }
    
    public static boolean getPredictable(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_BOOL, offset + 0);
    }
    
    public static String getKey(MemorySegment mem) {
        return getKey(mem, 0);
    }
    
    public static String getKey(MemorySegment mem, int offset) {
        return PacketIO.readVarString("Key", mem, offset + 1, 4096000);
    }
    
    
    
    
    
    public static EntityStatRemoveModifierUpdate toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static EntityStatRemoveModifierUpdate toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one EntityStatRemoveModifierUpdate and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static EntityStatRemoveModifierUpdate toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 1;
        var varPos = 0;
        String v1;
        {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v1 = PacketIO.readVarString("Key", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        var result = new EntityStatRemoveModifierUpdate(
            mem.get(PacketIO.PROTO_BOOL, offset + 0),
            v1
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_BOOL, offset + 0, this.predictable);
        var varOffset = offset + 1;
        varOffset += PacketIO.writeVarString(mem, varOffset, this.key, 4096000);
    
       return varOffset - offset;
    }
    @Override
    public int computeSize() {
        int size = 1;
        size += PacketIO.stringSize(key);

        return size;
    }

    public EntityStatRemoveModifierUpdate clone() {
        EntityStatRemoveModifierUpdate copy = new EntityStatRemoveModifierUpdate();
        copy.predictable = this.predictable;
        copy.key = this.key;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof EntityStatRemoveModifierUpdate other)) return false;
        return this.predictable == other.predictable && java.util.Objects.equals(this.key, other.key);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(predictable, key);
    }

}