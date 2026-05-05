package net.duppy_conqueror.resinbilliards.dispenser;

import net.duppy_conqueror.resinbilliards.item.ModItems;
import net.minecraft.world.level.block.DispenserBlock;

public class ModDispenserBehavior {
    static {
        DispenserBlock.registerBehavior(ModItems.SMALL_TRIANGULAR_RACK, RackDispenserBehavior.INSTANCE);
        DispenserBlock.registerBehavior(ModItems.MEDIUM_TRIANGULAR_RACK, RackDispenserBehavior.INSTANCE);
        DispenserBlock.registerBehavior(ModItems.LARGE_TRIANGULAR_RACK, RackDispenserBehavior.INSTANCE);
        DispenserBlock.registerBehavior(ModItems.DIAMOND_SHAPED_RACK, RackDispenserBehavior.INSTANCE);
    }

    public static void init() {

    }
}
