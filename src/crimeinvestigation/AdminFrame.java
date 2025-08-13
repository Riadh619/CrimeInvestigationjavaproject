
package crimeinvestigation;

import javax.swing.*;
import java.awt.*;
import java.util.Optional;

public class AdminFrame extends JFrame {

    public AdminFrame() {
        setTitle("Admin Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Add User Panel
        JPanel addUserPanel = new JPanel(new GridLayout(5, 2));
        JTextField nidField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField dobField = new JTextField();
        JTextField addressField = new JTextField();
        JButton addUserButton = new JButton("Add User");

        addUserPanel.add(new JLabel("NID:"));
        addUserPanel.add(nidField);
        addUserPanel.add(new JLabel("Name:"));
        addUserPanel.add(nameField);
        addUserPanel.add(new JLabel("DOB (YYYYMMDD):"));
        addUserPanel.add(dobField);
        addUserPanel.add(new JLabel("Address:"));
        addUserPanel.add(addressField);
        addUserPanel.add(new JLabel());
        addUserPanel.add(addUserButton);

        addUserButton.addActionListener(e -> {
            try {
                int nid = Integer.parseInt(nidField.getText());
                String name = nameField.getText();
                int dob = Integer.parseInt(dobField.getText());
                String address = addressField.getText();

                if (String.valueOf(nid).length() != 10) {
                    JOptionPane.showMessageDialog(this, "NID must be 10 digits.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                CrimeInvestigationSystem.addUser(new User(nid, name, dob, address));
                JOptionPane.showMessageDialog(this, "User added successfully.");
                nidField.setText("");
                nameField.setText("");
                dobField.setText("");
                addressField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        tabbedPane.addTab("Add User", addUserPanel);

        // Add Case Panel
        JPanel addCasePanel = new JPanel(new GridLayout(6, 2));
        JTextField caseTypeField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField timeField = new JTextField();
        JTextField incidentField = new JTextField();
        JTextField userNidField = new JTextField();
        JButton addCaseButton = new JButton("Add Case");

        addCasePanel.add(new JLabel("Case Type:"));
        addCasePanel.add(caseTypeField);
        addCasePanel.add(new JLabel("Location:"));
        addCasePanel.add(locationField);
        addCasePanel.add(new JLabel("Time (as integer):"));
        addCasePanel.add(timeField);
        addCasePanel.add(new JLabel("Incident:"));
        addCasePanel.add(incidentField);
        addCasePanel.add(new JLabel("User NID:"));
        addCasePanel.add(userNidField);
        addCasePanel.add(new JLabel());
        addCasePanel.add(addCaseButton);

        addCaseButton.addActionListener(e -> {
            try {
                String caseType = caseTypeField.getText();
                String location = locationField.getText();
                int time = Integer.parseInt(timeField.getText());
                String incident = incidentField.getText();
                int userNid = Integer.parseInt(userNidField.getText());

                Optional<User> userOpt = CrimeInvestigationSystem.getUsers().stream().filter(u -> u.getNid() == userNid).findFirst();
                if (userOpt.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "User with NID " + userNid + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int caseID = 10000 + CrimeInvestigationSystem.getCases().size();
                Case newCase = new Case(caseID, caseType, location, time, incident, "Open", userNid);
                CrimeInvestigationSystem.addCase(newCase);
                JOptionPane.showMessageDialog(this, "Case added successfully. Case ID: " + caseID);

                caseTypeField.setText("");
                locationField.setText("");
                timeField.setText("");
                incidentField.setText("");
                userNidField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        tabbedPane.addTab("Add Case", addCasePanel);

        // View All Cases Panel
        JPanel viewAllCasesPanel = new JPanel(new BorderLayout());
        String[] caseColumns = {"Case ID", "Type", "Location", "Time", "Incident", "Status", "User NID"};
        Object[][] caseData = CrimeInvestigationSystem.getCases().stream()
                .map(c -> new Object[]{c.getCaseID(), c.getCaseType(), c.getLocation(), c.getTime(), c.getIncident(), c.getStatus(), c.getUserNID()})
                .toArray(Object[][]::new);

        JTable caseTable = new JTable(caseData, caseColumns);
        JScrollPane caseScrollPane = new JScrollPane(caseTable);
        viewAllCasesPanel.add(caseScrollPane, BorderLayout.CENTER);

        JButton refreshCasesButton = new JButton("Refresh");
        refreshCasesButton.addActionListener(e -> {
            Object[][] newData = CrimeInvestigationSystem.getCases().stream()
                    .map(c -> new Object[]{c.getCaseID(), c.getCaseType(), c.getLocation(), c.getTime(), c.getIncident(), c.getStatus(), c.getUserNID()})
                    .toArray(Object[][]::new);
            caseTable.setModel(new javax.swing.table.DefaultTableModel(newData, caseColumns));
        });
        viewAllCasesPanel.add(refreshCasesButton, BorderLayout.SOUTH);

        tabbedPane.addTab("View All Cases", viewAllCasesPanel);

        // Update Case Status Panel
        JPanel updateCaseStatusPanel = new JPanel(new GridLayout(3, 2));
        JTextField caseIdField = new JTextField();
        JTextField newStatusField = new JTextField();
        JButton updateStatusButton = new JButton("Update Status");

        updateCaseStatusPanel.add(new JLabel("Case ID:"));
        updateCaseStatusPanel.add(caseIdField);
        updateCaseStatusPanel.add(new JLabel("New Status:"));
        updateCaseStatusPanel.add(newStatusField);
        updateCaseStatusPanel.add(new JLabel());
        updateCaseStatusPanel.add(updateStatusButton);

        updateStatusButton.addActionListener(e -> {
            try {
                int caseId = Integer.parseInt(caseIdField.getText());
                String newStatus = newStatusField.getText();

                Optional<Case> caseOpt = CrimeInvestigationSystem.getCases().stream().filter(c -> c.getCaseID() == caseId).findFirst();

                if (caseOpt.isPresent()) {
                    caseOpt.get().setStatus(newStatus);
                    CrimeInvestigationSystem.saveCasesToFile();
                    JOptionPane.showMessageDialog(this, "Case status updated successfully.");
                    caseIdField.setText("");
                    newStatusField.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Case with ID " + caseId + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Case ID format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        tabbedPane.addTab("Update Case Status", updateCaseStatusPanel);

        // Add Criminal Panel
        JPanel addCriminalPanel = new JPanel(new GridLayout(6, 2));
        JTextField criminalNameField = new JTextField();
        JTextField prisonNameField = new JTextField();
        JTextField criminalLocationField = new JTextField();
        JTextField criminalCaseIdField = new JTextField();
        JTextField punishmentDurationField = new JTextField();
        JButton addCriminalButton = new JButton("Add Criminal");

        addCriminalPanel.add(new JLabel("Name:"));
        addCriminalPanel.add(criminalNameField);
        addCriminalPanel.add(new JLabel("Prison Name:"));
        addCriminalPanel.add(prisonNameField);
        addCriminalPanel.add(new JLabel("Location:"));
        addCriminalPanel.add(criminalLocationField);
        addCriminalPanel.add(new JLabel("Case ID:"));
        addCriminalPanel.add(criminalCaseIdField);
        addCriminalPanel.add(new JLabel("Punishment Duration:"));
        addCriminalPanel.add(punishmentDurationField);
        addCriminalPanel.add(new JLabel());
        addCriminalPanel.add(addCriminalButton);

        addCriminalButton.addActionListener(e -> {
            try {
                String name = criminalNameField.getText();
                String prisonName = prisonNameField.getText();
                String location = criminalLocationField.getText();
                int caseId = Integer.parseInt(criminalCaseIdField.getText());
                String punishmentDuration = punishmentDurationField.getText();

                CrimeInvestigationSystem.addCriminal(new Criminal(name, prisonName, location, caseId, punishmentDuration));
                JOptionPane.showMessageDialog(this, "Criminal added successfully.");

                criminalNameField.setText("");
                prisonNameField.setText("");
                criminalLocationField.setText("");
                criminalCaseIdField.setText("");
                punishmentDurationField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Case ID format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        tabbedPane.addTab("Add Criminal", addCriminalPanel);

        // View Criminals Panel
        JPanel viewCriminalsPanel = new JPanel(new BorderLayout());
        String[] criminalColumns = {"Name", "Prison Name", "Location", "Case ID", "Punishment Duration"};
        Object[][] criminalData = CrimeInvestigationSystem.getCriminals().stream()
                .map(c -> new Object[]{c.getName(), c.getPrisonName(), c.getLocation(), c.getCaseID(), c.getPunishmentDuration()})
                .toArray(Object[][]::new);

        JTable criminalTable = new JTable(criminalData, criminalColumns);
        JScrollPane criminalScrollPane = new JScrollPane(criminalTable);
        viewCriminalsPanel.add(criminalScrollPane, BorderLayout.CENTER);

        JButton refreshCriminalsButton = new JButton("Refresh");
        refreshCriminalsButton.addActionListener(e -> {
            Object[][] newData = CrimeInvestigationSystem.getCriminals().stream()
                    .map(c -> new Object[]{c.getName(), c.getPrisonName(), c.getLocation(), c.getCaseID(), c.getPunishmentDuration()})
                    .toArray(Object[][]::new);
            criminalTable.setModel(new javax.swing.table.DefaultTableModel(newData, criminalColumns));
        });
        viewCriminalsPanel.add(refreshCriminalsButton, BorderLayout.SOUTH);

        tabbedPane.addTab("View Criminals", viewCriminalsPanel);

        // Add Suspect Panel
        JPanel addSuspectPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        addSuspectPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JTextField suspectNameField = new JTextField();
        JTextField suspectAgeField = new JTextField();
        JTextField suspectPhysicalDescriptionField = new JTextField();
        JTextField suspectCriminalRecordField = new JTextField();
        JTextField suspectRelationToVictimField = new JTextField();
        JTextField suspectBehavioralNotesField = new JTextField();
        JTextField suspectAlibiStatementField = new JTextField();
        JTextField suspectAlibiVerificationField = new JTextField();
        JTextField suspectAlibiWitnessesField = new JTextField();
        JTextField suspectTimeAndLocationEvidenceField = new JTextField();
        JTextField suspectCaseIdField = new JTextField();
        JButton addSuspectButton = new JButton("Add Suspect");

        addSuspectPanel.add(new JLabel("Full Name:"));
        addSuspectPanel.add(suspectNameField);
        addSuspectPanel.add(new JLabel("Age:"));
        addSuspectPanel.add(suspectAgeField);
        addSuspectPanel.add(new JLabel("Physical Description:"));
        addSuspectPanel.add(suspectPhysicalDescriptionField);
        addSuspectPanel.add(new JLabel("Criminal Record History:"));
        addSuspectPanel.add(suspectCriminalRecordField);
        addSuspectPanel.add(new JLabel("Relation to Victim:"));
        addSuspectPanel.add(suspectRelationToVictimField);
        addSuspectPanel.add(new JLabel("Behavioral Notes:"));
        addSuspectPanel.add(suspectBehavioralNotesField);
        addSuspectPanel.add(new JLabel("Alibi Statement:"));
        addSuspectPanel.add(suspectAlibiStatementField);
        addSuspectPanel.add(new JLabel("Alibi Verification Status:"));
        addSuspectPanel.add(suspectAlibiVerificationField);
        addSuspectPanel.add(new JLabel("Alibi Witnesses:"));
        addSuspectPanel.add(suspectAlibiWitnessesField);
        addSuspectPanel.add(new JLabel("Time & Location Evidence:"));
        addSuspectPanel.add(suspectTimeAndLocationEvidenceField);
        addSuspectPanel.add(new JLabel("Case ID:"));
        addSuspectPanel.add(suspectCaseIdField);
        addSuspectPanel.add(new JLabel());
        addSuspectPanel.add(addSuspectButton);

        addSuspectButton.addActionListener(e -> {
            try {
                String fullName = suspectNameField.getText();
                int age = Integer.parseInt(suspectAgeField.getText());
                String physicalDescription = suspectPhysicalDescriptionField.getText();
                String criminalRecord = suspectCriminalRecordField.getText();
                String relationToVictim = suspectRelationToVictimField.getText();
                String behavioralNotes = suspectBehavioralNotesField.getText();
                String alibiStatement = suspectAlibiStatementField.getText();
                String alibiVerification = suspectAlibiVerificationField.getText();
                String alibiWitnesses = suspectAlibiWitnessesField.getText();
                String timeAndLocationEvidence = suspectTimeAndLocationEvidenceField.getText();
                int caseId = Integer.parseInt(suspectCaseIdField.getText());

                CrimeInvestigationSystem.addSuspect(new Suspect(fullName, age, physicalDescription, criminalRecord, relationToVictim, behavioralNotes, alibiStatement, alibiVerification, alibiWitnesses, timeAndLocationEvidence, caseId));
                JOptionPane.showMessageDialog(this, "Suspect added successfully.");

                // Clear fields
                suspectNameField.setText("");
                suspectAgeField.setText("");
                suspectPhysicalDescriptionField.setText("");
                suspectCriminalRecordField.setText("");
                suspectRelationToVictimField.setText("");
                suspectBehavioralNotesField.setText("");
                suspectAlibiStatementField.setText("");
                suspectAlibiVerificationField.setText("");
                suspectAlibiWitnessesField.setText("");
                suspectTimeAndLocationEvidenceField.setText("");
                suspectCaseIdField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        tabbedPane.addTab("Add Suspect", addSuspectPanel);

        // View Suspects Panel
        JPanel viewSuspectsPanel = new JPanel(new BorderLayout());
        String[] suspectColumns = {"Name", "Age", "Relation to Victim", "Case ID"};
        Object[][] suspectData = CrimeInvestigationSystem.getSuspects().stream()
                .map(s -> new Object[]{s.getFullName(), s.getAge(), s.getRelationToVictim(), s.getCaseID()})
                .toArray(Object[][]::new);

        JTable suspectTable = new JTable(suspectData, suspectColumns);
        JScrollPane suspectScrollPane = new JScrollPane(suspectTable);
        viewSuspectsPanel.add(suspectScrollPane, BorderLayout.CENTER);

        JButton refreshSuspectsButton = new JButton("Refresh");
        refreshSuspectsButton.addActionListener(e -> {
            Object[][] newData = CrimeInvestigationSystem.getSuspects().stream()
                    .map(s -> new Object[]{s.getFullName(), s.getAge(), s.getRelationToVictim(), s.getCaseID()})
                    .toArray(Object[][]::new);
            suspectTable.setModel(new javax.swing.table.DefaultTableModel(newData, suspectColumns));
        });
        viewSuspectsPanel.add(refreshSuspectsButton, BorderLayout.SOUTH);

        tabbedPane.addTab("View Suspects", viewSuspectsPanel);

        // Add Witness Panel
        JPanel addWitnessPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        addWitnessPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JTextField witnessNameField = new JTextField();
        JTextField witnessStatementField = new JTextField();
        JTextField witnessReliabilityField = new JTextField();
        JTextField witnessCaseIdField = new JTextField();
        JButton addWitnessButton = new JButton("Add Witness");

        addWitnessPanel.add(new JLabel("Name:"));
        addWitnessPanel.add(witnessNameField);
        addWitnessPanel.add(new JLabel("Statement:"));
        addWitnessPanel.add(witnessStatementField);
        addWitnessPanel.add(new JLabel("Reliability Score:"));
        addWitnessPanel.add(witnessReliabilityField);
        addWitnessPanel.add(new JLabel("Case ID:"));
        addWitnessPanel.add(witnessCaseIdField);
        addWitnessPanel.add(new JLabel());
        addWitnessPanel.add(addWitnessButton);

        addWitnessButton.addActionListener(e -> {
            try {
                String name = witnessNameField.getText();
                String statement = witnessStatementField.getText();
                int reliability = Integer.parseInt(witnessReliabilityField.getText());
                int caseId = Integer.parseInt(witnessCaseIdField.getText());

                CrimeInvestigationSystem.addWitness(new Witness(name, statement, reliability, caseId));
                JOptionPane.showMessageDialog(this, "Witness added successfully.");

                witnessNameField.setText("");
                witnessStatementField.setText("");
                witnessReliabilityField.setText("");
                witnessCaseIdField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        tabbedPane.addTab("Add Witness", addWitnessPanel);

        // View Witnesses Panel
        JPanel viewWitnessesPanel = new JPanel(new BorderLayout());
        String[] witnessColumns = {"Name", "Reliability", "Case ID"};
        Object[][] witnessData = CrimeInvestigationSystem.getWitnesses().stream()
                .map(w -> new Object[]{w.getName(), w.getReliabilityScore(), w.getCaseID()})
                .toArray(Object[][]::new);

        JTable witnessTable = new JTable(witnessData, witnessColumns);
        JScrollPane witnessScrollPane = new JScrollPane(witnessTable);
        viewWitnessesPanel.add(witnessScrollPane, BorderLayout.CENTER);

        JButton refreshWitnessesButton = new JButton("Refresh");
        refreshWitnessesButton.addActionListener(e -> {
            Object[][] newData = CrimeInvestigationSystem.getWitnesses().stream()
                    .map(w -> new Object[]{w.getName(), w.getReliabilityScore(), w.getCaseID()})
                    .toArray(Object[][]::new);
            witnessTable.setModel(new javax.swing.table.DefaultTableModel(newData, witnessColumns));
        });
        viewWitnessesPanel.add(refreshWitnessesButton, BorderLayout.SOUTH);

        tabbedPane.addTab("View Witnesses", viewWitnessesPanel);

        // Generate Report Button
        JButton generateReportButton = new JButton("Generate Investigation Summary");
        generateReportButton.addActionListener(e -> {
            String caseIdStr = JOptionPane.showInputDialog(this, "Enter Case ID to generate report:");
            if (caseIdStr != null) {
                try {
                    int caseId = Integer.parseInt(caseIdStr);
                    Optional<Case> caseOpt = CrimeInvestigationSystem.getCases().stream().filter(c -> c.getCaseID() == caseId).findFirst();
                    if (caseOpt.isPresent()) {
                        Case selectedCase = caseOpt.get();
                        StringBuilder report = new StringBuilder();
                        report.append("Investigation Summary for Case ID: ").append(selectedCase.getCaseID()).append("\n");
                        report.append("========================================\n");
                        report.append("Case Type: ").append(selectedCase.getCaseType()).append("\n");
                        report.append("Location: ").append(selectedCase.getLocation()).append("\n");
                        report.append("Time: ").append(selectedCase.getTime()).append("\n");
                        report.append("Incident: ").append(selectedCase.getIncident()).append("\n");
                        report.append("Status: ").append(selectedCase.getStatus()).append("\n");
                        report.append("\n--- Suspects ---\n");
                        CrimeInvestigationSystem.getSuspects().stream().filter(s -> s.getCaseID() == caseId).forEach(s -> {
                            report.append("Full Name: ").append(s.getFullName()).append("\n");
                            report.append("Age: ").append(s.getAge()).append("\n");
                            report.append("Relation to Victim: ").append(s.getRelationToVictim()).append("\n");
                            report.append("Alibi: ").append(s.getAlibiStatement()).append(" (").append(s.getAlibiVerificationStatus()).append(")").append("\n");
                            report.append("--------------------").append("\n");
                        });
                        report.append("\n--- Witnesses ---\n");
                        CrimeInvestigationSystem.getWitnesses().stream().filter(w -> w.getCaseID() == caseId).forEach(w -> {
                            report.append("Name: ").append(w.getName()).append("\n");
                            report.append("Statement: ").append(w.getStatement()).append("\n");
                            report.append("Reliability: ").append(w.getReliabilityScore()).append("\n");
                            report.append("--------------------\n");
                        });
                        report.append("\n--- Criminals ---\n");
                        CrimeInvestigationSystem.getCriminals().stream().filter(cr -> cr.getCaseID() == caseId).forEach(cr -> {
                            report.append("Name: ").append(cr.getName()).append("\n");
                            report.append("Prison Name: ").append(cr.getPrisonName()).append("\n");
                            report.append("Location: ").append(cr.getLocation()).append("\n");
                            report.append("Punishment Duration: ").append(cr.getPunishmentDuration()).append("\n");
                            report.append("--------------------\n");
                        });

                        JTextArea reportArea = new JTextArea(report.toString());
                        reportArea.setEditable(false);
                        JScrollPane scrollPane = new JScrollPane(reportArea);
                        JOptionPane.showMessageDialog(this, scrollPane, "Investigation Summary", JOptionPane.INFORMATION_MESSAGE);

                    } else {
                        JOptionPane.showMessageDialog(this, "Case with ID " + caseId + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid Case ID format.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JPanel reportPanel = new JPanel();
        reportPanel.add(generateReportButton);

        tabbedPane.addTab("Generate Report", reportPanel);

        add(tabbedPane);
    }
}