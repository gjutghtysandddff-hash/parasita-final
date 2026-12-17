package br.edu.parasita.item;

import br.edu.parasita.system.InfectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class InfectionSporeItem extends Item {
    public InfectionSporeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
            int stage = InfectionEvents.getStage(serverPlayer);
            if (stage < 3) {
                InfectionEvents.setStage(serverPlayer, stage + 1);
                serverPlayer.sendSystemMessage(Component.literal(
                    "A infecção avançou para o estágio " + (stage + 1) + "."));
                if (!serverPlayer.getAbilities().instabuild) {
                    stack.shrink(1);
                }
            } else {
                serverPlayer.sendSystemMessage(Component.literal(
                    "O parasita já alcançou o estágio máximo desta versão."));
            }
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
