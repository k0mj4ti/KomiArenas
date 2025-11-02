package me.komi.komiArenas;

import me.komi.komiArenas.commands.komiarena;
import me.komi.komiArenas.listeners.PlayerMoveListener;
import me.komi.komiArenas.managers.ConfigManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class KomiArenas extends JavaPlugin {
    private static KomiArenas instance;
    private ConfigManager arenaManager;

    @Override
    public void onEnable() {
        instance = this;
        arenaManager = new ConfigManager();

        arenaManager.loadConfig();

        getServer().getPluginManager().registerEvents(new PlayerMoveListener(), this);

        getCommand("komiarena").setExecutor(new komiarena(arenaManager));
    }

    @Override
    public void onDisable() {
        arenaManager.saveAllArenas();
    }
    public static KomiArenas getInstance(){
        return instance;
    }
}
