package net.duppy_conqueror.resinbilliards.network.payload;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record ServerboundSelectRackEntryPayload(int slotIndex, int selectedEntryIndex) implements CustomPacketPayload {
    public static final StreamCodec<FriendlyByteBuf, ServerboundSelectRackEntryPayload> STREAM_CODEC = StreamCodec.ofMember(ServerboundSelectRackEntryPayload::encode, ServerboundSelectRackEntryPayload::new);

    private ServerboundSelectRackEntryPayload(final FriendlyByteBuf input) {
        this(input.readVarInt(), input.readVarInt());
        if (this.selectedEntryIndex < 0 && this.selectedEntryIndex != -1) {
            throw new IllegalArgumentException("Invalid selectedEntryIndex: " + this.selectedEntryIndex);
        }
    }

    private void encode(final FriendlyByteBuf output) {
        output.writeVarInt(this.slotIndex);
        output.writeVarInt(this.selectedEntryIndex);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ModPayloadTypes.SERVERBOUND_SELECT_RACK_ENTRY;
    }
}
