package me.komi.komiArenas.data;

public class PlayerSession {
    private Integer sessionKills;
    private Integer sessionAssist;
    private boolean inCombat;
    private ArenaData arenaData;

    public PlayerSession(ArenaData arenaData){
        this.sessionKills = 0;
        this.sessionAssist = 0;
        this.inCombat = false;
        this.arenaData = arenaData;
    }
    public PlayerSession(Integer sessionKills, Integer sessionAssist, boolean inCombat, ArenaData arenaData){
        this.sessionKills = sessionKills;
        this.sessionAssist = sessionAssist;
        this.inCombat = inCombat;
        this.arenaData = arenaData;
    }

    public Integer getSessionKills() {
        return sessionKills;
    }
    public Integer addSessionKills() {
        return sessionKills++;
    }
    public void setSessionKills(Integer sessionKills) {
        this.sessionKills = sessionKills;
    }

    public Integer getSessionAssist() {
        return sessionAssist;
    }
    public Integer addSessionAssist() {
        return sessionAssist++;
    }

    public void setSessionAssist(Integer sessionAssist) {
        this.sessionAssist = sessionAssist;
    }

    public boolean isInCombat() {
        return inCombat;
    }

    public void setInCombat(boolean inCombat) {
        this.inCombat = inCombat;
    }

    public ArenaData getArenaData() {
        return arenaData;
    }

    public void setArenaData(ArenaData arenaData) {
        this.arenaData = arenaData;
    }
}
