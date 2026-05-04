package net.duppy_conqueror.resinbilliards.inventory.tooltip;

import net.duppy_conqueror.resinbilliards.item.component.RackContents;
import net.minecraft.world.inventory.tooltip.TooltipComponent;

public record RackToolTip(RackContents rackContents) implements TooltipComponent {
}
