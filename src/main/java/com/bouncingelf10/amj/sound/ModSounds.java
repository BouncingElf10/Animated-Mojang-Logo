package com.bouncingelf10.amj.sound;

import com.bouncingelf10.amj.AnimatedMojangLogoClient;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent STARTUP = register("startup");

    private static SoundEvent register(String id) {
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(AnimatedMojangLogoClient.MOD_ID, id);
        return SoundEvent.createVariableRangeEvent(location);
    }

    public static void initialize() { }
}