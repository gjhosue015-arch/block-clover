package com.blackclover.race;

import com.blackclover.BlackCloverMod;
import net.minecraft.server.level.ServerPlayer;

import javax.annotation.Nullable;

public enum Race {
    HUMAN("human"),
    DARK_ELF("dark_elf");

    public final String id;

    Race(String id) {
        this.id = id;
    }

    public String translationKey() {
        return "race." + BlackCloverMod.MODID + "." + id;
    }

    @Nullable
    public static Race fromId(String id) {
        for (Race r : values()) {
            if (r.id.equals(id)) return r;
        }
        return null;
    }

    /** Aqui van los beneficios de cada raza (se aplican al elegirla). Pendiente de definir. */
    public void applyBenefits(ServerPlayer player) {
        // TODO: beneficios por raza
    }
}
