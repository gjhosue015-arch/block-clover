package com.blackclover;

import net.minecraft.world.item.Rarity;

public enum GrimoireType {
    ONE_LEAF("grimoire_1_leaf", 1, Rarity.UNCOMMON),   // Flama negra (personalizado)
    TWO_LEAF("grimoire_2_leaf", 2, Rarity.UNCOMMON),   // Tierra (marron)
    THREE_LEAF("grimoire_3_leaf", 3, Rarity.RARE),     // Agua (azul)
    FOUR_LEAF("grimoire_4_leaf", 4, Rarity.EPIC),      // Viento (verde)
    FIVE_LEAF("grimoire_5_leaf", 5, Rarity.EPIC);      // Antimagia (negro y blanco)

    public final String id;
    public final int leaves;
    public final Rarity rarity;

    GrimoireType(String id, int leaves, Rarity rarity) {
        this.id = id;
        this.leaves = leaves;
        this.rarity = rarity;
    }
}
