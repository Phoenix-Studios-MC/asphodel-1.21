package net.ttzplayz.asphodel.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.ttzplayz.asphodel.Asphodel;
import net.ttzplayz.asphodel.block.ModBlocks;
import net.ttzplayz.asphodel.util.ModTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Asphodel.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.PALE_WILLOW)
                .add(ModBlocks.PALE_WILLOW_LOG.get().asItem())
                .add(ModBlocks.PALE_WILLOW_WOOD.get().asItem())
                .add(ModBlocks.STRIPPED_PALE_WILLOW_LOG.get().asItem())
                .add(ModBlocks.STRIPPED_PALE_WILLOW_WOOD.get().asItem())
                .add(ModBlocks.PEERING_PALE_WILLOW_LOG.get().asItem())
                .add(ModBlocks.GAZING_PALE_WILLOW_LOG.get().asItem())
                .add(ModBlocks.WHISPERING_PALE_WILLOW_LOG.get().asItem())
                .add(ModBlocks.PALE_WILLOW_PLANKS.get().asItem())
                .add(ModBlocks.PALE_WILLOW_LEAVES.get().asItem())
                .add(ModBlocks.PALE_WILLOW_STAIRS.get().asItem())
                .add(ModBlocks.PALE_WILLOW_SLAB.get().asItem())
                .add(ModBlocks.PALE_WILLOW_BUTTON.get().asItem())
                .add(ModBlocks.PALE_WILLOW_PRESSURE_PLATE.get().asItem())
                .add(ModBlocks.PALE_WILLOW_FENCE.get().asItem())
                .add(ModBlocks.PALE_WILLOW_FENCE_GATE.get().asItem())
                .add(ModBlocks.PALE_WILLOW_DOOR.get().asItem())
                .add(ModBlocks.PALE_WILLOW_TRAPDOOR.get().asItem());
        tag(ItemTags.LOGS)
                .add(ModBlocks.PALE_WILLOW_LOG.get().asItem())
                .add(ModBlocks.PALE_WILLOW_WOOD.get().asItem())
                .add(ModBlocks.STRIPPED_PALE_WILLOW_LOG.get().asItem())
                .add(ModBlocks.STRIPPED_PALE_WILLOW_WOOD.get().asItem())
                .add(ModBlocks.PEERING_PALE_WILLOW_LOG.get().asItem())
                .add(ModBlocks.GAZING_PALE_WILLOW_LOG.get().asItem())
                .add(ModBlocks.WHISPERING_PALE_WILLOW_LOG.get().asItem());
        tag(ItemTags.PLANKS)
                .add(ModBlocks.PALE_WILLOW_PLANKS.get().asItem());
        tag(ItemTags.LEAVES)
                .add(ModBlocks.PALE_WILLOW_LEAVES.get().asItem());

        tag(ItemTags.WOODEN_STAIRS)
                .add(ModBlocks.PALE_WILLOW_STAIRS.get().asItem());
        tag(ItemTags.WOODEN_SLABS)
                .add(ModBlocks.PALE_WILLOW_SLAB.get().asItem());
        tag(ItemTags.WOODEN_BUTTONS)
                .add(ModBlocks.PALE_WILLOW_BUTTON.get().asItem());
        tag(ItemTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.PALE_WILLOW_PRESSURE_PLATE.get().asItem());
        tag(ItemTags.WOODEN_FENCES)
                .add(ModBlocks.PALE_WILLOW_FENCE.get().asItem());
        tag(ItemTags.WOODEN_DOORS)
                .add(ModBlocks.PALE_WILLOW_DOOR.get().asItem());
        tag(ItemTags.WOODEN_TRAPDOORS)
                .add(ModBlocks.PALE_WILLOW_TRAPDOOR.get().asItem());

        tag(ItemTags.SLABS)
                .add(ModBlocks.RESIN_BRICK_SLAB.get().asItem());
        tag(ItemTags.STAIRS)
                .add(ModBlocks.RESIN_BRICK_STAIRS.get().asItem());
        tag(ItemTags.WALLS)
                .add(ModBlocks.RESIN_BRICK_WALL.get().asItem());
    }
}
