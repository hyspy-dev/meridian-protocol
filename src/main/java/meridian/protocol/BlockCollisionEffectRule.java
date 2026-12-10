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


public class BlockCollisionEffectRule {
    public static final int NULLABLE_BIT_FIELD_SIZE = 1;
    public static final int FIXED_BLOCK_SIZE = 8;
    public static final int VARIABLE_FIELD_COUNT = 1;
    public static final int VARIABLE_BLOCK_START = 8;
    public static final int MAX_SIZE = 16384013;

    @Nonnull public BlockCollisionContact contact = BlockCollisionContact.Fluid;
    @Nullable public BlockParticleEvent particleEvent;
    @Nullable public String particleSystemId;
    @Nullable public BlockSoundEvent soundEvent;
    public int soundEventIndex;

    public BlockCollisionEffectRule() {
    }

    public BlockCollisionEffectRule(@Nonnull BlockCollisionContact contact, @Nullable BlockParticleEvent particleEvent, @Nullable String particleSystemId, @Nullable BlockSoundEvent soundEvent, int soundEventIndex) {
        this.contact = contact;
        this.particleEvent = particleEvent;
        this.particleSystemId = particleSystemId;
        this.soundEvent = soundEvent;
        this.soundEventIndex = soundEventIndex;
    }

    public BlockCollisionEffectRule(@Nonnull BlockCollisionEffectRule other) {
        this.contact = other.contact;
        this.particleEvent = other.particleEvent;
        this.particleSystemId = other.particleSystemId;
        this.soundEvent = other.soundEvent;
        this.soundEventIndex = other.soundEventIndex;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("BlockCollisionEffectRule", offset, (int) mem.byteSize());
        long needed = (long) offset + 8;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("BlockCollisionEffectRule", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    public static BlockCollisionContact getContact(MemorySegment mem) {
        return getContact(mem, 0);
    }
    
    public static BlockCollisionContact getContact(MemorySegment mem, int offset) {
        return BlockCollisionContact.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 1));
    }
    
    @Nullable
    public static BlockParticleEvent getParticleEvent(MemorySegment mem) {
        return getParticleEvent(mem, 0);
    }
    
    @Nullable
    public static BlockParticleEvent getParticleEvent(MemorySegment mem, int offset) {
        return hasParticleEvent(mem, offset) ? BlockParticleEvent.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 2)): null;
    }
    
    @Nullable
    public static String getParticleSystemId(MemorySegment mem) {
        return getParticleSystemId(mem, 0);
    }
    
    @Nullable
    public static String getParticleSystemId(MemorySegment mem, int offset) {
        return hasParticleSystemId(mem, offset) ? PacketIO.readVarString("ParticleSystemId", mem, offset + 8, 4096000): null;
    }
    
    @Nullable
    public static BlockSoundEvent getSoundEvent(MemorySegment mem) {
        return getSoundEvent(mem, 0);
    }
    
    @Nullable
    public static BlockSoundEvent getSoundEvent(MemorySegment mem, int offset) {
        return hasSoundEvent(mem, offset) ? BlockSoundEvent.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 3)): null;
    }
    
    public static int getSoundEventIndex(MemorySegment mem) {
        return getSoundEventIndex(mem, 0);
    }
    
    public static int getSoundEventIndex(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_INT, offset + 4);
    }
    
    public static boolean hasParticleEvent(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x01) != 0;
    }
    
    public static boolean hasSoundEvent(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x02) != 0;
    }
    
    public static boolean hasParticleSystemId(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x04) != 0;
    }
    
    
    
    public static BlockCollisionEffectRule toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static BlockCollisionEffectRule toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one BlockCollisionEffectRule and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static BlockCollisionEffectRule toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 8;
        var varPos = 0;
        String v2 = null;
        if (hasParticleSystemId(mem, offset)) {
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v2 = PacketIO.readVarString("ParticleSystemId", mem, off, 0, 4096000, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        }
        var result = new BlockCollisionEffectRule(
            BlockCollisionContact.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 1)),
            hasParticleEvent(mem, offset) ? BlockParticleEvent.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 2)) : null,
            v2,
            hasSoundEvent(mem, offset) ? BlockSoundEvent.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 3)) : null,
            mem.get(PacketIO.PROTO_INT, offset + 4)
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        byte nullBits;
        nullBits = 0;
        if (this.particleEvent != null) nullBits |= 0x01;
        if (this.soundEvent != null) nullBits |= 0x02;
        if (this.particleSystemId != null) nullBits |= 0x04;
        mem.set(PacketIO.PROTO_BYTE, offset + 0, nullBits);
        
        mem.set(PacketIO.PROTO_BYTE, offset + 1, (byte) this.contact.getValue());
        if (this.particleEvent != null) {
            mem.set(PacketIO.PROTO_BYTE, offset + 2, (byte) this.particleEvent.getValue());
        } else {
            mem.asSlice(offset + 2, 1).fill((byte) 0); 
        }
        if (this.soundEvent != null) {
            mem.set(PacketIO.PROTO_BYTE, offset + 3, (byte) this.soundEvent.getValue());
        } else {
            mem.asSlice(offset + 3, 1).fill((byte) 0); 
        }
        mem.set(PacketIO.PROTO_INT, offset + 4, this.soundEventIndex);
        var varOffset = offset + 8;
        if (this.particleSystemId != null) {
            
            varOffset += PacketIO.writeVarString(mem, varOffset, this.particleSystemId, 4096000);
        }
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 8;
        if (particleSystemId != null) size += PacketIO.stringSize(particleSystemId);

        return size;
    }

    public BlockCollisionEffectRule clone() {
        BlockCollisionEffectRule copy = new BlockCollisionEffectRule();
        copy.contact = this.contact;
        copy.particleEvent = this.particleEvent;
        copy.particleSystemId = this.particleSystemId;
        copy.soundEvent = this.soundEvent;
        copy.soundEventIndex = this.soundEventIndex;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BlockCollisionEffectRule other)) return false;
        return java.util.Objects.equals(this.contact, other.contact) && java.util.Objects.equals(this.particleEvent, other.particleEvent) && java.util.Objects.equals(this.particleSystemId, other.particleSystemId) && java.util.Objects.equals(this.soundEvent, other.soundEvent) && this.soundEventIndex == other.soundEventIndex;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(contact, particleEvent, particleSystemId, soundEvent, soundEventIndex);
    }

}