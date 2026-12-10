// Auto-generated - do not edit
package meridian.protocol;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.lang.foreign.MemorySegment;
import meridian.protocol.io.PacketIO;
import meridian.protocol.io.ProtocolException;
import meridian.protocol.io.ReadCursor;
import meridian.protocol.io.VarInt;


public abstract class EntityStatUpdate {
    public static final int MAX_SIZE = 1677721605;

        public boolean predictable;



    public static EntityStatUpdate toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }

    public static EntityStatUpdate toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }

    public static EntityStatUpdate toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // The subtype starts after the type id as encoded, which VarInt.size cannot report.
        long typeIdPacked = VarInt.getWithLength(mem, offset);
        int typeId = (int) typeIdPacked;
        int typeIdLen = (int) (typeIdPacked >>> 32);

        // A subtype may hold further values of this type, and decoding such a chain recurses
        // once per link. The cursor counts the links so the chain cannot outrun the stack.
        var walkCursor = cursor != null ? cursor : new ReadCursor();
        walkCursor.enterNested("EntityStatUpdate");
        try {
            return switch (typeId) {
                case 0 -> EntityStatInitUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                case 1 -> EntityStatPutModifierUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                case 2 -> EntityStatRemoveModifierUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                case 3 -> EntityStatAddUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                case 4 -> EntityStatSetUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                case 5 -> EntityStatMinimizeUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                case 6 -> EntityStatMaximizeUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                case 7 -> EntityStatResetUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                case 8 -> EntityStatMinUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                case 9 -> EntityStatMaxUpdate.toObject(mem, offset + typeIdLen, walkCursor);
                default -> throw ProtocolException.unknownPolymorphicType("EntityStatUpdate", typeId);
            };
        } finally {
            walkCursor.exitNested();
        }
    }


    public int getTypeId() {
        if (this instanceof EntityStatInitUpdate sub) { return 0; }
            if (this instanceof EntityStatPutModifierUpdate sub) { return 1; }
            if (this instanceof EntityStatRemoveModifierUpdate sub) { return 2; }
            if (this instanceof EntityStatAddUpdate sub) { return 3; }
            if (this instanceof EntityStatSetUpdate sub) { return 4; }
            if (this instanceof EntityStatMinimizeUpdate sub) { return 5; }
            if (this instanceof EntityStatMaximizeUpdate sub) { return 6; }
            if (this instanceof EntityStatResetUpdate sub) { return 7; }
            if (this instanceof EntityStatMinUpdate sub) { return 8; }
            if (this instanceof EntityStatMaxUpdate sub) { return 9; }
        throw new IllegalStateException("Unknown subtype: " + getClass().getName());
    }

    public abstract int serialize(@Nonnull MemorySegment mem, int offset);
    public abstract int computeSize();


    public int serializeWithTypeId(@Nonnull MemorySegment mem, int offset) {
        var len = VarInt.set(mem, offset, getTypeId());
        return len + serialize(mem, offset + len);
    }

    public int computeSizeWithTypeId() {
        return VarInt.size(getTypeId()) + computeSize();
    }
}