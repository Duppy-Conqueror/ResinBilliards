package net.duppy_conqueror.resinbilliards.mixin;

import net.duppy_conqueror.resinbilliards.client.gui.screens.inventory.tooltip.ClientRackTooltip;
import net.duppy_conqueror.resinbilliards.inventory.tooltip.RackToolTip;
import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientTooltipComponent.class)
public interface ClientTooltipComponentMixin {
    @Inject(
        method = "create(Lnet/minecraft/world/inventory/tooltip/TooltipComponent;)Lnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipComponent;",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void onCreate_handleRackToolTip(final TooltipComponent component, CallbackInfoReturnable<ClientTooltipComponent> cir) {
        if (component instanceof RackToolTip(RackContents rackContents)) {
            cir.setReturnValue(new ClientRackTooltip(rackContents));
        }
    }
}
