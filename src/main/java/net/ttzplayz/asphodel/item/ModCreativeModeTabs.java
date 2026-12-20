package net.ttzplayz.asphodel.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ttzplayz.asphodel.Asphodel;
import net.ttzplayz.asphodel.block.ModBlocks;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Asphodel.MOD_ID);

    public static final Supplier<CreativeModeTab> ASPHODEL = CREATIVE_MODE_TAB.register("asphodel_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.RESIN_CLUMP.get()))
                    .title(Component.translatable("creativetab.asphodel.asphodel_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.PALE_MOSS_BLOCK);
                        output.accept(ModBlocks.PALE_MOSS_CARPET);
                        output.accept(ModBlocks.PALE_WILLOW_LOG);
                        output.accept(ModBlocks.PALE_WILLOW_WOOD);
                        output.accept(ModBlocks.STRIPPED_PALE_WILLOW_LOG);
                        output.accept(ModBlocks.STRIPPED_PALE_WILLOW_WOOD);
                        output.accept(ModBlocks.PALE_WILLOW_PLANKS);
                        output.accept(ModBlocks.PALE_WILLOW_LEAVES);
                        output.accept(ModBlocks.PEERING_PALE_WILLOW_LOG);
                        output.accept(ModBlocks.GAZING_PALE_WILLOW_LOG);
                        output.accept(ModBlocks.WHISPERING_PALE_WILLOW_LOG);
                        output.accept(ModBlocks.WILLOW_BRANCH);

                        output.accept(ModBlocks.PALE_WILLOW_STAIRS);
                        output.accept(ModBlocks.PALE_WILLOW_SLAB);
                        output.accept(ModBlocks.PALE_WILLOW_PRESSURE_PLATE);
                        output.accept(ModBlocks.PALE_WILLOW_BUTTON);
                        output.accept(ModBlocks.PALE_WILLOW_FENCE);
                        output.accept(ModBlocks.PALE_WILLOW_FENCE_GATE);
                        output.accept(ModBlocks.PALE_WILLOW_DOOR);
                        output.accept(ModBlocks.PALE_WILLOW_TRAPDOOR);

                        output.accept(ModBlocks.RESIN_BLOCK);
                        output.accept(ModBlocks.RESIN_BRICKS);
                        output.accept(ModBlocks.CHISELED_RESIN_BRICKS);

                        output.accept(ModBlocks.RESIN_BRICK_STAIRS);
                        output.accept(ModBlocks.RESIN_BRICK_SLAB);
                        output.accept(ModBlocks.RESIN_BRICK_WALL);


            }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
