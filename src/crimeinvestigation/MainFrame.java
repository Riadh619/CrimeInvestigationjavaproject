
package crimeinvestigation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Crime Investigation System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create a main panel
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Create buttons for Admin and User
        JButton adminButton = new JButton("Admin");
        JButton userButton = new JButton("User");

        // Create a panel for the buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(adminButton);
        buttonPanel.add(userButton);

        // Add the button panel to the main panel
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // Add the main panel to the frame
        add(mainPanel);

        // Add action listeners for the buttons
        adminButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AdminLoginFrame().setVisible(true);
            }
        });

        userButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new UserLoginFrame().setVisible(true);
            }
        });

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                CrimeInvestigationSystem.saveUsersToFile();
                CrimeInvestigationSystem.saveCasesToFile();
                CrimeInvestigationSystem.saveCriminalsToFile();
                CrimeInvestigationSystem.saveSuspectsToFile();
                CrimeInvestigationSystem.saveWitnessesToFile();
            }
        });
    }

    public static void main(String[] args) {
        CrimeInvestigationSystem.loadUsersFromFile();
        CrimeInvestigationSystem.loadCasesFromFile();
        CrimeInvestigationSystem.loadCriminalsFromFile();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }
}