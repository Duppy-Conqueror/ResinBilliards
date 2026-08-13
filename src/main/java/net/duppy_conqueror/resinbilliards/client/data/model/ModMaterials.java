package net.duppy_conqueror.resinbilliards.client.data.model;

import net.duppy_conqueror.resinbilliards.ResinBilliards;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;

public class ModMaterials {
    public static final Material LABEL_1, LABEL_2, LABEL_3, LABEL_4, LABEL_5, LABEL_6, LABEL_7, LABEL_8;
    public static final Material LABEL_9, LABEL_10, LABEL_11, LABEL_12, LABEL_13, LABEL_14, LABEL_15;

    public static final Material LABEL_CROSS, LABEL_TARGET;
    public static final Material LABEL_HAPPY_GHAST, LABEL_GHAST;
    public static final Material LABEL_SKULL, LABEL_CREAKING;
    public static final Material LABEL_WITHER;
    public static final Material LABEL_CREEPER, LABEL_SLIME;
    public static final Material LABEL_GUARDIAN, LABEL_WARDEN;
    public static final Material LABEL_ALLAY, LABEL_AXOLOTL;
    public static final Material LABEL_ENDERMAN, LABEL_ENDERDRAGON;
    public static final Material LABEL_SHEEP, LABEL_PIG;
    public static final Material LABEL_BEE, LABEL_SNOUT;

    static {
        LABEL_1 = createMaterial("block/label_1");
        LABEL_2 = createMaterial("block/label_2");
        LABEL_3 = createMaterial("block/label_3");
        LABEL_4 = createMaterial("block/label_4");
        LABEL_5 = createMaterial("block/label_5");
        LABEL_6 = createMaterial("block/label_6");
        LABEL_7 = createMaterial("block/label_7");
        LABEL_8 = createMaterial("block/label_8");
        LABEL_9 = createMaterial("block/label_9");
        LABEL_10 = createMaterial("block/label_10");
        LABEL_11 = createMaterial("block/label_11");
        LABEL_12 = createMaterial("block/label_12");
        LABEL_13 = createMaterial("block/label_13");
        LABEL_14 = createMaterial("block/label_14");
        LABEL_15 = createMaterial("block/label_15");

        LABEL_CROSS = createMaterial("block/label_cross");
        LABEL_TARGET = createMaterial("block/label_target");
        LABEL_HAPPY_GHAST = createMaterial("block/label_happy_ghast");
        LABEL_GHAST = createMaterial("block/label_ghast");
        LABEL_SKULL = createMaterial("block/label_skull");
        LABEL_CREAKING = createMaterial("block/label_creaking");
        LABEL_WITHER = createMaterial("block/label_wither");
        LABEL_CREEPER = createMaterial("block/label_creeper");
        LABEL_SLIME = createMaterial("block/label_slime");
        LABEL_GUARDIAN = createMaterial("block/label_guardian");
        LABEL_WARDEN = createMaterial("block/label_warden");
        LABEL_ALLAY = createMaterial("block/label_allay");
        LABEL_AXOLOTL = createMaterial("block/label_axolotl");
        LABEL_ENDERMAN = createMaterial("block/label_enderman");
        LABEL_ENDERDRAGON = createMaterial("block/label_enderdragon");
        LABEL_SHEEP = createMaterial("block/label_sheep");
        LABEL_PIG = createMaterial("block/label_pig");
        LABEL_BEE = createMaterial("block/label_bee");
        LABEL_SNOUT = createMaterial("block/label_snout");
    }

    private static Material createMaterial(final String path) {
        return new Material(Identifier.fromNamespaceAndPath(ResinBilliards.MOD_ID, path));
    }
}
