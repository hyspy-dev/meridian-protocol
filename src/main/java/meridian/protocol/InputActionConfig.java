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
import java.util.HashMap;

public class InputActionConfig {
    public static final int NULLABLE_BIT_FIELD_SIZE = 1;
    public static final int FIXED_BLOCK_SIZE = 7;
    public static final int VARIABLE_FIELD_COUNT = 5;
    public static final int VARIABLE_BLOCK_START = 27;
    public static final int MAX_SIZE = 20482100;

    @Nullable public String id;
    @Nullable public String settingNameLocKey;
    @Nullable public String settingDescriptionLocKey;
    @Nullable public String packName;
    @Nullable public InputKey scancode;
    @Nullable public InputKey keycode;
    @Nonnull public byte modifiers;
    @Nullable public InputGamepadButton gamepadButton;
    @Nullable public java.util.Map<InputActionTrigger, Integer> interactions;

    public InputActionConfig() {
    }

    public InputActionConfig(@Nullable String id, @Nullable String settingNameLocKey, @Nullable String settingDescriptionLocKey, @Nullable String packName, @Nullable InputKey scancode, @Nullable InputKey keycode, @Nonnull byte modifiers, @Nullable InputGamepadButton gamepadButton, @Nullable java.util.Map<InputActionTrigger, Integer> interactions) {
        this.id = id;
        this.settingNameLocKey = settingNameLocKey;
        this.settingDescriptionLocKey = settingDescriptionLocKey;
        this.packName = packName;
        this.scancode = scancode;
        this.keycode = keycode;
        this.modifiers = modifiers;
        this.gamepadButton = gamepadButton;
        this.interactions = interactions;
    }

    public InputActionConfig(@Nonnull InputActionConfig other) {
        this.id = other.id;
        this.settingNameLocKey = other.settingNameLocKey;
        this.settingDescriptionLocKey = other.settingDescriptionLocKey;
        this.packName = other.packName;
        this.scancode = other.scancode;
        this.keycode = other.keycode;
        this.modifiers = other.modifiers;
        this.gamepadButton = other.gamepadButton;
        this.interactions = other.interactions;
    }

    /**
     * Checks that the fixed block fits. The per-field getters read without their own bound
     * check, so call this once before reading fields out of an untrusted segment.
     */
    public static void requireBounds(MemorySegment mem, int offset) {
        if (offset < 0) throw ProtocolException.invalidOffset("InputActionConfig", offset, (int) mem.byteSize());
        long needed = (long) offset + 27;
        if (needed > mem.byteSize()) throw ProtocolException.bufferTooSmall("InputActionConfig", (int) java.lang.Math.min(needed, Integer.MAX_VALUE), (int) mem.byteSize());
    }
    
    @Nullable
    public static String getId(MemorySegment mem) {
        return getId(mem, 0);
    }
    
    @Nullable
    public static String getId(MemorySegment mem, int offset) {
        return hasId(mem, offset) ? PacketIO.readVarString("Id", mem, offset + getValidatedOffset(mem, offset, 7, 27, "Id"), 128): null;
    }
    
    @Nullable
    public static String getSettingNameLocKey(MemorySegment mem) {
        return getSettingNameLocKey(mem, 0);
    }
    
    @Nullable
    public static String getSettingNameLocKey(MemorySegment mem, int offset) {
        return hasSettingNameLocKey(mem, offset) ? PacketIO.readVarString("SettingNameLocKey", mem, offset + getValidatedOffset(mem, offset, 11, 27, "SettingNameLocKey"), 128): null;
    }
    
    @Nullable
    public static String getSettingDescriptionLocKey(MemorySegment mem) {
        return getSettingDescriptionLocKey(mem, 0);
    }
    
    @Nullable
    public static String getSettingDescriptionLocKey(MemorySegment mem, int offset) {
        return hasSettingDescriptionLocKey(mem, offset) ? PacketIO.readVarString("SettingDescriptionLocKey", mem, offset + getValidatedOffset(mem, offset, 15, 27, "SettingDescriptionLocKey"), 128): null;
    }
    
    @Nullable
    public static String getPackName(MemorySegment mem) {
        return getPackName(mem, 0);
    }
    
    @Nullable
    public static String getPackName(MemorySegment mem, int offset) {
        return hasPackName(mem, offset) ? PacketIO.readVarString("PackName", mem, offset + getValidatedOffset(mem, offset, 19, 27, "PackName"), 128): null;
    }
    
    @Nullable
    public static InputKey getScancode(MemorySegment mem) {
        return getScancode(mem, 0);
    }
    
    @Nullable
    public static InputKey getScancode(MemorySegment mem, int offset) {
        return hasScancode(mem, offset) ? InputKey.fromValue(mem.get(PacketIO.PROTO_SHORT, offset + 1)): null;
    }
    
    @Nullable
    public static InputKey getKeycode(MemorySegment mem) {
        return getKeycode(mem, 0);
    }
    
    @Nullable
    public static InputKey getKeycode(MemorySegment mem, int offset) {
        return hasKeycode(mem, offset) ? InputKey.fromValue(mem.get(PacketIO.PROTO_SHORT, offset + 3)): null;
    }
    
    public static byte getModifiers(MemorySegment mem) {
        return getModifiers(mem, 0);
    }
    
    public static byte getModifiers(MemorySegment mem, int offset) {
        return mem.get(PacketIO.PROTO_BYTE, offset + 5);
    }
    
    @Nullable
    public static InputGamepadButton getGamepadButton(MemorySegment mem) {
        return getGamepadButton(mem, 0);
    }
    
    @Nullable
    public static InputGamepadButton getGamepadButton(MemorySegment mem, int offset) {
        return hasGamepadButton(mem, offset) ? InputGamepadButton.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 6)): null;
    }
    
    @Nullable
    public static java.util.Map<InputActionTrigger, Integer> getInteractions(MemorySegment mem) {
        return getInteractions(mem, 0);
    }
    
    @Nullable
    public static java.util.Map<InputActionTrigger, Integer> getInteractions(MemorySegment mem, int offset) {
        if (!hasInteractions(mem, offset)) return null;
        var off = offset + getValidatedOffset(mem, offset, 23, 27, "Interactions");
        var packed = VarInt.getWithLength(mem, off);
        if (packed == -1L) throw ProtocolException.invalidVarInt("Interactions");
        var len = (int) packed;
        if (len > 4096000) throw ProtocolException.dictionaryTooLarge("Interactions", len, 4096000);
        
        off += (int) (packed >>> 32);
        if (off + (long) len * 5 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Interactions", (int) java.lang.Math.min(off + (long) len * 5, Integer.MAX_VALUE), (int) mem.byteSize());
        java.util.Map<InputActionTrigger, Integer> data = new HashMap<>(len);
        for (var i = 0; i < len; i++) {
            var key = InputActionTrigger.fromValue(mem.get(PacketIO.PROTO_BYTE, off));
                off += 1;
            var value = mem.get(PacketIO.PROTO_INT, off);
                off += 4;
            if (data.put(key, value) != null) {
                throw ProtocolException.duplicateKey("Interactions", key);
            }
        }
        return data;
    }
    
    public static boolean hasScancode(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x01) != 0;
    }
    
    public static boolean hasKeycode(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x02) != 0;
    }
    
    public static boolean hasGamepadButton(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x04) != 0;
    }
    
    public static boolean hasId(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x08) != 0;
    }
    
    public static boolean hasSettingNameLocKey(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x10) != 0;
    }
    
    public static boolean hasSettingDescriptionLocKey(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x20) != 0;
    }
    
    public static boolean hasPackName(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x40) != 0;
    }
    
    public static boolean hasInteractions(MemorySegment mem, int offset) {
        var b = mem.get(PacketIO.PROTO_BYTE, offset + 0);
        return (b & 0x80) != 0;
    }
    
    private static int getValidatedOffset(MemorySegment buffer, int base, int slotPosition, int varBlockStart, String fieldName) {
        int offset = buffer.get(PacketIO.PROTO_INT, base + slotPosition);
        if (offset < 0 || offset > buffer.byteSize() - base - varBlockStart)
            throw ProtocolException.invalidOffset(fieldName, offset, (int) buffer.byteSize());
        return varBlockStart + offset;
    }
    
    /**
     * Rejects an offset slot that does not name the position the field-order walk reached. A
     * present field must sit where the previous field ended, and an absent field carries -1, so
     * the slot a random-access getter resolves and the walk describe the same bytes.
     */
    private static void requireSlot(MemorySegment mem, int slotPosition, int expected, String fieldName) {
        int slot = mem.get(PacketIO.PROTO_INT, slotPosition);
        if (slot != expected) throw ProtocolException.nonCanonicalLayout(fieldName, slot, expected);
    }
    
    public static InputActionConfig toObject(MemorySegment mem) {
        return toObject(mem, 0, null);
    }
    
    public static InputActionConfig toObject(MemorySegment mem, int offset) {
        return toObject(mem, offset, null);
    }
    
    /**
     * Decodes one InputActionConfig and reports the end of its encoding through the cursor.
     * The variable block is decoded in field order against a running position, and each
     * offset slot must name that position, so the fields decoded are the bytes walked.
     */
    public static InputActionConfig toObject(MemorySegment mem, int offset, @Nullable ReadCursor cursor) {
        // Checking the whole fixed block up front lets the JIT elide the per-field bound checks.
        requireBounds(mem, offset);
        var varBase = offset + 27;
        var varPos = 0;
        String v0 = null;
        if (hasId(mem, offset)) {
            requireSlot(mem, offset + 7, varPos, "Id");
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v0 = PacketIO.readVarString("Id", mem, off, 0, 128, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        } else {
            requireSlot(mem, offset + 7, -1, "Id");
        }
        
        String v1 = null;
        if (hasSettingNameLocKey(mem, offset)) {
            requireSlot(mem, offset + 11, varPos, "SettingNameLocKey");
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v1 = PacketIO.readVarString("SettingNameLocKey", mem, off, 0, 128, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        } else {
            requireSlot(mem, offset + 11, -1, "SettingNameLocKey");
        }
        
        String v2 = null;
        if (hasSettingDescriptionLocKey(mem, offset)) {
            requireSlot(mem, offset + 15, varPos, "SettingDescriptionLocKey");
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v2 = PacketIO.readVarString("SettingDescriptionLocKey", mem, off, 0, 128, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        } else {
            requireSlot(mem, offset + 15, -1, "SettingDescriptionLocKey");
        }
        
        String v3 = null;
        if (hasPackName(mem, offset)) {
            requireSlot(mem, offset + 19, varPos, "PackName");
            var off = varBase + varPos;
            var sp = VarInt.getWithLength(mem, off);
            v3 = PacketIO.readVarString("PackName", mem, off, 0, 128, sp);
            varPos += (int) sp + (int) (sp >>> 32);
        } else {
            requireSlot(mem, offset + 19, -1, "PackName");
        }
        
        java.util.Map<InputActionTrigger, Integer> v8 = null;
        if (hasInteractions(mem, offset)) {
            requireSlot(mem, offset + 23, varPos, "Interactions");
            var off = varBase + varPos;
            var packed = VarInt.getWithLength(mem, off);
            if (packed == -1L) throw ProtocolException.invalidVarInt("Interactions");
            var len = (int) packed;
            if (len > 4096000) throw ProtocolException.dictionaryTooLarge("Interactions", len, 4096000);
            
            off += (int) (packed >>> 32);
            if (off + (long) len * 5 > mem.byteSize()) throw ProtocolException.bufferTooSmall("Interactions", (int) java.lang.Math.min(off + (long) len * 5, Integer.MAX_VALUE), (int) mem.byteSize());
            v8 = new HashMap<>(len);
            for (var i = 0; i < len; i++) {
                var key = InputActionTrigger.fromValue(mem.get(PacketIO.PROTO_BYTE, off));
                    off += 1;
                var value = mem.get(PacketIO.PROTO_INT, off);
                    off += 4;
                if (v8.put(key, value) != null) {
                    throw ProtocolException.duplicateKey("Interactions", key);
                }
            }
            varPos = off - varBase;
        } else {
            requireSlot(mem, offset + 23, -1, "Interactions");
        }
        var result = new InputActionConfig(
            v0,
            v1,
            v2,
            v3,
            hasScancode(mem, offset) ? InputKey.fromValue(mem.get(PacketIO.PROTO_SHORT, offset + 1)) : null,
            hasKeycode(mem, offset) ? InputKey.fromValue(mem.get(PacketIO.PROTO_SHORT, offset + 3)) : null,
            mem.get(PacketIO.PROTO_BYTE, offset + 5),
            hasGamepadButton(mem, offset) ? InputGamepadButton.fromValue(mem.get(PacketIO.PROTO_BYTE, offset + 6)) : null,
            v8
        );
        if (cursor != null) cursor.position = varBase + varPos;
        return result;
    }
    public int serialize(@Nonnull MemorySegment mem, int offset) {
        byte nullBits;
        nullBits = 0;
        if (this.scancode != null) nullBits |= 0x01;
        if (this.keycode != null) nullBits |= 0x02;
        if (this.gamepadButton != null) nullBits |= 0x04;
        if (this.id != null) nullBits |= 0x08;
        if (this.settingNameLocKey != null) nullBits |= 0x10;
        if (this.settingDescriptionLocKey != null) nullBits |= 0x20;
        if (this.packName != null) nullBits |= 0x40;
        if (this.interactions != null) nullBits |= 0x80;
        mem.set(PacketIO.PROTO_BYTE, offset + 0, nullBits);
        
        if (this.scancode != null) {
            mem.set(PacketIO.PROTO_SHORT, offset + 1, (short) this.scancode.getValue());
        } else {
            mem.asSlice(offset + 1, 2).fill((byte) 0); 
        }
        if (this.keycode != null) {
            mem.set(PacketIO.PROTO_SHORT, offset + 3, (short) this.keycode.getValue());
        } else {
            mem.asSlice(offset + 3, 2).fill((byte) 0); 
        }
        mem.set(PacketIO.PROTO_BYTE, offset + 5, this.modifiers);
        if (this.gamepadButton != null) {
            mem.set(PacketIO.PROTO_BYTE, offset + 6, (byte) this.gamepadButton.getValue());
        } else {
            mem.asSlice(offset + 6, 1).fill((byte) 0); 
        }
        var varOffset = offset + 27;
        if (this.id != null) {
            mem.set(PacketIO.PROTO_INT, offset + 7, varOffset - offset - 27);
            varOffset += PacketIO.writeVarString(mem, varOffset, this.id, 128);
        } else {
            mem.set(PacketIO.PROTO_INT, offset + 7, -1);
        }
        if (this.settingNameLocKey != null) {
            mem.set(PacketIO.PROTO_INT, offset + 11, varOffset - offset - 27);
            varOffset += PacketIO.writeVarString(mem, varOffset, this.settingNameLocKey, 128);
        } else {
            mem.set(PacketIO.PROTO_INT, offset + 11, -1);
        }
        if (this.settingDescriptionLocKey != null) {
            mem.set(PacketIO.PROTO_INT, offset + 15, varOffset - offset - 27);
            varOffset += PacketIO.writeVarString(mem, varOffset, this.settingDescriptionLocKey, 128);
        } else {
            mem.set(PacketIO.PROTO_INT, offset + 15, -1);
        }
        if (this.packName != null) {
            mem.set(PacketIO.PROTO_INT, offset + 19, varOffset - offset - 27);
            varOffset += PacketIO.writeVarString(mem, varOffset, this.packName, 128);
        } else {
            mem.set(PacketIO.PROTO_INT, offset + 19, -1);
        }
        if (this.interactions != null) {
            mem.set(PacketIO.PROTO_INT, offset + 23, varOffset - offset - 27);
            if (this.interactions.size() > 4096000) throw ProtocolException.dictionaryTooLarge("Interactions", interactions.size(), 4096000);
            varOffset += VarInt.set(mem, varOffset, this.interactions.size());
            for (var e : this.interactions.entrySet()) {
                mem.set(PacketIO.PROTO_BYTE, varOffset, (byte) e.getKey().getValue());
                varOffset += 1;
                mem.set(PacketIO.PROTO_INT, varOffset, e.getValue());
                varOffset += 4;
            }
        } else {
            mem.set(PacketIO.PROTO_INT, offset + 23, -1);
        }
    
       return varOffset - offset;
    }
    public int computeSize() {
        int size = 27;
        if (id != null) size += PacketIO.stringSize(id);
    if (settingNameLocKey != null) size += PacketIO.stringSize(settingNameLocKey);
    if (settingDescriptionLocKey != null) size += PacketIO.stringSize(settingDescriptionLocKey);
    if (packName != null) size += PacketIO.stringSize(packName);
    if (interactions != null) size += VarInt.size(interactions.size()) + interactions.size() * (1 + 4);

        return size;
    }

    public InputActionConfig clone() {
        InputActionConfig copy = new InputActionConfig();
        copy.id = this.id;
        copy.settingNameLocKey = this.settingNameLocKey;
        copy.settingDescriptionLocKey = this.settingDescriptionLocKey;
        copy.packName = this.packName;
        copy.scancode = this.scancode;
        copy.keycode = this.keycode;
        copy.modifiers = this.modifiers;
        copy.gamepadButton = this.gamepadButton;
        copy.interactions = this.interactions != null ? new java.util.HashMap<>(this.interactions) : null;
        return copy;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof InputActionConfig other)) return false;
        return java.util.Objects.equals(this.id, other.id) && java.util.Objects.equals(this.settingNameLocKey, other.settingNameLocKey) && java.util.Objects.equals(this.settingDescriptionLocKey, other.settingDescriptionLocKey) && java.util.Objects.equals(this.packName, other.packName) && java.util.Objects.equals(this.scancode, other.scancode) && java.util.Objects.equals(this.keycode, other.keycode) && java.util.Objects.equals(this.modifiers, other.modifiers) && java.util.Objects.equals(this.gamepadButton, other.gamepadButton) && java.util.Objects.equals(this.interactions, other.interactions);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, settingNameLocKey, settingDescriptionLocKey, packName, scancode, keycode, modifiers, gamepadButton, interactions);
    }

}