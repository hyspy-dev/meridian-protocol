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


public class UpdateBlockDamages implements Packet, ToClientPacket {
    public static final int PACKET_ID = 117;
    public static final boolean IS_COMPRESSED = false;
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 16;
    public static final int VARIABLE_FIELD_COUNT = 1;
    public static final int VARIABLE_BLOCK_START = 16;
    public static final int MAX_SIZE = 327701;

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
    @Nonnull public BlockDamageCmd[] cmds = new BlockDamageCmd[0];

    public UpdateBlockDamages() {
    }

    public UpdateBlockDamages(int chunkGridNetworkId, int x, int y, int z, @Nonnull BlockDamageCmd[] cmds) {
        this.chunkGridNetworkId = chunkGridNetworkId;
        this.x = x;
        this.y = y;
        this.z = z;
        this.cmds = cmds;
    }

    public UpdateBlockDamages(@Nonnull UpdateBlockDamages other) {
        this.chunkGridNetworkId = other.chunkGridNetworkId;
        this.x = other.x;
        this.y = other.y;
        this.z = other.z;
        this.cmds = other.cmds;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("UpdateBlockDamages", offset, (int) mem.byteSize());
        long needed = (long) offset + 16;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("UpdateBlockDamages", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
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
    
    public static BlockDamageCmd[] getCmds(MemorySegment mem) {
        return getCmds(mem, 0);
    }
    
    public static BlockDamageCmd[] getCmds(MemorySegment mem, int offset) {
        var off = offset + 16;
        var packed = VarInt.getWithLength(mem, off);
        if (packed == -1L) throw ProtocolException.invalidVarInt("Cmds");
        var len = (int) packed;
        if (len > 32768) throw ProtocolException.arrayTooLong("Cmds", len, 32768);
        var lenOffset = (int) (packed >>> 32);
        if (off + lenOffset + (long) len * 10 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Cmds", (int) java.lang.Math.min(off + lenOffset + (long) len * 10, Integer.MAX_VALUE), (int) mem.byteSize());
        off += lenOffset;
        var data = new BlockDamageCmd[len];
        for (var i = 0; i < len; i++) {
            data[i] = BlockDamageCmd.toObject(mem, off + i * 10);
        }
        return data;
    }
    
    
    
    
    
    public static UpdateBlockDamages toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static UpdateBlockDamages toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one UpdateBlockDamages and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static UpdateBlockDamages toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 16;
        var varPos = 0;
        BlockDamageCmd[] v4;
        {
            var off = varBase + varPos;
            var packed = VarInt.getWithLength(mem, off);
            if (packed == -1L) throw ProtocolException.invalidVarInt("Cmds");
            var len = (int) packed;
            if (len > 32768) throw ProtocolException.arrayTooLong("Cmds", len, 32768);
            var lenOffset = (int) (packed >>> 32);
            if (off + lenOffset + (long) len * 10 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Cmds", (int) java.lang.Math.min(off + lenOffset + (long) len * 10, Integer.MAX_VALUE), (int) mem.byteSize());
            off += lenOffset;
            v4 = new BlockDamageCmd[len];
            for (var i = 0; i < len; i++) {
                v4[i] = BlockDamageCmd.toObject(mem, off + i * 10);
            }
            varPos = off + len * 10 - varBase;
        }
        var result = new UpdateBlockDamages(
            mem.get(PacketIO.PROTO_INT, offset + 0),
            mem.get(PacketIO.PROTO_INT, offset + 4),
            mem.get(PacketIO.PROTO_INT, offset + 8),
            mem.get(PacketIO.PROTO_INT, offset + 12),
            v4
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_INT, offset + 0, this.chunkGridNetworkId);
        mem.set(PacketIO.PROTO_INT, offset + 4, this.x);
        mem.set(PacketIO.PROTO_INT, offset + 8, this.y);
        mem.set(PacketIO.PROTO_INT, offset + 12, this.z);
        var varOffset = offset + 16;
        if (cmds.length > 32768) throw ProtocolException.arrayTooLong("Cmds", cmds.length, 32768);
        varOffset += VarInt.set(mem, varOffset, this.cmds.length);
        
        var cmdsValueOffset = 0;
        for (var i = 0; i < this.cmds.length; i++) {
            cmdsValueOffset += this.cmds[i].serialize(mem, varOffset + cmdsValueOffset);
        }
        varOffset += cmdsValueOffset;
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 16;
        size += VarInt.size(cmds.length) + cmds.length * 10;

        return size;
    }

    public UpdateBlockDamages clone() {
        UpdateBlockDamages copy = new UpdateBlockDamages();
        copy.chunkGridNetworkId = this.chunkGridNetworkId;
        copy.x = this.x;
        copy.y = this.y;
        copy.z = this.z;
        copy.cmds = java.util.Arrays.stream(this.cmds).map(e -> e.clone()).toArray(BlockDamageCmd[]::new);
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof UpdateBlockDamages other)) return false;
        return this.chunkGridNetworkId == other.chunkGridNetworkId && this.x == other.x && this.y == other.y && this.z == other.z && java.util.Arrays.equals(this.cmds, other.cmds);
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + Integer.hashCode(chunkGridNetworkId);
        result = 31 * result + Integer.hashCode(x);
        result = 31 * result + Integer.hashCode(y);
        result = 31 * result + Integer.hashCode(z);
        result = 31 * result + java.util.Arrays.hashCode(cmds);
        return result;
    }

}