package me.komi.komiArenas.data;

public class PlayerSession {
    private Integer sessionKills;
    private Integer sessionAssist;
    private boolean inCombat;
    public PlayerSession(){
        this.sessionKills = 0;
        this.sessionAssist = 0;
        this.inCombat = false;
    }
    public PlayerSession(Integer sessionKills, Integer sessionAssist, boolean inCombat){
        this.sessionKills = sessionKills;
        this.sessionAssist = sessionAssist;
        this.inCombat = inCombat;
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
}
