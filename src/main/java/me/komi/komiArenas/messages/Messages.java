package me.komi.komiArenas.messages;

public class Messages {
    public static final String PREFIX = "§6[KomiArena] §r";

    // Name
    public static final String NO_NAME_PROVIDED = PREFIX + "§cYou must provide a name!";
    public static final String NAME_SET = PREFIX + "§aArena name set successfully!";
    public static final String ARENA_ALREADY_EXISTS = PREFIX + "§cAn arena with this name already exists!";

    // Positions
    public static final String POS1_SET = PREFIX + "§aPosition 1 set!";
    public static final String POS2_SET = PREFIX + "§aPosition 2 set!";
    public static final String RESPAWNPOINT_SET = PREFIX + "§aRespawn point set!";

    // Void teleport
    public static final String NO_VALUE_PROVIDED = PREFIX + "§cYou must provide a value!";
    public static final String INVALID_VALUE = PREFIX + "§cThe value you provided is invalid!";
    public static final String VOIDTP_SET = PREFIX + "§aVoid teleport set successfully!";

    // Arena type
    public static final String NO_TYPE_PROVIDED = PREFIX + "§cYou must provide an arena type!";
    public static final String INVALID_TYPE = PREFIX + "§cInvalid arena type!";
    public static final String ARENATYPE_SET = PREFIX + "§aArena type set successfully!";

    // PROVIDE messages with instructions
    public static final String PROVIDE_NAME = PREFIX + "§cYou must provide a name! Use /komiarena setup setname <name> to set it.";
    public static final String PROVIDE_POS1 = PREFIX + "§cPosition 1 is not set! Use /komiarena setup pos1 to set it.";
    public static final String PROVIDE_POS2 = PREFIX + "§cPosition 2 is not set! Use /komiarena setup pos2 to set it.";
    public static final String PROVIDE_RESPAWN = PREFIX + "§cRespawn point is not set! Use /komiarena setup respawnpoint to set it.";
    public static final String PROVIDE_VOIDTP = PREFIX + "§cVoid teleport is not set! Use /komiarena setup voidteleport <value> to set it.";
    public static final String PROVIDE_ARENATYPE = PREFIX + "§cArena type is not set! Use /komiarena setup arenatype <type> to set it.";

    public static final String ARENA_DOESNT_EXISTS = PREFIX + "§cArena with this name doesn't exists.";
    public static final String TELEPORTED_TO_ARENA = PREFIX + "§aTeleported you to the selected arena.";

    public static final String ARENA_CREATED = PREFIX + "§aArena created successfully!";
}
