package com.blackclover.client;

import com.blackclover.GrimoireItem;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

/** Datos compartidos por el render del libro flotante y su aura. */
public final class GrimoireFloat {
    /** Distancia hacia la izquierda del jugador. */
    public static final float SIDE = 0.6F;
    /** Altura relativa a los hombros (negativo = mas abajo). */
    public static final float HEIGHT = -0.35F;
    /** Altura de los hombros sobre los pies. */
    public static final double SHOULDER_Y = 1.5D;

    private GrimoireFloat() {}

    public static float bob(float ticks) {
        return Mth.sin(ticks * 0.1F) * 0.05F;
    }

    /** Primer grimorio del inventario que NO este en la mano principal (ese se ve en la mano). */
    public static ItemStack find(Player player) {
        ItemStack held = player.getMainHandItem();
        for (ItemStack stack : player.getInventory().items) {
            if (stack.getItem() instanceof GrimoireItem && stack != held) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }
}
