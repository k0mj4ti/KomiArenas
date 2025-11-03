package me.komi.komiArenas.listeners;

import me.komi.komiArenas.data.PlayerSession;
import me.komi.komiArenas.managers.ArenaManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;

import java.util.UUID;

public class EntityDamageListener implements Listener {
    public ArenaManager arenaManager;
    public EntityDamageListener(ArenaManager arenaManager){
        this.arenaManager = arenaManager;
    }
    @EventHandler
    public void entityDamageListener(EntityDamageEvent e) {
        if (!(e.getEntity() instanceof Player player)) return;

        UUID playerId = player.getUniqueId();
        PlayerSession session = arenaManager.getSession(playerId);

        if (session == null || session.getArenaData() == null) return;

        double finalHealth = player.getHealth() - e.getFinalDamage();

        if (finalHealth <= 0) {
            e.setCancelled(true);
            arenaManager.leaveArena(playerId, true, session.getArenaData());
        }
    }

}
