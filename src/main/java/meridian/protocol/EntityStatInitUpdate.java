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

public class EntityStatInitUpdate extends EntityStatUpdate {
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 5;
    public static final int VARIABLE_FIELD_COUNT = 1;
    public static final int VARIABLE_BLOCK_START = 5;
    public static final int MAX_SIZE = 1677721600;

    public float value;
    @Nonnull public java.util.Map<String, Modifier> modifiers = new java.util.HashMap<>();

    public EntityStatInitUpdate() {
    }

    public EntityStatInitUpdate(boolean predictable, float value, @Nonnull java.util.Map<String, Modifier> modifiers) {
        this.predictable = predictable;
        this.value = value;
        this.modifiers = modifiers;
    }

    public EntityStatInitUpdate(@Nonnull EntityStatInitUpdate other) {
        this.predictable = other.predictable;
        this.value = other.value;
        this.modifiers = other.modifiers;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("EntityStatInitUpdate", offset, (int) mem.byteSize());
        long needed = (long) offset + 5;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("EntityStatInitUpdate", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static boolean getPredictable(MemorySegment mem) {
        return getPredictable(mem, 0);
    }
    
    public static boolean getPredictable(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_BOOL, offset + 0);
    }
    
    public static float getValue(MemorySegment mem) {
        return getValue(mem, 0);
    }
    
    public static float getValue(MemorySegment mem, int offset) {
        return PacketIO.requireFinite(mem.get(PacketIO.PROTO_FLOAT, offset + 1), "Value");
    }
    
    public static java.util.Map<String, Modifier> getModifiers(MemorySegment mem) {
        return getModifiers(mem, 0);
    }
    
    public static java.util.Map<String, Modifier> getModifiers(MemorySegment mem, int offset) {
        var off = offset + 5;
        var packed = VarInt.getWithLength(mem, off);
        if (packed == -1L) throw ProtocolException.invalidVarInt("Modifiers");
        var len = (int) packed;
        if (len > 4096000) throw ProtocolException.dictionaryTooLarge("Modifiers", len, 4096000);
        
        off += (int) (packed >>> 32);
        if (off + (long) len * 7 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Modifiers", (int) java.lang.Math.min(off + (long) len * 7, Integer.MAX_VALUE), (int) mem.byteSize());
        java.util.Map<String, Modifier> data = new HashMap<>(len);
        for (var i = 0; i < len; i++) {
            var keyPacked = VarInt.getWithLength(mem, off);
                var key = PacketIO.readVarString("key", mem, off, 0, 4096000, keyPacked);
                off += (int) keyPacked + (int) (keyPacked >>> 32);
            var value = Modifier.toObject(mem, off);
                off += 6;
            if (data.put(key, value) != null) {
                throw ProtocolException.duplicateKey("Modifiers", key);
            }
        }
        return data;
    }
    
    
    
    
    
    public static EntityStatInitUpdate toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static EntityStatInitUpdate toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one EntityStatInitUpdate and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static EntityStatInitUpdate toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 5;
        var varPos = 0;
        java.util.Map<String, Modifier> v2;
        {
            var off = varBase + varPos;
            var packed = VarInt.getWithLength(mem, off);
            if (packed == -1L) throw ProtocolException.invalidVarInt("Modifiers");
            var len = (int) packed;
            if (len > 4096000) throw ProtocolException.dictionaryTooLarge("Modifiers", len, 4096000);
            
            off += (int) (packed >>> 32);
            if (off + (long) len * 7 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Modifiers", (int) java.lang.Math.min(off + (long) len * 7, Integer.MAX_VALUE), (int) mem.byteSize());
            v2 = new HashMap<>(len);
            for (var i = 0; i < len; i++) {
                var keyPacked = VarInt.getWithLength(mem, off);
                    var key = PacketIO.readVarString("key", mem, off, 0, 4096000, keyPacked);
                    off += (int) keyPacked + (int) (keyPacked >>> 32);
                var value = Modifier.toObject(mem, off);
                    off += 6;
                if (v2.put(key, value) != null) {
                    throw ProtocolException.duplicateKey("Modifiers", key);
                }
            }
            varPos = off - varBase;
        }
        var result = new EntityStatInitUpdate(
            mem.get(PacketIO.PROTO_BOOL, offset + 0),
            PacketIO.requireFinite(mem.get(PacketIO.PROTO_FLOAT, offset + 1), "Value"),
            v2
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_BOOL, offset + 0, this.predictable);
        PacketIO.requireFinite(this.value, "Value"); mem.set(PacketIO.PROTO_FLOAT, offset + 1, this.value);
        var varOffset = offset + 5;
        if (this.modifiers.size() > 4096000) throw ProtocolException.dictionaryTooLarge("Modifiers", modifiers.size(), 4096000);
        varOffset += VarInt.set(mem, varOffset, this.modifiers.size());
        for (var e : this.modifiers.entrySet()) {
            varOffset += PacketIO.writeVarString(mem, varOffset, e.getKey(), 4096000);
            varOffset += e.getValue().serialize(mem, varOffset);
        }
    
       return varOffset - offset;
    }
    @Override
    public int computeSize() {
        int size = 5;
        int modifiersSize = 0;
for (var kvp : modifiers.entrySet()) modifiersSize += PacketIO.stringSize(kvp.getKey()) + 6;
size += VarInt.size(modifiers.size()) + modifiersSize;

        return size;
    }

    public EntityStatInitUpdate clone() {
        EntityStatInitUpdate copy = new EntityStatInitUpdate();
        copy.predictable = this.predictable;
        copy.value = this.value;
        {
            java.util.Map<String, Modifier> m = new java.util.HashMap<>();
            for (var e : this.modifiers.entrySet()) { m.put(e.getKey(), e.getValue().clone()); }
            copy.modifiers = m;
        }
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof EntityStatInitUpdate other)) return false;
        return this.predictable == other.predictable && this.value == other.value && java.util.Objects.equals(this.modifiers, other.modifiers);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(predictable, value, modifiers);
    }

}