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


public class SetChunkHeightmap implements Packet, ToClientPacket {
    public static final int PACKET_ID = 132;
    public static final boolean IS_COMPRESSED = true;
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 4108;
    public static final int VARIABLE_FIELD_COUNT = 0;
    public static final int VARIABLE_BLOCK_START = 4108;
    public static final int MAX_SIZE = 4108;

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

    public SetChunkHeightmap() {
    }

    public SetChunkHeightmap(int chunkGridNetworkId, int x, int z, @Nonnull int[] heightmap) {
        this.chunkGridNetworkId = chunkGridNetworkId;
        this.x = x;
        this.z = z;
        this.heightmap = heightmap;
    }

    public SetChunkHeightmap(@Nonnull SetChunkHeightmap other) {
        this.chunkGridNetworkId = other.chunkGridNetworkId;
        this.x = other.x;
        this.z = other.z;
        this.heightmap = other.heightmap;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("SetChunkHeightmap", offset, (int) mem.byteSize());
        long needed = (long) offset + 4108;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("SetChunkHeightmap", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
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
    
    
    
    
    
    public static SetChunkHeightmap toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static SetChunkHeightmap toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one SetChunkHeightmap and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static SetChunkHeightmap toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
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
        var result = new SetChunkHeightmap(
            mem.get(PacketIO.PROTO_INT, offset + 0),
            mem.get(PacketIO.PROTO_INT, offset + 4),
            mem.get(PacketIO.PROTO_INT, offset + 8),
            v3
        );
        if (cursor != null) cursor.position = offset + 4108;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_INT, offset + 0, this.chunkGridNetworkId);
        mem.set(PacketIO.PROTO_INT, offset + 4, this.x);
        mem.set(PacketIO.PROTO_INT, offset + 8, this.z);
        
        MemorySegment.copy(this.heightmap, 0, mem, PacketIO.PROTO_INT, offset + 12, this.heightmap.length);
        
        
    
       return 4108;
    }
    public int computeSize() {
        return 4108;
    }

    public SetChunkHeightmap clone() {
        SetChunkHeightmap copy = new SetChunkHeightmap();
        copy.chunkGridNetworkId = this.chunkGridNetworkId;
        copy.x = this.x;
        copy.z = this.z;
        copy.heightmap = java.util.Arrays.copyOf(this.heightmap, this.heightmap.length);
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof SetChunkHeightmap other)) return false;
        return this.chunkGridNetworkId == other.chunkGridNetworkId && this.x == other.x && this.z == other.z && java.util.Arrays.equals(this.heightmap, other.heightmap);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Integer.hashCode(chunkGridNetworkId);
        result = 31 * result + Integer.hashCode(x);
        result = 31 * result + Integer.hashCode(z);
        result = 31 * result + java.util.Arrays.hashCode(heightmap);
        return result;
    }

}