package dev.example.trainingaura;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.lwjgl.glfw.GLFW;

public final class TrainingAuraClient implements ClientModInitializer {
    private static final double RANGE = 3.5;
    private static final int ATTACK_INTERVAL_TICKS = 10; // 6 CPS
    private static KeyMapping toggleKey;
    private static boolean enabled = false;
    private static int cooldown = 0;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.training_aura.toggle",
                GLFW.GLFW_KEY_R,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                enabled = !enabled;
                if (client.player != null) {
                    client.player.displayClientMessage(
                            Component.literal("Training Aura: " + (enabled ? "ON" : "OFF")),
                            true
                    );
                }
            }

            if (!enabled || client.player == null || client.level == null
                    || client.screen != null || client.player.isSpectator()) {
                return;
            }

            if (cooldown > 0) {
                cooldown--;
                return;
            }

            LivingEntity target = findNearestMonster(client);
            if (target != null) {
                client.gameMode.attack(client.player, target);
                client.player.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
                cooldown = ATTACK_INTERVAL_TICKS;
            }
        });
    }

    private static LivingEntity findNearestMonster(Minecraft client) {
        LivingEntity best = null;
        double bestDistance = RANGE * RANGE;

        for (var entity : client.level.entitiesForRendering()) {
            if (!(entity instanceof Monster monster) || !monster.isAlive()
                    || monster.isRemoved() || monster.isInvulnerable()) {
                continue;
            }

            double distance = client.player.distanceToSqr(monster);
            if (distance < bestDistance && client.player.hasLineOfSight(monster)) {
                best = monster;
                bestDistance = distance;
            }
        }
        return best;
    }
}
