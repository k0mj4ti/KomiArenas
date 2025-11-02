package me.komi.komiArenas.commands;

import me.komi.komiArenas.data.ArenaData;
import me.komi.komiArenas.data.ArenaType;
import me.komi.komiArenas.managers.ConfigManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static me.komi.komiArenas.managers.ConfigManager.allArenas;
import static me.komi.komiArenas.messages.Messages.*;

public class komiarena implements CommandExecutor, TabCompleter {
    private ConfigManager arenaManager;
    public komiarena(ConfigManager arenaManager){
        this.arenaManager = arenaManager;
    }

    private ArenaData arenaData = new ArenaData(null, null, null, null, null, null);
    private final List<String> arenaTypes = Arrays.asList("PVP", "WINDFIGHT");
    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if (commandSender instanceof Player player){
            switch (args[0]){
                case "setup":
                    switch (args[1]){
                        case "setname":
                            if (args[2].isEmpty()){
                                player.sendMessage(NO_NAME_PROVIDED);
                            }
                            if (allArenas.containsKey(arenaData.getName())){
                                player.sendMessage(ARENA_ALREADY_EXISTS);
                            }
                            arenaData.setName(args[2]);
                            player.sendMessage(NAME_SET);
                            break;
                        case "pos1":
                            arenaData.setPos1(player.getLocation());
                            player.sendMessage(POS1_SET);
                            break;
                        case "pos2":
                            arenaData.setPos2(player.getLocation());
                            player.sendMessage(POS2_SET);
                            break;
                        case "respawnpoint":
                            arenaData.setRespawnPoint(player.getLocation());
                            player.sendMessage(RESPAWNPOINT_SET);
                            break;
                        case "voidteleport":
                            if (args[2].isEmpty()){
                                player.sendMessage(NO_VALUE_PROVIDED);
                            }
                            Integer value = null;
                            try {
                                value = Integer.parseInt(args[2]);
                            } catch (NumberFormatException e) {

                            }
                            if (value == null) {
                                player.sendMessage(INVALID_VALUE);
                            } else {
                                arenaData.setVoidTeleport(value);
                                player.sendMessage(VOIDTP_SET);
                            }

                            break;
                        case "arenatype":
                            if (args[2].isEmpty()){
                                player.sendMessage(NO_TYPE_PROVIDED);
                            }
                            if (args[2].equalsIgnoreCase("PVP") || args[2].equalsIgnoreCase("WINDFIGHT")){
                                ArenaType type = ArenaType.valueOf(args[2].toUpperCase());
                                arenaData.setArenaType(type);
                                player.sendMessage(ARENATYPE_SET);
                            }else{
                                player.sendMessage(INVALID_TYPE);
                            }
                            break;
                        case "create":
                            if (arenaData.getName() == null){
                                player.sendMessage(PROVIDE_NAME);
                            }
                            if (arenaData.getPos1() == null){
                                player.sendMessage(PROVIDE_POS1);
                            }
                            if (arenaData.getPos2() == null){
                                player.sendMessage(PROVIDE_POS2);
                            }
                            if (arenaData.getRespawnPoint() == null){
                                player.sendMessage(PROVIDE_RESPAWN);
                            }
                            if (arenaData.getVoidTeleport() == null){
                                player.sendMessage(PROVIDE_VOIDTP);
                            }
                            if (arenaData.getArenaType() == null){
                                player.sendMessage(PROVIDE_ARENATYPE);
                            }
                            if (allArenas.containsKey(arenaData.getName())){
                                player.sendMessage(ARENA_ALREADY_EXISTS);
                            }
                            arenaManager.createNewArena(arenaData);
                            arenaData = new ArenaData(null, null, null, null, null, null);
                            player.sendMessage(ARENA_CREATED);
                            break;
                    }
                    break;

                case "info":
                    if (allArenas.isEmpty()) {
                        player.sendMessage("&cNo arenas available!");
                        return true;
                    }

                    player.sendMessage("&6--- Arenas ---");

                    for (String arenaName : allArenas.keySet()) {
                        TextComponent arenaLine = new TextComponent(arenaName + " ");
                        arenaLine.setColor(net.md_5.bungee.api.ChatColor.GOLD);

                        TextComponent tpButton = new TextComponent("[TP]");
                        tpButton.setColor(net.md_5.bungee.api.ChatColor.GREEN);
                        tpButton.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/komiarena tp " + arenaName));

                        arenaLine.addExtra(tpButton);
                        player.spigot().sendMessage(arenaLine);
                    }
                    break;
                case "tp":
                    if (args[1].isEmpty()){
                        player.sendMessage(NO_NAME_PROVIDED);
                    }
                    ArenaData arena = arenaManager.getArenaByName(args[1]);
                    if (arena == null){
                        player.sendMessage(ARENA_DOESNT_EXISTS);
                    }
                    player.teleport(arena.getRespawnPoint());
                    player.sendMessage(TELEPORTED_TO_ARENA);
                    break;
            }
        }
        return true;
    }
    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender,
                                                @NotNull Command command,
                                                @NotNull String alias,
                                                @NotNull String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1){
            completions.addAll(Arrays.asList("setup", "info", "tp"));
        }

        if (args.length == 2 && args[0].equalsIgnoreCase("setup")) {
            completions.addAll(Arrays.asList("setname", "pos1", "pos2", "respawnpoint", "voidteleport", "arenatype", "create"));
        }

        if (args.length == 3 && args[1].equalsIgnoreCase("arenatype")) {
            String partial = args[2].toUpperCase();
            for (String type : arenaTypes) {
                if (type.startsWith(partial)) completions.add(type);
            }
        }

        return completions;
    }
}
