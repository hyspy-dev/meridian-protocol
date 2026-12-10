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


public class EntityStatAddUpdate extends EntityStatUpdate {
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 5;
    public static final int VARIABLE_FIELD_COUNT = 0;
    public static final int VARIABLE_BLOCK_START = 5;
    public static final int MAX_SIZE = 5;

    public float amount;

    public EntityStatAddUpdate() {
    }

    public EntityStatAddUpdate(boolean predictable, float amount) {
        this.predictable = predictable;
        this.amount = amount;
    }

    public EntityStatAddUpdate(@Nonnull EntityStatAddUpdate other) {
        this.predictable = other.predictable;
        this.amount = other.amount;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("EntityStatAddUpdate", offset, (int) mem.byteSize());
        long needed = (long) offset + 5;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("EntityStatAddUpdate", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static boolean getPredictable(MemorySegment mem) {
        return getPredictable(mem, 0);
    }
    
    public static boolean getPredictable(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_BOOL, offset + 0);
    }
    
    public static float getAmount(MemorySegment mem) {
        return getAmount(mem, 0);
    }
    
    public static float getAmount(MemorySegment mem, int offset) {
        return PacketIO.requireFinite(mem.get(PacketIO.PROTO_FLOAT, offset + 1), "Amount");
    }
    
    
    
    
    
    public static EntityStatAddUpdate toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static EntityStatAddUpdate toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one EntityStatAddUpdate and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static EntityStatAddUpdate toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var result = new EntityStatAddUpdate(
            mem.get(PacketIO.PROTO_BOOL, offset + 0),
            PacketIO.requireFinite(mem.get(PacketIO.PROTO_FLOAT, offset + 1), "Amount")
        );
        if (cursor != null) cursor.position = offset + 5;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_BOOL, offset + 0, this.predictable);
        PacketIO.requireFinite(this.amount, "Amount"); mem.set(PacketIO.PROTO_FLOAT, offset + 1, this.amount);
        
        
    
       return 5;
    }
    @Override
    public int computeSize() {
        return 5;
    }

    public EntityStatAddUpdate clone() {
        EntityStatAddUpdate copy = new EntityStatAddUpdate();
        copy.predictable = this.predictable;
        copy.amount = this.amount;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof EntityStatAddUpdate other)) return false;
        return this.predictable == other.predictable && this.amount == other.amount;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(predictable, amount);
    }

}