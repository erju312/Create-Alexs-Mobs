package com.erju312.cam.init;

import com.erju312.cam.CAMMod;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
        DeferredRegister.create(Registries.SOUND_EVENT, CAMMod.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> AIR_BURST = SOUND_EVENTS.register(
        "air_burst",
        () -> SoundEvent.createVariableRangeEvent(CAMMod.id("air_burst"))
    );

    private ModSounds() {
    }

    public static void init(IEventBus modBus) {
        SOUND_EVENTS.register(modBus);
    }
}
