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
import org.joml.*;

public class AddBoundedChunkGrid implements Packet, ToClientPacket {
    public static final int PACKET_ID = 124;
    public static final boolean IS_COMPRESSED = false;
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 23;
    public static final int VARIABLE_FIELD_COUNT = 0;
    public static final int VARIABLE_BLOCK_START = 23;
    public static final int MAX_SIZE = 23;

    @Override
    public int getId() {
        return PACKET_ID;
    }

    @Override
    public NetworkChannel getChannel() {
        return NetworkChannel.Chunks;
    }

    public int chunkGridNetworkId;
    public byte xSize;
    public byte ySize;
    public byte zSize;
    public int attachedEntityNetworkId;
    @Nonnull public Vector3fc localPivotPoint = PacketIO.ZERO_VECTOR3;

    public AddBoundedChunkGrid() {
    }

    public AddBoundedChunkGrid(int chunkGridNetworkId, byte xSize, byte ySize, byte zSize, int attachedEntityNetworkId, @Nonnull Vector3fc localPivotPoint) {
        this.chunkGridNetworkId = chunkGridNetworkId;
        this.xSize = xSize;
        this.ySize = ySize;
        this.zSize = zSize;
        this.attachedEntityNetworkId = attachedEntityNetworkId;
        this.localPivotPoint = localPivotPoint;
    }

    public AddBoundedChunkGrid(@Nonnull AddBoundedChunkGrid other) {
        this.chunkGridNetworkId = other.chunkGridNetworkId;
        this.xSize = other.xSize;
        this.ySize = other.ySize;
        this.zSize = other.zSize;
        this.attachedEntityNetworkId = other.attachedEntityNetworkId;
        this.localPivotPoint = other.localPivotPoint;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("AddBoundedChunkGrid", offset, (int) mem.byteSize());
        long needed = (long) offset + 23;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("AddBoundedChunkGrid", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static int getChunkGridNetworkId(MemorySegment mem) {
        return getChunkGridNetworkId(mem, 0);
    }
    
    public static int getChunkGridNetworkId(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 0);
    }
    
    public static byte getXSize(MemorySegment mem) {
        return getXSize(mem, 0);
    }
    
    public static byte getXSize(MemorySegment mem, int offset) {
        var value = mem.get(PacketIO.PROTO_BYTE, offset + 4);
        if (value < 1 || value > 4) throw ProtocolException.valueOutOfRange("XSize", value, 1, 4);
        return value;
    }
    
    public static byte getYSize(MemorySegment mem) {
        return getYSize(mem, 0);
    }
    
    public static byte getYSize(MemorySegment mem, int offset) {
        var value = mem.get(PacketIO.PROTO_BYTE, offset + 5);
        if (value < 1 || value > 4) throw ProtocolException.valueOutOfRange("YSize", value, 1, 4);
        return value;
    }
    
    public static byte getZSize(MemorySegment mem) {
        return getZSize(mem, 0);
    }
    
    public static byte getZSize(MemorySegment mem, int offset) {
        var value = mem.get(PacketIO.PROTO_BYTE, offset + 6);
        if (value < 1 || value > 4) throw ProtocolException.valueOutOfRange("ZSize", value, 1, 4);
        return value;
    }
    
    public static int getAttachedEntityNetworkId(MemorySegment mem) {
        return getAttachedEntityNetworkId(mem, 0);
    }
    
    public static int getAttachedEntityNetworkId(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 7);
    }
    
    public static Vector3fc getLocalPivotPoint(MemorySegment mem) {
        return getLocalPivotPoint(mem, 0);
    }
    
    public static Vector3fc getLocalPivotPoint(MemorySegment mem, int offset) {
        return PacketIO.requireFinite(PacketIO.readVector3f(mem, offset + 11), "LocalPivotPoint");
    }
    
    
    
    
    
    public static AddBoundedChunkGrid toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static AddBoundedChunkGrid toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one AddBoundedChunkGrid and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static AddBoundedChunkGrid toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        byte v1 = mem.get(PacketIO.PROTO_BYTE, offset + 4);
        if (v1 < 1 || v1 > 4) throw ProtocolException.valueOutOfRange("XSize", v1, 1, 4);
        
        byte v2 = mem.get(PacketIO.PROTO_BYTE, offset + 5);
        if (v2 < 1 || v2 > 4) throw ProtocolException.valueOutOfRange("YSize", v2, 1, 4);
        
        byte v3 = mem.get(PacketIO.PROTO_BYTE, offset + 6);
        if (v3 < 1 || v3 > 4) throw ProtocolException.valueOutOfRange("ZSize", v3, 1, 4);
        var result = new AddBoundedChunkGrid(
            mem.get(PacketIO.PROTO_INT, offset + 0),
            v1,
            v2,
            v3,
            mem.get(PacketIO.PROTO_INT, offset + 7),
            PacketIO.requireFinite(PacketIO.readVector3f(mem, offset + 11), "LocalPivotPoint")
        );
        if (cursor != null) cursor.position = offset + 23;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_INT, offset + 0, this.chunkGridNetworkId);
        if (this.xSize < 1 || this.xSize > 4) throw ProtocolException.valueOutOfRange("XSize", this.xSize, 1, 4); mem.set(PacketIO.PROTO_BYTE, offset + 4, this.xSize);
        if (this.ySize < 1 || this.ySize > 4) throw ProtocolException.valueOutOfRange("YSize", this.ySize, 1, 4); mem.set(PacketIO.PROTO_BYTE, offset + 5, this.ySize);
        if (this.zSize < 1 || this.zSize > 4) throw ProtocolException.valueOutOfRange("ZSize", this.zSize, 1, 4); mem.set(PacketIO.PROTO_BYTE, offset + 6, this.zSize);
        mem.set(PacketIO.PROTO_INT, offset + 7, this.attachedEntityNetworkId);
        PacketIO.requireFinite(this.localPivotPoint, "LocalPivotPoint"); PacketIO.writeVector3f(mem, offset + 11, this.localPivotPoint);
        
        
    
       return 23;
    }
    public int computeSize() {
        return 23;
    }

    public AddBoundedChunkGrid clone() {
        AddBoundedChunkGrid copy = new AddBoundedChunkGrid();
        copy.chunkGridNetworkId = this.chunkGridNetworkId;
        copy.xSize = this.xSize;
        copy.ySize = this.ySize;
        copy.zSize = this.zSize;
        copy.attachedEntityNetworkId = this.attachedEntityNetworkId;
        copy.localPivotPoint = this.localPivotPoint;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof AddBoundedChunkGrid other)) return false;
        return this.chunkGridNetworkId == other.chunkGridNetworkId && this.xSize == other.xSize && this.ySize == other.ySize && this.zSize == other.zSize && this.attachedEntityNetworkId == other.attachedEntityNetworkId && java.util.Objects.equals(this.localPivotPoint, other.localPivotPoint);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(chunkGridNetworkId, xSize, ySize, zSize, attachedEntityNetworkId, localPivotPoint);
    }

}