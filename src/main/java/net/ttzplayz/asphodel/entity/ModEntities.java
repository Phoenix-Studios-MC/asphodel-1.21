package net.ttzplayz.asphodel.entity;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ttzplayz.asphodel.Asphodel;
import net.ttzplayz.asphodel.entity.custom.CreakingEntity;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, Asphodel.MOD_ID);

    public static final Supplier<EntityType<CreakingEntity>> CREAKING =
            ENTITY_TYPES.register("creaking", () -> EntityType.Builder.of(CreakingEntity::new, MobCategory.MONSTER)
                    .sized(0.75f, 0.35f).build("creaking"));



    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
