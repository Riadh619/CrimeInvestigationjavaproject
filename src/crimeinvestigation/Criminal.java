
package crimeinvestigation;

import java.io.Serializable;

public class Criminal implements Serializable {
    private String name;
    private String prisonName;
    private String location;
    private int caseID;
    private String punishmentDuration;

    public Criminal(String name, String prisonName, String location, int caseID, String punishmentDuration) {
        this.name = name;
        this.prisonName = prisonName;
        this.location = location;
        this.caseID = caseID;
        this.punishmentDuration = punishmentDuration;
    }

    public String getName() {
        return name;
    }

    public String getPrisonName() {
        return prisonName;
    }

    public String getLocation() {
        return location;
    }

    public int getCaseID() {
        return caseID;
    }

    public String getPunishmentDuration() {
        return punishmentDuration;
    }
}

