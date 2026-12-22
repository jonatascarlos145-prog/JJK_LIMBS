package br.com.limbs.standalone;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class LimbEvents {
    private static final String KEY = "JJKLimbs";
    private static final String[] PARTS = {"head","heart","body","leftArm","rightArm","leftLeg","rightLeg"};

    private CompoundTag data(LivingEntity e) {
        CompoundTag root = e.getPersistentData();
        if (!root.contains(KEY)) {
            CompoundTag d = new CompoundTag();
            for (String p : PARTS) d.putFloat(p, capacity(p));
            d.putBoolean("bleeding", false);
            root.put(KEY, d);
        }
        return root.getCompound(KEY);
    }
    private float capacity(String p) {
        if (p.equals("head") || p.equals("heart")) return 1.5f;
        if (p.equals("body")) return 2.0f;
        return p.endsWith("Arm") ? 0.35f : 0.45f;
    }
    @SubscribeEvent
    public void onHurt(LivingHurtEvent event) {
        LivingEntity e = event.getEntity();
        if (e.level().isClientSide || (!LimbsConfig.AFFECT_MOBS.get() && !(e instanceof Player))
                || (!LimbsConfig.AFFECT_PLAYERS.get() && e instanceof Player)) return;
        CompoundTag d = data(e);
        String[] weighted = {"leftArm","rightArm","leftLeg","rightLeg","body","head"};
        String part = weighted[e.getRandom().nextInt(weighted.length)];
        float wear = event.getAmount() / Math.max(1.0f, e.getMaxHealth()) *
                (event.getSource().getMsgId().toLowerCase().contains("mob") ? 1.1f : 2.6f);
        float remaining = d.getFloat(part) - wear;
        d.putFloat(part, remaining);
        if (remaining <= 0) d.putBoolean(part + "Lost", true);
        if (LimbsConfig.BLEEDING.get() && wear > 0.08f) d.putBoolean("bleeding", true);
    }
    @SubscribeEvent
    public void onTick(LivingEvent.LivingTickEvent event) {
        LivingEntity e = event.getEntity();
        if (e.level().isClientSide || e.tickCount % 20 != 0) return;
        CompoundTag d = data(e);
        if (d.getBoolean("bleeding") && e.isAlive()) {
            e.hurt(e.damageSources().generic(), Math.max(0.1f, e.getMaxHealth() * 0.01f));
        }
        if (LimbsConfig.LEG_PENALTY.get() &&
                d.getBoolean("leftLegLost") && d.getBoolean("rightLegLost")) {
            var speed = e.getAttribute(Attributes.MOVEMENT_SPEED);
            if (speed != null) e.setDeltaMovement(e.getDeltaMovement().multiply(0.5, 1.0, 0.5));
        }
    }
}
