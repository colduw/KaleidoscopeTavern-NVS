package com.github.ysbbbbbb.kaleidoscopetavern.fluid;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.PathType;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class JuiceFluidType extends BaseFlowingFluid {
    private final Identifier id;

    public JuiceFluidType(Identifier id, int lightLevel, ResourceKey<Item> itemResourceKey) {
        super(Fluid.Properties.of()
                .descriptionId(Util.makeDescriptionId("block", id))
                .bucketItem(itemResourceKey)
                .canExtinguish(true)
                // 不能无限
                .supportsBoating(true)
                .soundEvent(SoundEvents.BUCKET_FILL)
                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                .canHydrate(true)
                .lightEmission(lightLevel),

                null
        );

        this.id = id;
    }

    public Identifier getId() {
        return id;
    }

    @Override
    @Nullable
    public PathType getBlockPathType(FluidState state, BlockGetter level, BlockPos pos,
                                     @Nullable Mob mob, boolean canFluidLog) {
        return canFluidLog ? super.getBlockPathType(state, level, pos, mob, true) : null;
    }
}
