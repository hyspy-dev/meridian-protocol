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


public class RemoveChunkGrid implements Packet, ToClientPacket {
    public static final int PACKET_ID = 125;
    public static final boolean IS_COMPRESSED = false;
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 4;
    public static final int VARIABLE_FIELD_COUNT = 0;
    public static final int VARIABLE_BLOCK_START = 4;
    public static final int MAX_SIZE = 4;

    @Override
    public int getId() {
        return PACKET_ID;
    }

    @Override
    public NetworkChannel getChannel() {
        return NetworkChannel.Chunks;
    }

    public int chunkGridNetworkId;

    public RemoveChunkGrid() {
    }

    public RemoveChunkGrid(int chunkGridNetworkId) {
        this.chunkGridNetworkId = chunkGridNetworkId;
    }

    public RemoveChunkGrid(@Nonnull RemoveChunkGrid other) {
        this.chunkGridNetworkId = other.chunkGridNetworkId;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("RemoveChunkGrid", offset, (int) mem.byteSize());
        long needed = (long) offset + 4;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("RemoveChunkGrid", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static int getChunkGridNetworkId(MemorySegment mem) {
        return getChunkGridNetworkId(mem, 0);
    }
    
    public static int getChunkGridNetworkId(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 0);
    }
    
    
    
    
    
    public static RemoveChunkGrid toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static RemoveChunkGrid toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one RemoveChunkGrid and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static RemoveChunkGrid toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var result = new RemoveChunkGrid(
            mem.get(PacketIO.PROTO_INT, offset + 0)
        );
        if (cursor != null) cursor.position = offset + 4;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_INT, offset + 0, this.chunkGridNetworkId);
        
        
    
       return 4;
    }
    public int computeSize() {
        return 4;
    }

    public RemoveChunkGrid clone() {
        RemoveChunkGrid copy = new RemoveChunkGrid();
        copy.chunkGridNetworkId = this.chunkGridNetworkId;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof RemoveChunkGrid other)) return false;
        return this.chunkGridNetworkId == other.chunkGridNetworkId;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(chunkGridNetworkId);
    }

}