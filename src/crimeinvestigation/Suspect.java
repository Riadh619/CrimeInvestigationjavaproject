
package crimeinvestigation;

import java.io.Serializable;

public class Suspect implements Serializable {
    private String fullName;
    private int age;
    private String physicalDescription;
    private String criminalRecordHistory;
    private String relationToVictim;
    private String behavioralNotes;
    private String alibiStatement;
    private String alibiVerificationStatus;
    private String alibiWitnesses;
    private String timeAndLocationEvidence;
    private int caseID;

    public Suspect(String fullName, int age, String physicalDescription, String criminalRecordHistory, String relationToVictim, String behavioralNotes, String alibiStatement, String alibiVerificationStatus, String alibiWitnesses, String timeAndLocationEvidence, int caseID) {
        this.fullName = fullName;
        this.age = age;
        this.physicalDescription = physicalDescription;
        this.criminalRecordHistory = criminalRecordHistory;
        this.relationToVictim = relationToVictim;
        this.behavioralNotes = behavioralNotes;
        this.alibiStatement = alibiStatement;
        this.alibiVerificationStatus = alibiVerificationStatus;
        this.alibiWitnesses = alibiWitnesses;
        this.timeAndLocationEvidence = timeAndLocationEvidence;
        this.caseID = caseID;
    }

    // Getters and setters for all fields
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getPhysicalDescription() { return physicalDescription; }
    public void setPhysicalDescription(String physicalDescription) { this.physicalDescription = physicalDescription; }
    public String getCriminalRecordHistory() { return criminalRecordHistory; }
    public void setCriminalRecordHistory(String criminalRecordHistory) { this.criminalRecordHistory = criminalRecordHistory; }
    public String getRelationToVictim() { return relationToVictim; }
    public void setRelationToVictim(String relationToVictim) { this.relationToVictim = relationToVictim; }
    public String getBehavioralNotes() { return behavioralNotes; }
    public void setBehavioralNotes(String behavioralNotes) { this.behavioralNotes = behavioralNotes; }
    public String getAlibiStatement() { return alibiStatement; }
    public void setAlibiStatement(String alibiStatement) { this.alibiStatement = alibiStatement; }
    public String getAlibiVerificationStatus() { return alibiVerificationStatus; }
    public void setAlibiVerificationStatus(String alibiVerificationStatus) { this.alibiVerificationStatus = alibiVerificationStatus; }
    public String getAlibiWitnesses() { return alibiWitnesses; }
    public void setAlibiWitnesses(String alibiWitnesses) { this.alibiWitnesses = alibiWitnesses; }
    public String getTimeAndLocationEvidence() { return timeAndLocationEvidence; }
    public void setTimeAndLocationEvidence(String timeAndLocationEvidence) { this.timeAndLocationEvidence = timeAndLocationEvidence; }
    public int getCaseID() {
        return caseID;
    }

    public void setCaseID(int caseID) {
        this.caseID = caseID;
    }
}
