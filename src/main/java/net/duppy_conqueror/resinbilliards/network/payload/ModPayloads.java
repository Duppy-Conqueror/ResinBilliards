package net.duppy_conqueror.resinbilliards.network.payload;

import net.duppy_conqueror.resinbilliards.item.RackItem;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public class ModPayloads {
    public static void init() {

    }

    static {
        registerServerbound(ModPayloadTypes.SERVERBOUND_SELECT_RACK_ENTRY, ServerboundSelectRackEntryPayload.STREAM_CODEC);

        ServerPlayNetworking.registerGlobalReceiver(ModPayloadTypes.SERVERBOUND_SELECT_RACK_ENTRY, (payload, context) -> {
            final int slotIndex = payload.slotIndex();
            final int selectedEntryIndex = payload.selectedEntryIndex();
            final AbstractContainerMenu containerMenu = context.player().containerMenu;
            if (slotIndex >= 0 && slotIndex < containerMenu.slots.size()) {
                ItemStack rackItemStack = containerMenu.slots.get(slotIndex).getItem();
                RackItem.toggleSelectedIndex(rackItemStack, selectedEntryIndex);
            }
        });
    }

    private static <T extends CustomPacketPayload> void registerClientbound(CustomPacketPayload.Type<T> payloadType, StreamCodec<FriendlyByteBuf, T> streamCodec) {
        PayloadTypeRegistry.clientboundPlay().register(payloadType, streamCodec);
    }

    private static <T extends CustomPacketPayload> void registerServerbound(CustomPacketPayload.Type<T> payloadType, StreamCodec<FriendlyByteBuf, T> streamCodec) {
        PayloadTypeRegistry.serverboundPlay().register(payloadType, streamCodec);
    }
}
