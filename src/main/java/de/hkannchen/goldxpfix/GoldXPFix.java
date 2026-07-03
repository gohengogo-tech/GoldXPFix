package de.hkannchen.goldxpfix;

import org.bukkit.plugin.java.JavaPlugin;

public final class GoldXPFix extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new PiglinXpListener(), this);
        getLogger().info("GoldXPFix enabled: Zombified Piglins killed by entity cramming now drop 5 XP.");
    }
}
