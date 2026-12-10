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
import org.joml.*;

public class BlockCollisionEffect {
    public static final int NULLABLE_BIT_FIELD_SIZE = 1;
    public static final int FIXED_BLOCK_SIZE = 17;
    public static final int VARIABLE_FIELD_COUNT = 2;
    public static final int VARIABLE_BLOCK_START = 25;
    public static final int MAX_SIZE = 1677721600;

    @Nullable public String targetNodeName;
    public float radius;
    @Nullable public Vector3fc positionOffset;
    @Nullable public BlockCollisionEffectRule[] rules;

    public BlockCollisionEffect() {
    }

    public BlockCollisionEffect(@Nullable String targetNodeName, float radius, @Nullable Vector3fc positionOffset, @Nullable BlockCollisionEffectRule[] rules) {
        this.targetNodeName = targetNodeName;
        this.radius = radius;
        this.positionOffset = positionOffset;
        this.rules = rules;
    }

    public BlockCollisionEffect(@Nonnull BlockCollisionEffect other) {
        this.targetNodeName = other.targetNodeName;
        this.radius = other.radius;
        this.positionOffset = other.positionOffset;
        this.rules = other.rules;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("BlockCollisionEffect", offset, (int) mem.byteSize());
        long needed = (long) offset + 25;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("BlockCollisionEffect", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    @Nullable
    public static String getTargetNodeName(MemorySegment mem) {
        return getTargetNodeName(mem, 0);
    }
    
    @Nullable
    public static String getTargetNodeName(MemorySegment mem, int offset) {
        return hasTargetNodeName(mem, offset) ? PacketIO.readVarString("TargetNodeName", mem, offset + getValidatedOffset(mem, offset, 17, 25, "TargetNodeName"), 4096000): null;
    }
    
    public static float getRadius(MemorySegment mem) {
        return getRadius(mem, 0);
    }
    
    public static float getRadius(MemorySegment mem, int offset) {
        return PacketIO.requireFinite(mem.get(PacketIO.PROTO_FLOAT, offset + 1), "Radius");
    }
    
    @Nullable
    public static Vector3fc getPositionOffset(MemorySegment mem) {
        return getPositionOffset(mem, 0);
    }
    
    @Nullable
    public static Vector3fc getPositionOffset(MemorySegment mem, int offset) {
        return hasPositionOffset(mem, offset) ? PacketIO.requireFinite(PacketIO.readVector3f(mem, offset + 5), "PositionOffset"): null;
    }
    
    @Nullable
    public static BlockCollisionEffectRule[] getRules(MemorySegment mem) {
        return getRules(mem, 0);
    }
    
    @Nullable
    public static BlockCollisionEffectRule[] getRules(MemorySegment mem, int offset) {
        if (!hasRules(mem, offset)) return null;
        var walkCursor = new ReadCursor();
        var off = offset + getValidatedOffset(mem, offset, 21, 25, "Rules");
        var packed = VarInt.getWithLength(mem, off);
        if (packed == -1L) throw ProtocolException.invalidVarInt("Rules");
        var len = (int) packed;
        if (len > 4096000) throw ProtocolException.arrayTooLong("Rules", len, 4096000);
        var lenOffset = (int) (packed >>> 32);
        if (off + lenOffset + (long) len * 8 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Rules", (int) java.lang.Math.min(off + lenOffset + (long) len * 8, Integer.MAX_VALUE), (int) mem.byteSize());
        off += lenOffset;
        var data = new BlockCollisionEffectRule[len];
        for (var i = 0; i < len; i++) {
            data[i] = BlockCollisionEffectRule.toObject(mem, off, walkCursor);
            off = walkCursor.position;
        }
        return data;
    }
    
    public static boolean hasPositionOffset(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x01) != 0;
    }
    
    public static boolean hasTargetNodeName(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x02) != 0;
    }
    
    public static boolean hasRules(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x04) != 0;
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
    
    public static BlockCollisionEffect toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static BlockCollisionEffect toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one BlockCollisionEffect and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static BlockCollisionEffect toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 25;
        var varPos = 0;
        var walkCursor = cursor != null ? cursor : new ReadCursor();
        String v0 = null;
        if (hasTargetNodeName(mem, offset)) {
            requireSlot(mem, offset + 17, varPos, "TargetNodeName");
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v0 = PacketIO.readVarString("TargetNodeName", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        } else {
            requireSlot(mem, offset + 17, -1, "TargetNodeName");
        }
        
        BlockCollisionEffectRule[] v3 = null;
        if (hasRules(mem, offset)) {
            requireSlot(mem, offset + 21, varPos, "Rules");
            var off = varBase + varPos;
            var packed = VarInt.getWithLength(mem, off);
            if (packed == -1L) throw ProtocolException.invalidVarInt("Rules");
            var len = (int) packed;
            if (len > 4096000) throw ProtocolException.arrayTooLong("Rules", len, 4096000);
            var lenOffset = (int) (packed >>> 32);
            if (off + lenOffset + (long) len * 8 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Rules", (int) java.lang.Math.min(off + lenOffset + (long) len * 8, Integer.MAX_VALUE), (int) mem.byteSize());
            off += lenOffset;
            v3 = new BlockCollisionEffectRule[len];
            for (var i = 0; i < len; i++) {
                v3[i] = BlockCollisionEffectRule.toObject(mem, off, walkCursor);
                off = walkCursor.position;
            }
            varPos = off - varBase;
        } else {
            requireSlot(mem, offset + 21, -1, "Rules");
        }
        var result = new BlockCollisionEffect(
            v0,
            PacketIO.requireFinite(mem.get(PacketIO.PROTO_FLOAT, offset + 1), "Radius"),
            hasPositionOffset(mem, offset) ? PacketIO.requireFinite(PacketIO.readVector3f(mem, offset + 5), "PositionOffset") : null,
            v3
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        byte nullBits;
        nullBits = 0;
        if (this.positionOffset != null) nullBits |= 0x01;
        if (this.targetNodeName != null) nullBits |= 0x02;
        if (this.rules != null) nullBits |= 0x04;
        mem.set(PacketIO.PROTO_BYTE, offset + 0, nullBits);
        
        PacketIO.requireFinite(this.radius, "Radius"); mem.set(PacketIO.PROTO_FLOAT, offset + 1, this.radius);
        if (this.positionOffset != null) {
            PacketIO.requireFinite(this.positionOffset, "PositionOffset"); PacketIO.writeVector3f(mem, offset + 5, this.positionOffset);
        } else {
            mem.asSlice(offset + 5, 12).fill((byte) 0); 
        }
        var varOffset = offset + 25;
        if (this.targetNodeName != null) {
            mem.set(PacketIO.PROTO_INT, offset + 17, varOffset - offset - 25);
            varOffset += PacketIO.writeVarString(mem, varOffset, this.targetNodeName, 4096000);
        } else {
            mem.set(PacketIO.PROTO_INT, offset + 17, -1);
        }
        if (this.rules != null) {
            mem.set(PacketIO.PROTO_INT, offset + 21, varOffset - offset - 25);
            if (rules.length > 4096000) throw ProtocolException.arrayTooLong("Rules", rules.length, 4096000);
            varOffset += VarInt.set(mem, varOffset, this.rules.length);
            
            var rulesValueOffset = 0;
            for (var i = 0; i < this.rules.length; i++) {
                rulesValueOffset += this.rules[i].serialize(mem, varOffset + rulesValueOffset);
            }
            varOffset += rulesValueOffset;
        } else {
            mem.set(PacketIO.PROTO_INT, offset + 21, -1);
        }
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 25;
        if (targetNodeName != null) size += PacketIO.stringSize(targetNodeName);
    if (rules != null) {
        int rulesSize = 0;
for (var elem : rules) rulesSize += elem.computeSize();
size += VarInt.size(rules.length) + rulesSize;
    }

        return size;
    }

    public BlockCollisionEffect clone() {
        BlockCollisionEffect copy = new BlockCollisionEffect();
        copy.targetNodeName = this.targetNodeName;
        copy.radius = this.radius;
        copy.positionOffset = this.positionOffset;
        copy.rules = this.rules != null ? java.util.Arrays.stream(this.rules).map(e -> e.clone()).toArray(BlockCollisionEffectRule[]::new) : null;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BlockCollisionEffect other)) return false;
        return java.util.Objects.equals(this.targetNodeName, other.targetNodeName) && this.radius == other.radius && java.util.Objects.equals(this.positionOffset, other.positionOffset) && java.util.Arrays.equals(this.rules, other.rules);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + java.util.Objects.hashCode(targetNodeName);
        result = 31 * result + Float.hashCode(radius);
        result = 31 * result + java.util.Objects.hashCode(positionOffset);
        result = 31 * result + java.util.Arrays.hashCode(rules);
        return result;
    }

}