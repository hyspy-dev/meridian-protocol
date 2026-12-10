// Auto-generated - do not edit
package meridian.protocol.packets.player;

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
import meridian.protocol.InputActionTrigger;

public class ClientInputAction implements Packet, ToServerPacket {
    public static final int PACKET_ID = 126;
    public static final boolean IS_COMPRESSED = false;
    public static final int NULLABLE_BIT_FIELD_SIZE = 0;
    public static final int FIXED_BLOCK_SIZE = 1;
    public static final int VARIABLE_FIELD_COUNT = 1;
    public static final int VARIABLE_BLOCK_START = 1;
    public static final int MAX_SIZE = 518;

    @Override
    public int getId() {
        return PACKET_ID;
    }

    @Override
    public NetworkChannel getChannel() {
        return NetworkChannel.Default;
    }

    @Nonnull public String actionId = "";
    @Nonnull public InputActionTrigger trigger = InputActionTrigger.Started;

    public ClientInputAction() {
    }

    public ClientInputAction(@Nonnull String actionId, @Nonnull InputActionTrigger trigger) {
        this.actionId = actionId;
        this.trigger = trigger;
    }

    public ClientInputAction(@Nonnull ClientInputAction other) {
        this.actionId = other.actionId;
        this.trigger = other.trigger;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("ClientInputAction", offset, (int) mem.byteSize());
        long needed = (long) offset + 1;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("ClientInputAction", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static String getActionId(MemorySegment mem) {
        return getActionId(mem, 0);
    }
    
    public static String getActionId(MemorySegment mem, int offset) {
        return PacketIO.readVarString("ActionId", mem, offset + 1, 128);
    }
    
    public static InputActionTrigger getTrigger(MemorySegment mem) {
        return getTrigger(mem, 0);
    }
    
    public static InputActionTrigger getTrigger(MemorySegment mem, int offset) {
        return InputActionTrigger.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 0));
    }
    
    
    
    
    
    public static ClientInputAction toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static ClientInputAction toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one ClientInputAction and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static ClientInputAction toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 1;
        var varPos = 0;
        String v0;
        {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v0 = PacketIO.readVarString("ActionId", mem, off, 0, 128, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        var result = new ClientInputAction(
            v0,
            InputActionTrigger.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 0))
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    @Override
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        
        mem.set(PacketIO.PROTO_BYTE, offset + 0, (byte) this.trigger.getValue());
        var varOffset = offset + 1;
        varOffset += PacketIO.writeVarString(mem, varOffset, this.actionId, 128);
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 1;
        size += PacketIO.stringSize(actionId);

        return size;
    }

    public ClientInputAction clone() {
        ClientInputAction copy = new ClientInputAction();
        copy.actionId = this.actionId;
        copy.trigger = this.trigger;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ClientInputAction other)) return false;
        return java.util.Objects.equals(this.actionId, other.actionId) && java.util.Objects.equals(this.trigger, other.trigger);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(actionId, trigger);
    }

}