package net.ttzplayz.asphodel.entity.custom;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class CreakingEntity extends Monster {
    public CreakingEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }
}
