package br.com.limbs.standalone;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.MinecraftForge;

@Mod(LimbsStandalone.MODID)
public class LimbsStandalone {
    public static final String MODID = "jjk_limbs";
    public LimbsStandalone() {
        LimbsConfig.register();
        MinecraftForge.EVENT_BUS.register(new LimbEvents());
    }
}
