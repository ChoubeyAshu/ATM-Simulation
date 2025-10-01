
package bank.management.system;


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class ChangePin extends JFrame implements ActionListener {
    
    private JPasswordField newPinField, confirmPinField;
    private JButton changeButton, backButton;                               
    private JLabel titleLabel, newPinLabel, confirmPinLabel;
    private String currentPin;
    
    public ChangePin(String currentPin) {
        this.currentPin = currentPin;

        // Background image setup
        ImageIcon atmIcon = new ImageIcon(ClassLoader.getSystemResource("icon/atm.jpg"));
        Image scaledAtmImage = atmIcon.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon scaledAtmIcon = new ImageIcon(scaledAtmImage);
        JLabel backgroundLabel = new JLabel(scaledAtmIcon);
        backgroundLabel.setBounds(0, 0, 960, 1080);
        add(backgroundLabel);

        // Labels
        titleLabel = new JLabel("CHANGE YOUR PIN");
        titleLabel.setFont(new Font("System", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(280, 330, 800, 35);
        backgroundLabel.add(titleLabel);

        newPinLabel = new JLabel("New PIN:");
        newPinLabel.setFont(new Font("System", Font.BOLD, 16));
        newPinLabel.setForeground(Color.WHITE);
        newPinLabel.setBounds(180, 390, 150, 35);
        backgroundLabel.add(newPinLabel);

        confirmPinLabel = new JLabel("Re-Enter New PIN:");
        confirmPinLabel.setFont(new Font("System", Font.BOLD, 16));
        confirmPinLabel.setForeground(Color.WHITE);
        confirmPinLabel.setBounds(180, 440, 200, 35);
        backgroundLabel.add(confirmPinLabel);

        // Password fields
        newPinField = new JPasswordField();
        newPinField.setFont(new Font("Raleway", Font.BOLD, 25));
        newPinField.setBounds(350, 390, 180, 25);
        backgroundLabel.add(newPinField);

        confirmPinField = new JPasswordField();
        confirmPinField.setFont(new Font("Raleway", Font.BOLD, 25));
        confirmPinField.setBounds(350, 440, 180, 25);
        backgroundLabel.add(confirmPinField);

        // Buttons
        changeButton = new JButton("CHANGE");
        changeButton.setBounds(390, 588, 150, 35);
        changeButton.addActionListener(this);
        backgroundLabel.add(changeButton);

        backButton = new JButton("BACK");
        backButton.setBounds(390, 633, 150, 35);
        backButton.addActionListener(this);
        backgroundLabel.add(backButton);

        // Frame settings
        setLayout(null);
        setSize(960, 1080);
        setLocation(250, 0);
        setUndecorated(true);
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent event) {
        try {
            if (event.getSource() == changeButton) {
                String newPin = new String(newPinField.getPassword()).trim();
                String confirmPin = new String(confirmPinField.getPassword()).trim();

                // Check if both PIN fields are filled
                if (newPin.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter the new PIN.");
                    return;
                }
                if (confirmPin.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please re-enter the new PIN.");
                    return;
                }

                // Check if both PINs match
                if (!newPin.equals(confirmPin)) {
                    JOptionPane.showMessageDialog(null, "Entered PINs do not match.");
                    return;
                }

                // Update PIN in all related tables
                Conn dbConnection = new Conn();
                String updateBankQuery = "UPDATE bank SET pin = '" + confirmPin + "' WHERE pin = '" + currentPin + "'";
                String updateLoginQuery = "UPDATE login SET pin = '" + confirmPin + "' WHERE pin = '" + currentPin + "'";
                String updateSignup3Query = "UPDATE signup3 SET pin = '" + confirmPin + "' WHERE pin = '" + currentPin + "'";

                dbConnection.s.executeUpdate(updateBankQuery);
                dbConnection.s.executeUpdate(updateLoginQuery);
                dbConnection.s.executeUpdate(updateSignup3Query);

                JOptionPane.showMessageDialog(null, "PIN changed successfully.");

                setVisible(false);
                new Transactions(confirmPin).setVisible(true);

            } else if (event.getSource() == backButton) {
                setVisible(false);
                new Transactions(currentPin).setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "An error occurred while changing the PIN.");
        }
    }

    public static void main(String[] args) {
        new ChangePin("").setVisible(true);
    }
}
