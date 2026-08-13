package net.duppy_conqueror.resinbilliards.client.gui;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.duppy_conqueror.resinbilliards.item.RackItem;
import net.duppy_conqueror.resinbilliards.network.payload.ServerboundSelectRackEntryPayload;
import net.duppy_conqueror.resinbilliards.tags.ModItemTags;

import net.minecraft.client.Minecraft;
import net.minecraft.client.ScrollWheelHandler;
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import org.joml.Vector2i;

public class RackMouseActions implements ItemSlotMouseAction {
    private final Minecraft minecraft;
    private final ScrollWheelHandler scrollWheelHandler;

    public RackMouseActions(final Minecraft minecraft) {
        this.minecraft = minecraft;
        this.scrollWheelHandler = new ScrollWheelHandler();
    }

    @Override
    public boolean matches(final Slot slot) {
        return slot.getItem().is(ModItemTags.RACKS);
    }

    @Override
    public boolean onMouseScrolled(final double scrollX, final double scrollY, final int slotIndex, final ItemStack itemStack) {
        int amountOfShownEntries = RackItem.getNumberOfEntriesToShow(itemStack);
        if (amountOfShownEntries == 0) {
            return false;
        } else {
            Vector2i wheelXY = this.scrollWheelHandler.onMouseScroll(scrollX, scrollY);
            int wheel = wheelXY.y == 0 ? -wheelXY.x : wheelXY.y;
            if (wheel != 0) {
                int selectedEntryIndex = RackItem.getSelectedEntryIndex(itemStack);
                int updatedSelectedEntryIndex = ScrollWheelHandler.getNextScrollWheelSelection(wheel, selectedEntryIndex, amountOfShownEntries);
                if (selectedEntryIndex != updatedSelectedEntryIndex) {
                    this.toggleSelectedRackEntry(itemStack, slotIndex, updatedSelectedEntryIndex);
                }
            }
            return true;
        }
    }

    @Override
    public void onStopHovering(final Slot hoveredSlot) {
        this.unselectedRackItem(hoveredSlot.getItem(), hoveredSlot.index);
    }

    @Override
    public void onSlotClicked(final Slot slot, final ContainerInput containerInput) {
        if (containerInput == ContainerInput.QUICK_MOVE || containerInput == ContainerInput.SWAP) {
            this.unselectedRackItem(slot.getItem(), slot.index);
        }
    }

    public void unselectedRackItem(final ItemStack rackItem, final int slotIndex) {
        this.toggleSelectedRackEntry(rackItem, slotIndex, -1);
    }

    private void toggleSelectedRackEntry(final ItemStack rackItem, final int slotIndex, final int selectedEntryIndex) {
        if (this.minecraft.getConnection() != null && selectedEntryIndex < RackItem.getNumberOfEntriesToShow(rackItem)) {
            // Client-side toggle
            RackItem.toggleSelectedIndex(rackItem, selectedEntryIndex);

            // Send server-bound payload on the toggle
//            ClientPlayNetworking.send(new ServerboundSelectRackEntryPayload(slotIndex, selectedEntryIndex));
            ClientPacketDistributor.sendToServer(new ServerboundSelectRackEntryPayload(slotIndex, selectedEntryIndex));
        }
    }
}
