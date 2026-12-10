// Auto-generated - do not edit
package meridian.protocol.packets.world;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.lang.foreign.MemorySegment;
import meridian.protocol.NetworkChannel;
import meridian.protocol.Packet;
import meridian.protocol.ToServerPacket;
import meridian.protocol.ToClientPacket;
import meridian.protocol.io.PacketIO;
import meridian.protocol.io.ProtocolException;
import meridian.protocol.io.ReadCursor;
import meridian.protocol.io.VarInt;


public class SetColumn implements Packet, ToClientPacket {
    public static final int PACKET_ID = 138;
    public static final boolean IS_COMPRESSED = true;
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 4108;
    public static final int VARIABLE_FIELD_COUNT = 1;
    public static final int VARIABLE_BLOCK_START = 4108;
    public static final int MAX_SIZE = 4100113;

    @Override
    public int getId() {
        return PACKET_ID;
    }

    @Override
    public NetworkChannel getChannel() {
        return NetworkChannel.Chunks;
    }

    public int chunkGridNetworkId;
    public int x;
    public int z;
    @Nonnull public int[] heightmap = new int[0];
    @Nonnull public byte[] tintmap = new byte[0];

    public SetColumn() {
    }

    public SetColumn(int chunkGridNetworkId, int x, int z, @Nonnull int[] heightmap, @Nonnull byte[] tintmap) {
        this.chunkGridNetworkId = chunkGridNetworkId;
        this.x = x;
        this.z = z;
        this.heightmap = heightmap;
        this.tintmap = tintmap;
    }

    public SetColumn(@Nonnull SetColumn other) {
        this.chunkGridNetworkId = other.chunkGridNetworkId;
        this.x = other.x;
        this.z = other.z;
        this.heightmap = other.heightmap;
        this.tintmap = other.tintmap;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("SetColumn", offset, (int) mem.byteSize());
        long needed = (long) offset + 4108;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("SetColumn", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static int getChunkGridNetworkId(MemorySegment mem) {
        return getChunkGridNetworkId(mem, 0);
    }
    
    public static int getChunkGridNetworkId(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 0);
    }
    
    public static int getX(MemorySegment mem) {
        return getX(mem, 0);
    }
    
    public static int getX(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 4);
    }
    
    public static int getZ(MemorySegment mem) {
        return getZ(mem, 0);
    }
    
    public static int getZ(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 8);
    }
    
    public static int[] getHeightmap(MemorySegment mem) {
        return getHeightmap(mem, 0);
    }
    
    public static int[] getHeightmap(MemorySegment mem, int offset) {
        var off = offset + 12;
        var len = 1024;
        var lenOffset = 0;
        if (off + lenOffset + (long) len * 4 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Heightmap", (int) java.lang.Math.min(off + lenOffset + (long) len * 4, Integer.MAX_VALUE), (int) mem.byteSize());
        off += lenOffset;
        var data = new int[len];
        MemorySegment.copy(mem, PacketIO.PROTO_INT, off, data, 0, len);
        return data;
    }
    
    public static byte[] getTintmap(MemorySegment mem) {
        return getTintmap(mem, 0);
    }
    
    public static byte[] getTintmap(MemorySegment mem, int offset) {
        var off = offset + 4108;
        var packed = VarInt.getWithLength(mem, off);
        if (packed == -1L) throw ProtocolException.invalidVarInt("Tintmap");
        var len = (int) packed;
        if (len > 4096000) throw ProtocolException.arrayTooLong("Tintmap", len, 4096000);
        var lenOffset = (int) (packed >>> 32);
        if (off + lenOffset + len > mem.byteSize()) throw ProtocolException.bufferTooSmall("Tintmap", (int) java.lang.Math.min(off + lenOffset + len, Integer.MAX_VALUE), (int) mem.byteSize());
        off += lenOffset;
        var data = new byte[len];
        MemorySegment.copy(mem, PacketIO.PROTO_BYTE, off, data, 0, len);
        return data;
    }
    
    
    
    
    
    public static SetColumn toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static SetColumn toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one SetColumn and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static SetColumn toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 4108;
        var varPos = 0;
        int[] v3;
        {
            var off = offset + 12;
            var len = 1024;
            var lenOffset = 0;
            if (off + lenOffset + (long) len * 4 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Heightmap", (int) java.lang.Math.min(off + lenOffset + (long) len * 4, Integer.MAX_VALUE), (int) mem.byteSize());
            off += lenOffset;
            v3 = new int[len];
            MemorySegment.copy(mem, PacketIO.PROTO_INT, off, v3, 0, len);
        }
        
        byte[] v4;
        {
            var off = varBase + varPos;
            var packed = VarInt.getWithLength(mem, off);
            if (packed == -1L) throw ProtocolException.invalidVarInt("Tintmap");
            var len = (int) packed;
            if (len > 4096000) throw ProtocolException.arrayTooLong("Tintmap", len, 4096000);
            var lenOffset = (int) (packed >>> 32);
            if (off + lenOffset + len > mem.byteSize()) throw ProtocolException.bufferTooSmall("Tintmap", (int) java.lang.Math.min(off + lenOffset + len, Integer.MAX_VALUE), (int) mem.byteSize());
            off += lenOffset;
            v4 = new byte[len];
            MemorySegment.copy(mem, PacketIO.PROTO_BYTE, off, v4, 0, len);
            varPos = off + len - varBase;
        }
        var result = new SetColumn(
            mem.get(PacketIO.PROTO_INT, offset + 0),
            mem.get(PacketIO.PROTO_INT, offset + 4),
            mem.get(PacketIO.PROTO_INT, offset + 8),
            v3,
            v4
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_INT, offset + 0, this.chunkGridNetworkId);
        mem.set(PacketIO.PROTO_INT, offset + 4, this.x);
        mem.set(PacketIO.PROTO_INT, offset + 8, this.z);
        
        MemorySegment.copy(this.heightmap, 0, mem, PacketIO.PROTO_INT, offset + 12, this.heightmap.length);
        var varOffset = offset + 4108;
        if (tintmap.length > 4096000) throw ProtocolException.arrayTooLong("Tintmap", tintmap.length, 4096000);
        varOffset += VarInt.set(mem, varOffset, this.tintmap.length);
        
        MemorySegment.copy(this.tintmap, 0, mem, PacketIO.PROTO_BYTE, varOffset, this.tintmap.length);
        varOffset += this.tintmap.length * 1;
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 4108;
        size += VarInt.size(tintmap.length) + tintmap.length * 1;

        return size;
    }

    public SetColumn clone() {
        SetColumn copy = new SetColumn();
        copy.chunkGridNetworkId = this.chunkGridNetworkId;
        copy.x = this.x;
        copy.z = this.z;
        copy.heightmap = java.util.Arrays.copyOf(this.heightmap, this.heightmap.length);
        copy.tintmap = java.util.Arrays.copyOf(this.tintmap, this.tintmap.length);
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof SetColumn other)) return false;
        return this.chunkGridNetworkId == other.chunkGridNetworkId && this.x == other.x && this.z == other.z && java.util.Arrays.equals(this.heightmap, other.heightmap) && java.util.Arrays.equals(this.tintmap, other.tintmap);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Integer.hashCode(chunkGridNetworkId);
        result = 31 * result + Integer.hashCode(x);
        result = 31 * result + Integer.hashCode(z);
        result = 31 * result + java.util.Arrays.hashCode(heightmap);
        result = 31 * result + java.util.Arrays.hashCode(tintmap);
        return result;
    }

}