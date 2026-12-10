package com.github.ysbbbbbb.kaleidoscopetavern.block.dispenser;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.item.BottleBlockItem;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.DirectionalPlaceContext;
import net.minecraft.world.level.block.DispenserBlock;

public class BottleBlockDispenseBehavior implements DispenseBehavior {
    public static final MapCodec<BottleBlockDispenseBehavior> MAP_CODEC = MapCodec.unit(BottleBlockDispenseBehavior::new);

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        ServerLevel level = source.level();
        if (stack.getItem() instanceof BottleBlockItem bottleBlockItem) {
            Direction facing = source.state().getValue(DispenserBlock.FACING);
            BlockPos placePos = source.pos().relative(facing);
            Direction placeDirection = facing.getAxis() == Direction.Axis.Y ? Direction.NORTH : facing;
            try {
                DirectionalPlaceContext context = new DirectionalPlaceContext(level, placePos, facing, stack, placeDirection);
                if (bottleBlockItem.place(context).consumesAction()) {
                    return DispenseBehavior.DispenseResult.success(stack);
                }
            } catch (Exception exception) {
                KaleidoscopeTavern.LOGGER.error("Error trying to place bottle block item from dispenser", exception);
            }
        }

        return DispenseBehavior.DispenseResult.failure();
    }

    @Override
    public MapCodec<? extends DispenseBehavior> codec() {
        return MAP_CODEC;
    }
}
