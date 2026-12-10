package com.github.ysbbbbbb.kaleidoscopetavern.init;

import com.github.ysbbbbbb.kaleidoscopetavern.fluid.JuiceFluidType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern.MOD_ID;
import static com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern.modLoc;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(BuiltInRegistries.FLUID, MOD_ID);

    // ID
    public static final Identifier GRAPE_JUICE_ID = modLoc("grape_juice");
    public static final Identifier ICE_GRAPE_JUICE_ID = modLoc("ice_grape_juice");
    public static final Identifier GOLD_GRAPE_JUICE_ID = modLoc("gold_grape_juice");
    public static final Identifier GREEN_GRAPE_JUICE_ID = modLoc("green_grape_juice");
    public static final Identifier SWEET_BERRIES_JUICE_ID = modLoc("sweet_berries_juice");
    public static final Identifier GLOW_BERRIES_JUICE_ID = modLoc("glow_berries_juice");

    // FluidType
    public static final Supplier<JuiceFluidType> GRAPE_JUICE_TYPE = FLUIDS.register("grape_juice", () -> new JuiceFluidType(GRAPE_JUICE_ID, 0, ModItems.GRAPE_BUCKET.key()));
    public static final Supplier<JuiceFluidType> ICE_GRAPE_JUICE_TYPE = FLUIDS.register("ice_grape_juice", () -> new JuiceFluidType(ICE_GRAPE_JUICE_ID, 0, ModItems.ICE_GRAPE_BUCKET.key()));
    public static final Supplier<JuiceFluidType> GOLD_GRAPE_JUICE_TYPE = FLUIDS.register("gold_grape_juice", () -> new JuiceFluidType(GOLD_GRAPE_JUICE_ID, 0, ModItems.GOLD_GRAPE_BUCKET.key()));
    public static final Supplier<JuiceFluidType> GREEN_GRAPE_JUICE_TYPE = FLUIDS.register("green_grape_juice", () -> new JuiceFluidType(GREEN_GRAPE_JUICE_ID, 0, ModItems.GREEN_GRAPE_BUCKET.key()));
    public static final Supplier<JuiceFluidType> SWEET_BERRIES_JUICE_TYPE = FLUIDS.register("sweet_berries_juice", () -> new JuiceFluidType(SWEET_BERRIES_JUICE_ID, 0, ModItems.SWEET_BERRIES_BUCKET.key()));
    public static final Supplier<JuiceFluidType> GLOW_BERRIES_JUICE_TYPE = FLUIDS.register("glow_berries_juice", () -> new JuiceFluidType(GLOW_BERRIES_JUICE_ID, 14, ModItems.GLOW_BERRIES_BUCKET.key()));
}
