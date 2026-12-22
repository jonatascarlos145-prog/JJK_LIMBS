package br.com.limbs.standalone;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

public class LimbsConfig {
    private static final ForgeConfigSpec.Builder B = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec.BooleanValue AFFECT_PLAYERS = B.define("affectPlayers", true);
    public static final ForgeConfigSpec.BooleanValue AFFECT_MOBS = B.define("affectMobs", true);
    public static final ForgeConfigSpec.BooleanValue BLEEDING = B.define("bleedingEnabled", true);
    public static final ForgeConfigSpec.BooleanValue LEG_PENALTY = B.define("legPenaltyEnabled", true);
    public static final ForgeConfigSpec SPEC = B.build();
    public static void register() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SPEC);
    }
}
