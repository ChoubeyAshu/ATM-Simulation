package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Date;
import java.sql.*;
import java.text.SimpleDateFormat;

public class Withdrawl extends JFrame implements ActionListener {

    JTextField amountField;
    JButton withdrawButton, backButton;
    JLabel maxLimitLabel, promptLabel;
    String userPin;

    Withdrawl(String pin) {
        this.userPin = pin;

        // Set ATM background
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/atm.jpg"));
        Image scaledImage = icon.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon backgroundIcon = new ImageIcon(scaledImage);
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, 960, 1080);
        add(backgroundLabel);

        // Labels
        maxLimitLabel = new JLabel("MAXIMUM WITHDRAWAL IS RS. 10,000");
        maxLimitLabel.setForeground(Color.WHITE);
        maxLimitLabel.setFont(new Font("System", Font.BOLD, 16));
        maxLimitLabel.setBounds(190, 350, 400, 20);
        backgroundLabel.add(maxLimitLabel);

        promptLabel = new JLabel("PLEASE ENTER YOUR AMOUNT");
        promptLabel.setForeground(Color.WHITE);
        promptLabel.setFont(new Font("System", Font.BOLD, 16));
        promptLabel.setBounds(190, 400, 400, 20);
        backgroundLabel.add(promptLabel);

        // Text field for amount
        amountField = new JTextField();
        amountField.setFont(new Font("Raleway", Font.BOLD, 25));
        amountField.setBounds(190, 450, 330, 30);
        backgroundLabel.add(amountField);

        // Buttons
        withdrawButton = new JButton("WITHDRAW");
        withdrawButton.setBounds(390, 588, 150, 35);
        withdrawButton.addActionListener(this);
        backgroundLabel.add(withdrawButton);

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
            if (event.getSource() == withdrawButton) {
                String amountText = amountField.getText().trim();

                if (amountText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw.");
                    return;
                }

                int withdrawalAmount = Integer.parseInt(amountText);
                
                

                // Optional: check if the amount is over limit
                if (withdrawalAmount > 10000) {
                    JOptionPane.showMessageDialog(null, "Maximum withdrawal limit is Rs. 10,000.");
                    return;
                }

                Conn db = new Conn();
                ResultSet rs = db.s.executeQuery("SELECT * FROM bank WHERE pin = '" + userPin + "'");

                int balance = 0;
                while (rs.next()) {
                    String mode = rs.getString("type");
double amtDouble = Double.parseDouble(rs.getString("amount"));
int amt = (int) Math.round(amtDouble);
                    if (mode.equals("Deposit")) {
                        balance += amt;
                    } else {
                        balance -= amt;
                    }
                }

                if (balance < withdrawalAmount) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance.");
                    return;
                }

               
                Date date = new Date();
                String formattedDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);


                String query = "INSERT INTO bank VALUES ('" + userPin + "', '" + formattedDate + "', 'Withdrawal', '" + withdrawalAmount + "')";
                db.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Rs. " + withdrawalAmount + " debited successfully.");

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
            JOptionPane.showMessageDialog(null, "Error occurred while processing withdrawal.");
        }
    }

    public static void main(String[] args) {
        new Withdrawl("").setVisible(true);
    }
}
