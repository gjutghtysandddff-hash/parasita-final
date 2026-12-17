package br.edu.parasita.system;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class InfectionEvents {
    private static final String STAGE_KEY = "parasita_infection_stage";

    public static int getStage(ServerPlayer player) {
        return player.getPersistentData().getInt(STAGE_KEY);
    }

    public static void setStage(ServerPlayer player, int stage) {
        player.getPersistentData().putInt(STAGE_KEY, Math.max(0, Math.min(3, stage)));
    }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) {
            return;
        }
        int stage = getStage(player);
        if (stage >= 2 && player.level().isNight() && player.tickCount % 100 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0, false, true));
            player.sendSystemMessage(net.minecraft.network.chat.Component.literal(
                "Você sente o parasita tentando assumir o controle..."));
        }
    }
}
