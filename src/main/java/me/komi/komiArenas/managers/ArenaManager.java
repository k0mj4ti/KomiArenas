package me.komi.komiArenas.managers;

import me.komi.komiArenas.data.ArenaData;
import me.komi.komiArenas.data.ArenaType;
import me.komi.komiArenas.data.PlayerData;
import me.komi.komiArenas.data.PlayerSession;
import me.komi.komiArenas.items.AllItems;
import me.komi.komiArenas.messages.Messages;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Bukkit;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import java.lang.foreign.Arena;
import java.util.HashMap;
import java.util.UUID;

import static me.komi.komiArenas.managers.ConfigManager.allPlayers;

public class ArenaManager {

    private AllItems allItems;
    private HashMap<UUID, SavedInventory> savedInventorys = new HashMap<>();
    private HashMap<UUID, PlayerSession> sessionPlayers = new HashMap<>();

    public ArenaManager(AllItems allItems){
        this.allItems = allItems;
    }

    public void joinArena(UUID uuid, ArenaType arenaType, ArenaData arenaData){

        if (sessionPlayers.containsKey(uuid)) return;

        Player player = Bukkit.getPlayer(uuid);
        sessionPlayers.put(player.getUniqueId(), new PlayerSession(arenaData));
        PlayerInventory inventory = player.getInventory();
        savedInventorys.put(player.getUniqueId(), new SavedInventory(inventory.getContents(), inventory.getArmorContents(), inventory.getItemInMainHand()));
        inventory.clear();

        if (arenaType.equals(ArenaType.PVP)){
            inventory.addItem(allItems.defaultSword, allItems.defaultBow, allItems.defaultCrossBow);
            inventory.setItem(8, allItems.arrow);
            inventory.setItemInOffHand(allItems.shield);
            inventory.setHelmet(allItems.defaultHelmet);
            inventory.setChestplate(allItems.defaultChestPlate);
            inventory.setLeggings(allItems.defaultLeggings);
            inventory.setBoots(allItems.defaultBoots);
            inventory.setHeldItemSlot(0);
        }else if (arenaType.equals(ArenaType.WINDFIGHT)){
            inventory.addItem(allItems.windCharge);
            inventory.setHeldItemSlot(0);
        }

        double maxHealth = player.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
        player.setHealth(maxHealth);
        player.setFoodLevel(20);
        player.setSaturation(10);
    }
    public void leaveArena(UUID uuid, boolean death, ArenaData arenaData){
        if (!sessionPlayers.containsKey(uuid)) return;
        PlayerSession session = sessionPlayers.get(uuid);
        if (session.isInCombat()){
            return;
        }

        Player player = Bukkit.getPlayer(uuid);
        PlayerData playerData = allPlayers.get(uuid);

        if (playerData != null){
            playerData.addKills(session.getSessionKills());
            playerData.addAssists(session.getSessionKills());
            if (death){
                playerData.addDeath();
                player.teleport(arenaData.getRespawnPoint());
            }
        }

        sessionPlayers.remove(uuid);

        SavedInventory savedInventory = savedInventorys.get(player.getUniqueId());
        player.getInventory().clear();
        player.getInventory().setContents(savedInventory.contents);
        player.getInventory().setArmorContents(savedInventory.armor);
        player.getInventory().setItemInOffHand(savedInventory.offHand);

        if (player.isOnline()){
            double maxHealth = player.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
            player.setHealth(maxHealth);
            player.setFoodLevel(20);
            player.setSaturation(10);
        }
    }
    public void putInCombat(UUID uuid){
        if (!sessionPlayers.containsKey(uuid)) return;
        PlayerSession session = sessionPlayers.get(uuid);
        session.setInCombat(true);
    }
    public void removeFromCombat(UUID uuid){
        if (!sessionPlayers.containsKey(uuid)) return;
        PlayerSession session = sessionPlayers.get(uuid);
        session.setInCombat(true);
    }
    public void addKill(UUID uuid, boolean assist){
        if (!sessionPlayers.containsKey(uuid)) return;
        PlayerSession session = sessionPlayers.get(uuid);
        removeFromCombat(uuid);
        Player player = Bukkit.getPlayer(uuid);
        if (assist){
            session.addSessionAssist();
        }else{
            session.addSessionKills();
            player.getInventory().addItem(allItems.goldenApple);
            player.getInventory().addItem(allItems.arrow);
        }
        double maxHealth = player.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
        player.setHealth(maxHealth);
        player.setFoodLevel(20);
        player.setSaturation(10);

        switch (session.getSessionKills()){
            case 2:
                player.getInventory().setChestplate(allItems.upgradedChestPlate);
                break;
            case 4:
                player.getInventory().setChestplate(allItems.upgradedChestPlate);
                Bukkit.broadcast(Component.text("§6STREAK §f" + player.getName() + " §eis on a §f" + session.getSessionKills() + " §e kill streak."));
                break;
            case 8:
                player.getInventory().setChestplate(allItems.upgradedChestPlate);
                Bukkit.broadcast(Component.text("§6STREAK §f" + player.getName() + " §eis on a §f" + session.getSessionKills() + " §e kill streak."));
                break;
            case 14:
                player.getInventory().setChestplate(allItems.upgradedChestPlate);
                Bukkit.broadcast(Component.text("§6STREAK §f" + player.getName() + " §eis on a §f" + session.getSessionKills() + " §e kill streak."));
                break;

        }
    }
    class SavedInventory {
        ItemStack[] contents;
        ItemStack[] armor;
        ItemStack offHand;
        public SavedInventory(ItemStack[] contents, ItemStack[] armor, ItemStack offHand){
            this.contents = contents;
            this.armor = armor;
            this.offHand = offHand;
        }
    }
    public PlayerSession getSession(UUID uuid){
        return sessionPlayers.get(uuid);
    }
}

