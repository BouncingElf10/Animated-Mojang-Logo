package com.bouncingelf10.amj.sound;

import com.bouncingelf10.amj.AnimatedMojangLogoClient;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent STARTUP = register("startup");

    private static SoundEvent register(String id) {
        Identifier location = Identifier.fromNamespaceAndPath(AnimatedMojangLogoClient.MOD_ID, id);
        return SoundEvent.createVariableRangeEvent(location);
    }

    public static void initialize() { }
}