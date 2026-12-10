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


public class ServerSetFluid implements Packet, ToClientPacket {
    public static final int PACKET_ID = 142;
    public static final boolean IS_COMPRESSED = false;
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 21;
    public static final int VARIABLE_FIELD_COUNT = 0;
    public static final int VARIABLE_BLOCK_START = 21;
    public static final int MAX_SIZE = 21;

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
    public int y;
    public int z;
    public int fluidId;
    public byte fluidLevel;

    public ServerSetFluid() {
    }

    public ServerSetFluid(int chunkGridNetworkId, int x, int y, int z, int fluidId, byte fluidLevel) {
        this.chunkGridNetworkId = chunkGridNetworkId;
        this.x = x;
        this.y = y;
        this.z = z;
        this.fluidId = fluidId;
        this.fluidLevel = fluidLevel;
    }

    public ServerSetFluid(@Nonnull ServerSetFluid other) {
        this.chunkGridNetworkId = other.chunkGridNetworkId;
        this.x = other.x;
        this.y = other.y;
        this.z = other.z;
        this.fluidId = other.fluidId;
        this.fluidLevel = other.fluidLevel;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("ServerSetFluid", offset, (int) mem.byteSize());
        long needed = (long) offset + 21;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("ServerSetFluid", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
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
    
    public static int getY(MemorySegment mem) {
        return getY(mem, 0);
    }
    
    public static int getY(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 8);
    }
    
    public static int getZ(MemorySegment mem) {
        return getZ(mem, 0);
    }
    
    public static int getZ(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 12);
    }
    
    public static int getFluidId(MemorySegment mem) {
        return getFluidId(mem, 0);
    }
    
    public static int getFluidId(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 16);
    }
    
    public static byte getFluidLevel(MemorySegment mem) {
        return getFluidLevel(mem, 0);
    }
    
    public static byte getFluidLevel(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_BYTE, offset + 20);
    }
    
    
    
    
    
    public static ServerSetFluid toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static ServerSetFluid toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one ServerSetFluid and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static ServerSetFluid toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var result = new ServerSetFluid(
            mem.get(PacketIO.PROTO_INT, offset + 0),
            mem.get(PacketIO.PROTO_INT, offset + 4),
            mem.get(PacketIO.PROTO_INT, offset + 8),
            mem.get(PacketIO.PROTO_INT, offset + 12),
            mem.get(PacketIO.PROTO_INT, offset + 16),
            mem.get(PacketIO.PROTO_BYTE, offset + 20)
        );
        if (cursor != null) cursor.position = offset + 21;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_INT, offset + 0, this.chunkGridNetworkId);
        mem.set(PacketIO.PROTO_INT, offset + 4, this.x);
        mem.set(PacketIO.PROTO_INT, offset + 8, this.y);
        mem.set(PacketIO.PROTO_INT, offset + 12, this.z);
        mem.set(PacketIO.PROTO_INT, offset + 16, this.fluidId);
        mem.set(PacketIO.PROTO_BYTE, offset + 20, this.fluidLevel);
        
        
    
       return 21;
    }
    public int computeSize() {
        return 21;
    }

    public ServerSetFluid clone() {
        ServerSetFluid copy = new ServerSetFluid();
        copy.chunkGridNetworkId = this.chunkGridNetworkId;
        copy.x = this.x;
        copy.y = this.y;
        copy.z = this.z;
        copy.fluidId = this.fluidId;
        copy.fluidLevel = this.fluidLevel;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ServerSetFluid other)) return false;
        return this.chunkGridNetworkId == other.chunkGridNetworkId && this.x == other.x && this.y == other.y && this.z == other.z && this.fluidId == other.fluidId && this.fluidLevel == other.fluidLevel;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(chunkGridNetworkId, x, y, z, fluidId, fluidLevel);
    }

}