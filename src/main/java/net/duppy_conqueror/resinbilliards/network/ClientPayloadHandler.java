package net.duppy_conqueror.resinbilliards.network;

import net.duppy_conqueror.resinbilliards.item.RackItem;
import net.duppy_conqueror.resinbilliards.network.payload.ServerboundSelectRackEntryPayload;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class ClientPayloadHandler {
    public static void handleServerboundSelectRackEntryPayload(ServerboundSelectRackEntryPayload payload, IPayloadContext context) {
        final int slotIndex = payload.slotIndex();
        final int selectedEntryIndex = payload.selectedEntryIndex();
        final AbstractContainerMenu containerMenu = context.player().containerMenu;
        if (slotIndex >= 0 && slotIndex < containerMenu.slots.size()) {
            ItemStack rackItemStack = containerMenu.slots.get(slotIndex).getItem();
            RackItem.toggleSelectedIndex(rackItemStack, selectedEntryIndex);
        }
    }
}
