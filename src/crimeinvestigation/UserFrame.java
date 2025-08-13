
package crimeinvestigation;

import javax.swing.*;
import java.awt.*;

public class UserFrame extends JFrame {

    private int userNID;

    public UserFrame(int userNID) {
        this.userNID = userNID;

        setTitle("User Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        // View Your Cases Panel
        JPanel viewYourCasesPanel = new JPanel(new BorderLayout());
        String[] caseColumns = {"Case ID", "Type", "Location", "Time", "Incident", "Status"};
        Object[][] caseData = CrimeInvestigationSystem.getCases().stream()
                .filter(c -> c.getUserNID() == userNID)
                .map(c -> new Object[]{c.getCaseID(), c.getCaseType(), c.getLocation(), c.getTime(), c.getIncident(), c.getStatus()})
                .toArray(Object[][]::new);

        JTable caseTable = new JTable(caseData, caseColumns);
        JScrollPane caseScrollPane = new JScrollPane(caseTable);
        viewYourCasesPanel.add(caseScrollPane, BorderLayout.CENTER);

        JButton refreshCasesButton = new JButton("Refresh");
        refreshCasesButton.addActionListener(e -> {
            Object[][] newData = CrimeInvestigationSystem.getCases().stream()
                    .filter(c -> c.getUserNID() == userNID)
                    .map(c -> new Object[]{c.getCaseID(), c.getCaseType(), c.getLocation(), c.getTime(), c.getIncident(), c.getStatus()})
                    .toArray(Object[][]::new);
            caseTable.setModel(new javax.swing.table.DefaultTableModel(newData, caseColumns));
        });
        viewYourCasesPanel.add(refreshCasesButton, BorderLayout.SOUTH);

        tabbedPane.addTab("View Your Cases", viewYourCasesPanel);

        // Add New Case Panel
        JPanel addNewCasePanel = new JPanel(new GridLayout(5, 2));
        JTextField caseTypeField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField timeField = new JTextField();
        JTextField incidentField = new JTextField();
        JButton addCaseButton = new JButton("Add Case");

        addNewCasePanel.add(new JLabel("Case Type:"));
        addNewCasePanel.add(caseTypeField);
        addNewCasePanel.add(new JLabel("Location:"));
        addNewCasePanel.add(locationField);
        addNewCasePanel.add(new JLabel("Time (as integer):"));
        addNewCasePanel.add(timeField);
        addNewCasePanel.add(new JLabel("Incident:"));
        addNewCasePanel.add(incidentField);
        addNewCasePanel.add(new JLabel());
        addNewCasePanel.add(addCaseButton);

        addCaseButton.addActionListener(e -> {
            try {
                String caseType = caseTypeField.getText();
                String location = locationField.getText();
                int time = Integer.parseInt(timeField.getText());
                String incident = incidentField.getText();

                int caseID = 10000 + CrimeInvestigationSystem.getCases().size();
                Case newCase = new Case(caseID, caseType, location, time, incident, "Open", userNID);
                CrimeInvestigationSystem.addCase(newCase);
                JOptionPane.showMessageDialog(this, "Case added successfully. Case ID: " + caseID);

                caseTypeField.setText("");
                locationField.setText("");
                timeField.setText("");
                incidentField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        tabbedPane.addTab("Add New Case", addNewCasePanel);

        add(tabbedPane);
    }
}
