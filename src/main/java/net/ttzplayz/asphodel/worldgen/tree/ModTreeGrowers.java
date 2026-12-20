package net.ttzplayz.asphodel.worldgen.tree;

import net.minecraft.world.level.block.grower.TreeGrower;
import net.ttzplayz.asphodel.Asphodel;
import net.ttzplayz.asphodel.worldgen.ModConfiguredFeatures;

import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower PALE_WILLOW = new TreeGrower(Asphodel.MOD_ID + ":pale_willow",
            Optional.empty(), Optional.of(ModConfiguredFeatures.PALE_WILLOW_KEY), Optional.empty());
}
