package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import javax.swing.*;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    JTextField amountField;
    JButton depositButton, backButton;
    JLabel instructionLabel;
    String userPin;

    Deposit(String pin) {
        this.userPin = pin;

        // Set up ATM background
        ImageIcon backgroundIcon = new ImageIcon(ClassLoader.getSystemResource("icon/atm.jpg"));
        Image scaledImage = backgroundIcon.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        JLabel backgroundLabel = new JLabel(scaledIcon);
        backgroundLabel.setBounds(0, 0, 960, 1080);
        add(backgroundLabel);

        // Instruction Label
        instructionLabel = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        instructionLabel.setForeground(Color.WHITE);
        instructionLabel.setFont(new Font("System", Font.BOLD, 16));
        instructionLabel.setBounds(190, 350, 400, 35);
        backgroundLabel.add(instructionLabel);

        // Text field to enter amount
        amountField = new JTextField();
        amountField.setFont(new Font("Raleway", Font.BOLD, 22));
        amountField.setBounds(190, 420, 320, 25);
        backgroundLabel.add(amountField);

        // Deposit button
        depositButton = new JButton("DEPOSIT");
        depositButton.setBounds(390, 588, 150, 35);
        depositButton.addActionListener(this);
        backgroundLabel.add(depositButton);

        // Back button
        backButton = new JButton("BACK");
        backButton.setBounds(390, 633, 150, 35);
        backButton.addActionListener(this);
        backgroundLabel.add(backButton);

        // Frame setup
        setLayout(null);
        setSize(960, 1080);
        setUndecorated(true);
        setLocation(250, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        try {
            String enteredAmount = amountField.getText().trim();
            Date currentDate = new Date();
            String formattedDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(currentDate);

            if (event.getSource() == depositButton) {
                if (enteredAmount.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit.");
                    return;
                }

                int depositAmount = Integer.parseInt(enteredAmount);

                // Optional: Validate deposit amount
                if (depositAmount <= 0) {
                    JOptionPane.showMessageDialog(null, "Enter a valid amount greater than zero.");
                    return;
                }

                Conn conn = new Conn();
                String query = "INSERT INTO bank VALUES('" + userPin + "', '" + formattedDate + "', 'Deposit', '" + depositAmount + "')";
                conn.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs. " + depositAmount + " Deposited Successfully");

                setVisible(false);
                new Transactions(userPin).setVisible(true);

            } else if (event.getSource() == backButton) {
                setVisible(false);
                new Transactions(userPin).setVisible(true);
            }

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Please enter a valid numeric amount.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurred during deposit.");
        }
    }

    public static void main(String[] args) {
        new Deposit("").setVisible(true);
    }
}
