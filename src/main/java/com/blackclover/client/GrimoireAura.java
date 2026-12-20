package com.blackclover.client;

import com.blackclover.BlackCloverMod;
import com.blackclover.GrimoireItem;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustColorTransitionOptions;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Vector3f;

/** Particulas de aura alrededor del grimorio flotante. */
@Mod.EventBusSubscriber(modid = BlackCloverMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class GrimoireAura {

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !event.side.isClient()) return;

        Player player = event.player;
        if (player.isInvisible() || player.isSpectator()) return;

        ItemStack stack = GrimoireFloat.find(player);
        if (!(stack.getItem() instanceof GrimoireItem grimoire)) return;

        Level level = player.level();
        RandomSource r = level.random;

        // Posicion del libro (izquierda del jugador segun hacia donde mira el cuerpo)
        double yaw = Math.toRadians(player.yBodyRot);
        double x = player.getX() + Math.cos(yaw) * GrimoireFloat.SIDE;
        double z = player.getZ() + Math.sin(yaw) * GrimoireFloat.SIDE;
        double y = player.getY() + GrimoireFloat.SHOULDER_Y + GrimoireFloat.HEIGHT
                + GrimoireFloat.bob(player.tickCount) + 0.15D;

        // Anillo que gira alrededor del libro
        double a = player.tickCount * 0.35D;
        double rx = x + Math.cos(a) * 0.3D;
        double rz = z + Math.sin(a) * 0.3D;
        double ry = y + (r.nextDouble() - 0.5D) * 0.4D;

        double sx = x + (r.nextDouble() - 0.5D) * 0.4D;
        double sz = z + (r.nextDouble() - 0.5D) * 0.4D;

        switch (grimoire.getType()) {
            case ONE_LEAF -> { // Flama negra
                level.addParticle(new DustColorTransitionOptions(
                        new Vector3f(0.02F, 0.02F, 0.02F), new Vector3f(0.35F, 0.05F, 0.55F), 1.6F),
                        rx, ry, rz, 0.0D, 0.05D, 0.0D);
                level.addParticle(ParticleTypes.LARGE_SMOKE, sx, y + 0.2D, sz, 0.0D, 0.04D, 0.0D);
                if (r.nextInt(3) == 0) {
                    level.addParticle(ParticleTypes.SMOKE, sx, y + 0.3D, sz, 0.0D, 0.06D, 0.0D);
                }
            }
            case TWO_LEAF -> { // Tierra
                level.addParticle(new DustParticleOptions(new Vector3f(0.55F, 0.35F, 0.15F), 1.2F),
                        rx, ry, rz, 0.0D, 0.0D, 0.0D);
                if (r.nextInt(2) == 0) {
                    level.addParticle(new BlockParticleOption(ParticleTypes.FALLING_DUST, Blocks.DIRT.defaultBlockState()),
                            sx, y + 0.4D, sz, 0.0D, 0.0D, 0.0D);
                }
            }
            case THREE_LEAF -> { // Agua
                level.addParticle(new DustParticleOptions(new Vector3f(0.2F, 0.55F, 1.0F), 1.2F),
                        rx, ry, rz, 0.0D, 0.0D, 0.0D);
                if (r.nextInt(2) == 0) {
                    level.addParticle(ParticleTypes.FALLING_WATER, sx, y + 0.3D, sz, 0.0D, 0.0D, 0.0D);
                }
                if (r.nextInt(4) == 0) {
                    level.addParticle(ParticleTypes.DRIPPING_WATER, sx, y + 0.2D, sz, 0.0D, 0.0D, 0.0D);
                }
            }
            case FOUR_LEAF -> { // Viento
                level.addParticle(new DustParticleOptions(new Vector3f(0.25F, 0.9F, 0.4F), 1.1F),
                        rx, ry, rz, 0.0D, 0.0D, 0.0D);
                level.addParticle(ParticleTypes.CLOUD, rx, ry, rz,
                        -Math.sin(a) * 0.04D, 0.01D, Math.cos(a) * 0.04D);
            }
            case FIVE_LEAF -> { // Antimagia: negro y blanco
                level.addParticle(new DustParticleOptions(new Vector3f(0.0F, 0.0F, 0.0F), 1.5F),
                        rx, ry, rz, 0.0D, 0.0D, 0.0D);
                level.addParticle(new DustParticleOptions(new Vector3f(1.0F, 1.0F, 1.0F), 0.8F),
                        x - Math.cos(a) * 0.3D, ry, z - Math.sin(a) * 0.3D, 0.0D, 0.0D, 0.0D);
                if (r.nextInt(4) == 0) {
                    level.addParticle(ParticleTypes.END_ROD, sx, y + 0.2D, sz, 0.0D, 0.05D, 0.0D);
                }
                if (r.nextInt(3) == 0) {
                    level.addParticle(ParticleTypes.SMOKE, sx, y + 0.2D, sz, 0.0D, 0.04D, 0.0D);
                }
            }
        }
    }
}
