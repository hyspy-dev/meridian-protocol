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


public class EntityStatPutModifierUpdate extends EntityStatUpdate {
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 7;
    public static final int VARIABLE_FIELD_COUNT = 1;
    public static final int VARIABLE_BLOCK_START = 7;
    public static final int MAX_SIZE = 16384012;

    @Nonnull public String key = "";
    @Nonnull public Modifier modifier = new Modifier();

    public EntityStatPutModifierUpdate() {
    }

    public EntityStatPutModifierUpdate(boolean predictable, @Nonnull String key, @Nonnull Modifier modifier) {
        this.predictable = predictable;
        this.key = key;
        this.modifier = modifier;
    }

    public EntityStatPutModifierUpdate(@Nonnull EntityStatPutModifierUpdate other) {
        this.predictable = other.predictable;
        this.key = other.key;
        this.modifier = other.modifier;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("EntityStatPutModifierUpdate", offset, (int) mem.byteSize());
        long needed = (long) offset + 7;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("EntityStatPutModifierUpdate", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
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
        return PacketIO.readVarString("Key", mem, offset + 7, 4096000);
    }
    
    public static Modifier getModifier(MemorySegment mem) {
        return getModifier(mem, 0);
    }
    
    public static Modifier getModifier(MemorySegment mem, int offset) {
        return Modifier.toObject(mem, offset + 1);
    }
    
    
    
    
    
    public static EntityStatPutModifierUpdate toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static EntityStatPutModifierUpdate toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one EntityStatPutModifierUpdate and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static EntityStatPutModifierUpdate toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 7;
        var varPos = 0;
        String v1;
        {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v1 = PacketIO.readVarString("Key", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        var result = new EntityStatPutModifierUpdate(
            mem.get(PacketIO.PROTO_BOOL, offset + 0),
            v1,
            Modifier.toObject(mem, offset + 1)
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_BOOL, offset + 0, this.predictable);
        this.modifier.serialize(mem, offset + 1);
        var varOffset = offset + 7;
        varOffset += PacketIO.writeVarString(mem, varOffset, this.key, 4096000);
    
       return varOffset - offset;
    }
    @Override
    public int computeSize() {
        int size = 7;
        size += PacketIO.stringSize(key);

        return size;
    }

    public EntityStatPutModifierUpdate clone() {
        EntityStatPutModifierUpdate copy = new EntityStatPutModifierUpdate();
        copy.predictable = this.predictable;
        copy.key = this.key;
        copy.modifier = this.modifier.clone();
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof EntityStatPutModifierUpdate other)) return false;
        return this.predictable == other.predictable && java.util.Objects.equals(this.key, other.key) && java.util.Objects.equals(this.modifier, other.modifier);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(predictable, key, modifier);
    }

}