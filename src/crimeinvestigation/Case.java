/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crimeinvestigation;

import java.io.Serializable;

public class Case implements Serializable {
    private int caseID;
    private String caseType;
    private String location;
    private int time;
    private String incident;
    private String status;
    private int userNID;

    public Case(int caseID, String caseType, String location, int time, String incident, String status, int userNID) {
        this.caseID = caseID;
        this.caseType = caseType;
        this.location = location;
        this.time = time;
        this.incident = incident;
        this.status = status;
        this.userNID = userNID;
    }

    public int getCaseID() {
        return caseID;
    }

    public String getCaseType() {
        return caseType;
    }

    public String getLocation() {
        return location;
    }

    public int getTime() {
        return time;
    }

    public String getIncident() {
        return incident;
    }

    public String getStatus() {
        return status;
    }

    public int getUserNID() {
        return userNID;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}