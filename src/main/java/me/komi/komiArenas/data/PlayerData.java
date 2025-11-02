package me.komi.komiArenas.data;

import org.bukkit.Bukkit;

import java.util.UUID;

public class PlayerData {
    private UUID uuid;
    private String displayName;
    private Integer kills;
    private Integer assists;
    private Integer deaths;

    public PlayerData(UUID uuid, String displayName, Integer kills, Integer assists, Integer deaths){
        this.uuid = uuid;
        this.displayName = displayName;
        this.kills = kills;
        this.assists = assists;
        this.deaths = deaths;
    }
    public PlayerData(UUID uuid){
        this.uuid = uuid;
        this.displayName = Bukkit.getPlayer(uuid).getName();
        this.kills = 0;
        this.assists = 0;
        this.deaths = 0;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Integer getKills() {
        return kills;
    }

    public void setKills(Integer kills) {
        this.kills = kills;
    }
    public void addKills(Integer amount) {
        this.kills = this.kills + amount;
    }

    public Integer getAssists() {
        return assists;
    }
    public void addAssists(Integer amount){
        this.assists = this.assists + amount;
    }

    public void setAssists(Integer assists) {
        this.assists = assists;
    }

    public Integer getDeaths() {
        return deaths;
    }

    public Integer addDeath() {
        return deaths++;
    }

    public void setDeaths(Integer deaths) {
        this.deaths = deaths;
    }

}
