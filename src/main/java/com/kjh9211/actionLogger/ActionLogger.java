package com.kjh9211.actionLogger;

import org.bukkit.plugin.java.JavaPlugin;

public final class ActionLogger extends JavaPlugin {

    private FileLogger fileLogger;

    @Override
    public void onEnable() {
        // Plugin startup logic
        saveDefaultConfig();
        this.fileLogger = new FileLogger(getDataFolder());
        getServer().getPluginManager().registerEvents(new PlayerActionListener(this, this.fileLogger), this);
        getLogger().info("ActionLogger has been enabled. Logging to file.");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        if (this.fileLogger != null) {
            fileLogger.close();
        }
        getLogger().info("ActionLogger has been disabled.");
    }
}
