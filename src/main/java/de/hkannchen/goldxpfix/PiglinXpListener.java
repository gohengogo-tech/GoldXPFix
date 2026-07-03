package de.hkannchen.goldxpfix;

import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;

public final class PiglinXpListener implements Listener {

    private static final int ZOMBIFIED_PIGLIN_XP = 5;

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityDeath(EntityDeathEvent event) {
        if (event.getEntityType() != EntityType.ZOMBIFIED_PIGLIN) {
            return;
        }

        if (event.getDroppedExp() > 0) {
            return;
        }

        EntityDamageEvent lastDamage = event.getEntity().getLastDamageCause();
        if (lastDamage == null) {
            return;
        }

        if (lastDamage.getCause() != EntityDamageEvent.DamageCause.CRAMMING) {
            return;
        }

        event.setDroppedExp(ZOMBIFIED_PIGLIN_XP);
    }
}
