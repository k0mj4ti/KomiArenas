package me.komi.komiArenas.listeners;

import me.komi.komiArenas.data.ArenaData;
import me.komi.komiArenas.managers.ArenaManager;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import static me.komi.komiArenas.managers.ConfigManager.allArenas;

public class PlayerMoveListener implements Listener {
    private ArenaManager arenaManager;
    public PlayerMoveListener(ArenaManager arenaManager){
        this.arenaManager = arenaManager;
    }
    @EventHandler
    public void playerMoveListener(PlayerMoveEvent e){
        if (e.getFrom().getBlock().equals(e.getTo().getBlock())) return;
        Player player = e.getPlayer();
        for (ArenaData arena : allArenas.values()){
            boolean inBounding = isInBoundingBox(e.getTo(), arena.getPos1(), arena.getPos2());
            if (inBounding){
                arenaManager.joinArena(player.getUniqueId(), arena.getArenaType());
            }
        }

    }
    private boolean isInBoundingBox(Location loc, Location corner1, Location corner2) {
        double minX = Math.min(corner1.getX(), corner2.getX());
        double maxX = Math.max(corner1.getX(), corner2.getX());
        double minY = Math.min(corner1.getY(), corner2.getY());
        double maxY = Math.max(corner1.getY(), corner2.getY());
        double minZ = Math.min(corner1.getZ(), corner2.getZ());
        double maxZ = Math.max(corner1.getZ(), corner2.getZ());

        double x = loc.getX(), y = loc.getY(), z = loc.getZ();
        return x >= minX && x <= maxX && y >= minY && y <= maxY && z >= minZ && z <= maxZ;
    }

}
