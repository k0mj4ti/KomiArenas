package me.komi.komiArenas.managers;

import me.komi.komiArenas.KomiArenas;
import me.komi.komiArenas.data.ArenaData;
import me.komi.komiArenas.data.ArenaType;
import me.komi.komiArenas.data.PlayerData;
import org.bukkit.Location;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;

public class ConfigManager {
    public static HashMap<UUID, PlayerData> allPlayers = new HashMap<>();
    public static HashMap<String, ArenaData> allArenas = new HashMap<>();
    private final File file;
    private final YamlConfiguration config;

    public ConfigManager() {
        this.file = new File(KomiArenas.getInstance().getDataFolder(), "arenas.yml");
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException("Failed to create arenas.yml", e);
            }
        }
        this.config = YamlConfiguration.loadConfiguration(file);
    }

    public void createNewArena(ArenaData arenaData){
        if (allArenas.containsKey(arenaData.getName())) return;
        allArenas.put(arenaData.getName(), arenaData);
        saveAllArenas();
    }
    public ArenaData getArenaByName(String name){
        return allArenas.get(name);
    }

    public void saveAllArenas() {
        for (ArenaData arena : allArenas.values()) {
            saveConfig(arena);
        }

        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void saveConfig(ArenaData arena)  {
        String path = "arenas." + arena.getName();
        config.set(path + ".pos1", arena.getPos1());
        config.set(path + ".pos2", arena.getPos2());
        config.set(path + ".respawn", arena.getRespawnPoint());
        config.set(path + ".voidTeleport", arena.getVoidTeleport());
        config.set(path + ".type", arena.getArenaType().name());

    }
    public void loadConfig(){
        if (config.getConfigurationSection("arenas") == null) return;

        for (String name : config.getConfigurationSection("arenas").getKeys(false)) {
            Location pos1 = config.getLocation("arenas." + name + ".pos1");
            Location pos2 = config.getLocation("arenas." + name + ".pos2");
            Location respawn = config.getLocation("arenas." + name + ".respawn");
            int voidTeleport = config.getInt("arenas." + name + ".voidTeleport");
            ArenaType type = ArenaType.valueOf(config.getString("arenas." + name + ".type"));

            ArenaData arena = new ArenaData(name, pos1, pos2, respawn, voidTeleport, type);
            allArenas.put(name, arena);
        }
    }
}
