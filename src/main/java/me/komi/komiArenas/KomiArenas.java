package me.komi.komiArenas;

import me.komi.komiArenas.commands.komiarena;
import me.komi.komiArenas.items.AllItems;
import me.komi.komiArenas.listeners.EntityDamageByEntityListener;
import me.komi.komiArenas.listeners.EntityDamageListener;
import me.komi.komiArenas.listeners.PlayerMoveListener;
import me.komi.komiArenas.managers.ArenaManager;
import me.komi.komiArenas.managers.ConfigManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.checkerframework.checker.units.qual.A;

public final class KomiArenas extends JavaPlugin {
    private static KomiArenas instance;
    private AllItems allItems;
    private ArenaManager arenaManager;
    private ConfigManager configManager;

    @Override
    public void onEnable() {
        instance = this;
        allItems = new AllItems();
        configManager = new ConfigManager();
        arenaManager = new ArenaManager(allItems);

        configManager.loadConfig();

        getServer().getPluginManager().registerEvents(new PlayerMoveListener(arenaManager), this);
        getServer().getPluginManager().registerEvents(new EntityDamageListener(arenaManager), this);
        getServer().getPluginManager().registerEvents(new EntityDamageByEntityListener(arenaManager), this);



        getCommand("komiarena").setExecutor(new komiarena(configManager));
    }

    @Override
    public void onDisable() {
        configManager.saveAllArenas();
    }
    public static KomiArenas getInstance(){
        return instance;
    }
}
