
package crimeinvestigation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Optional;

public class UserLoginFrame extends JFrame {

    private JTextField nidField;

    public UserLoginFrame() {
        setTitle("User Login");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(2, 2));

        panel.add(new JLabel("NID:"));
        nidField = new JTextField();
        panel.add(nidField);

        JButton loginButton = new JButton("Login");
        panel.add(new JLabel()); // Empty label for spacing
        panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int nid = Integer.parseInt(nidField.getText());
                    Optional<User> userOpt = CrimeInvestigationSystem.getUsers().stream().filter(u -> u.getNid() == nid).findFirst();
                    if (userOpt.isPresent()) {
                        new UserFrame(nid).setVisible(true);
                        dispose(); // Close the login window
                    } else {
                        JOptionPane.showMessageDialog(UserLoginFrame.this, "User not found", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(UserLoginFrame.this, "Invalid NID format", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
