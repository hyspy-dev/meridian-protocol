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


public class NameplateUpdate extends ComponentUpdate {
    public static final int NULLABLE_BIT_FIELD_SIZE = 1;
    public static final int FIXED_BLOCK_SIZE = 4;
    public static final int VARIABLE_FIELD_COUNT = 1;
    public static final int VARIABLE_BLOCK_START = 4;
    public static final int MAX_SIZE = 16384009;

    @Nonnull public String text = "";
    @Nullable public Color color;

    public NameplateUpdate() {
    }

    public NameplateUpdate(@Nonnull String text, @Nullable Color color) {
        this.text = text;
        this.color = color;
    }

    public NameplateUpdate(@Nonnull NameplateUpdate other) {
        this.text = other.text;
        this.color = other.color;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("NameplateUpdate", offset, (int) mem.byteSize());
        long needed = (long) offset + 4;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("NameplateUpdate", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static String getText(MemorySegment mem) {
        return getText(mem, 0);
    }
    
    public static String getText(MemorySegment mem, int offset) {
        return PacketIO.readVarString("Text", mem, offset + 4, 4096000);
    }
    
    @Nullable
    public static Color getColor(MemorySegment mem) {
        return getColor(mem, 0);
    }
    
    @Nullable
    public static Color getColor(MemorySegment mem, int offset) {
        return hasColor(mem, offset) ? Color.toObject(mem, offset + 1): null;
    }
    
    public static boolean hasColor(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x01) != 0;
    }
    
    
    
    public static NameplateUpdate toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static NameplateUpdate toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one NameplateUpdate and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static NameplateUpdate toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 4;
        var varPos = 0;
        String v0;
        {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v0 = PacketIO.readVarString("Text", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        var result = new NameplateUpdate(
            v0,
            hasColor(mem, offset) ? Color.toObject(mem, offset + 1) : null
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        byte nullBits;
        nullBits = 0;
        if (this.color != null) nullBits |= 0x01;
        mem.set(PacketIO.PROTO_BYTE, offset + 0, nullBits);
        
        if (this.color != null) {
            this.color.serialize(mem, offset + 1);
        } else {
            mem.asSlice(offset + 1, 3).fill((byte) 0); 
        }
        var varOffset = offset + 4;
        varOffset += PacketIO.writeVarString(mem, varOffset, this.text, 4096000);
    
       return varOffset - offset;
    }
    @Override
    public int computeSize() {
        int size = 4;
        size += PacketIO.stringSize(text);

        return size;
    }

    public NameplateUpdate clone() {
        NameplateUpdate copy = new NameplateUpdate();
        copy.text = this.text;
        copy.color = this.color != null ? this.color.clone() : null;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof NameplateUpdate other)) return false;
        return java.util.Objects.equals(this.text, other.text) && java.util.Objects.equals(this.color, other.color);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(text, color);
    }

}