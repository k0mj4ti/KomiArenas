package me.komi.komiArenas.data;

import org.bukkit.Location;

public class ArenaData {
    private String name;
    private Location pos1;
    private Location pos2;
    private Location respawnPoint;
    private Integer voidTeleport;
    private ArenaType arenaType;

    public ArenaData(String name, Location pos1, Location pos2, Location respawnPoint, Integer voidTeleport, ArenaType arenaType){
        this.name = name;
        this.pos1 = pos1;
        this.pos2 = pos2;
        this.respawnPoint = respawnPoint;
        this.voidTeleport = voidTeleport;
        this.arenaType = arenaType;
    }

    public Location getPos1() {
        return pos1;
    }

    public void setPos1(Location pos1) {
        this.pos1 = pos1;
    }

    public Location getPos2() {
        return pos2;
    }

    public void setPos2(Location pos2) {
        this.pos2 = pos2;
    }

    public Location getRespawnPoint() {
        return respawnPoint;
    }

    public void setRespawnPoint(Location respawnPoint) {
        this.respawnPoint = respawnPoint;
    }

    public Integer getVoidTeleport() {
        return voidTeleport;
    }

    public void setVoidTeleport(Integer voidTeleport) {
        this.voidTeleport = voidTeleport;
    }

    public ArenaType getArenaType() {
        return arenaType;
    }

    public void setArenaType(ArenaType arenaType) {
        this.arenaType = arenaType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
