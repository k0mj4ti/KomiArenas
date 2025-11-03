package me.komi.komiArenas.listeners;

import me.komi.komiArenas.data.ArenaData;
import me.komi.komiArenas.data.PlayerSession;
import me.komi.komiArenas.managers.ArenaManager;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

import java.util.UUID;

import static me.komi.komiArenas.managers.ConfigManager.allArenas;

public class PlayerMoveListener implements Listener {
    private ArenaManager arenaManager;
    public PlayerMoveListener(ArenaManager arenaManager){
        this.arenaManager = arenaManager;
    }
    @EventHandler
    public void playerMoveListener(PlayerMoveEvent e) {
        if (e.getFrom().getBlock().equals(e.getTo().getBlock())) return;

        Player player = e.getPlayer();
        UUID playerId = player.getUniqueId();

        PlayerSession session = arenaManager.getSession(playerId);
        ArenaData currentArena = (session != null) ? session.getArenaData() : null;
        ArenaData newArena = null;

        for (ArenaData arena : allArenas.values()) {
            if (isInBoundingBox(e.getTo(), arena.getPos1(), arena.getPos2())) {
                newArena = arena;
                break;
            }
        }

        if (currentArena == null && newArena != null) {
            arenaManager.joinArena(playerId, newArena.getArenaType(), newArena);
            return;
        }

        if (currentArena != null && newArena == null) {
            arenaManager.leaveArena(playerId, false, currentArena);
            return;
        }

        if (currentArena != null && newArena != null && !currentArena.equals(newArena)) {
            arenaManager.leaveArena(playerId, false, currentArena);
            arenaManager.joinArena(playerId, newArena.getArenaType(), newArena);
        }
        if (currentArena != null && player.getLocation().getY() < currentArena.getVoidTeleport()){
            arenaManager.leaveArena(playerId, true, currentArena);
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
