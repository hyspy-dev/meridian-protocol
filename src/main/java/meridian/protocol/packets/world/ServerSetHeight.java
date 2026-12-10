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


public class ServerSetHeight implements Packet, ToClientPacket {
    public static final int PACKET_ID = 183;
    public static final boolean IS_COMPRESSED = false;
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 16;
    public static final int VARIABLE_FIELD_COUNT = 0;
    public static final int VARIABLE_BLOCK_START = 16;
    public static final int MAX_SIZE = 16;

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
    public int height;

    public ServerSetHeight() {
    }

    public ServerSetHeight(int chunkGridNetworkId, int x, int z, int height) {
        this.chunkGridNetworkId = chunkGridNetworkId;
        this.x = x;
        this.z = z;
        this.height = height;
    }

    public ServerSetHeight(@Nonnull ServerSetHeight other) {
        this.chunkGridNetworkId = other.chunkGridNetworkId;
        this.x = other.x;
        this.z = other.z;
        this.height = other.height;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("ServerSetHeight", offset, (int) mem.byteSize());
        long needed = (long) offset + 16;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("ServerSetHeight", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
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
    
    public static int getHeight(MemorySegment mem) {
        return getHeight(mem, 0);
    }
    
    public static int getHeight(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 12);
    }
    
    
    
    
    
    public static ServerSetHeight toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static ServerSetHeight toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one ServerSetHeight and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static ServerSetHeight toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var result = new ServerSetHeight(
            mem.get(PacketIO.PROTO_INT, offset + 0),
            mem.get(PacketIO.PROTO_INT, offset + 4),
            mem.get(PacketIO.PROTO_INT, offset + 8),
            mem.get(PacketIO.PROTO_INT, offset + 12)
        );
        if (cursor != null) cursor.position = offset + 16;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_INT, offset + 0, this.chunkGridNetworkId);
        mem.set(PacketIO.PROTO_INT, offset + 4, this.x);
        mem.set(PacketIO.PROTO_INT, offset + 8, this.z);
        mem.set(PacketIO.PROTO_INT, offset + 12, this.height);
        
        
    
       return 16;
    }
    public int computeSize() {
        return 16;
    }

    public ServerSetHeight clone() {
        ServerSetHeight copy = new ServerSetHeight();
        copy.chunkGridNetworkId = this.chunkGridNetworkId;
        copy.x = this.x;
        copy.z = this.z;
        copy.height = this.height;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ServerSetHeight other)) return false;
        return this.chunkGridNetworkId == other.chunkGridNetworkId && this.x == other.x && this.z == other.z && this.height == other.height;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(chunkGridNetworkId, x, z, height);
    }

}