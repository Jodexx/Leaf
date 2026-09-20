package org.dreeam.leaf.event;

import org.bukkit.block.Hopper;
import org.bukkit.event.HandlerList;
import org.bukkit.persistence.PersistentDataContainer;
import org.jetbrains.annotations.NotNull;

public class CustomHopperLoadEvent extends CustomHopperEvent {
    private static final HandlerList handlers = new HandlerList();

    public CustomHopperLoadEvent(@NotNull Hopper hopper, PersistentDataContainer persistentDataContainer) {
        super(hopper, persistentDataContainer);
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}
