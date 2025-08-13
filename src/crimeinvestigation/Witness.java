
package crimeinvestigation;


import java.io.Serializable;

public class Witness implements Serializable {
    private String name;
    private String statement;
    private int reliabilityScore;
    private int caseID;

    public Witness(String name, String statement, int reliabilityScore, int caseID) {
        this.name = name;
        this.statement = statement;
        this.reliabilityScore = reliabilityScore;
        this.caseID = caseID;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getStatement() { return statement; }
    public void setStatement(String statement) { this.statement = statement; }
    public int getReliabilityScore() { return reliabilityScore; }
    public void setReliabilityScore(int reliabilityScore) { this.reliabilityScore = reliabilityScore; }
    public int getCaseID() {
        return caseID;
    }

    public void setCaseID(int caseID) {
        this.caseID = caseID;
    }
}

