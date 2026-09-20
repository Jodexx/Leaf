package org.dreeam.leaf.event;

import org.bukkit.Location;
import org.bukkit.block.Hopper;
import org.bukkit.event.Event;
import org.bukkit.persistence.PersistentDataContainer;
import org.jetbrains.annotations.NotNull;

public abstract class CustomHopperEvent extends Event {

    private final Hopper hopper;
    private final PersistentDataContainer persistentDataContainer;

    public CustomHopperEvent(@NotNull Hopper hopper, PersistentDataContainer persistentDataContainer) {
        this.hopper = hopper;
        this.persistentDataContainer = persistentDataContainer;
    }

    @NotNull
    public Location getLocation() {
        return hopper.getLocation();
    }

    @NotNull
    public Hopper getHopper() {
        return hopper;
    }

    @NotNull
    public PersistentDataContainer getPersistentDataContainer() {
        return persistentDataContainer;
    }
}
