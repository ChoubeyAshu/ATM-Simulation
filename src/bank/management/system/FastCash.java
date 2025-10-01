package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    JLabel headingLabel;
    JButton rs100Button, rs500Button, rs1000Button, rs2000Button, rs5000Button, rs10000Button, backButton;
    String userPin;

    FastCash(String pin) {
        this.userPin = pin;

        // Set up ATM background image
        ImageIcon backgroundIcon = new ImageIcon(ClassLoader.getSystemResource("icon/atm.jpg"));
        Image backgroundImage = backgroundIcon.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon scaledIcon = new ImageIcon(backgroundImage);
        JLabel backgroundLabel = new JLabel(scaledIcon);
        backgroundLabel.setBounds(0, 0, 960, 1080);
        add(backgroundLabel);

        // Heading Label
        headingLabel = new JLabel("SELECT WITHDRAWAL AMOUNT");
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setFont(new Font("System", Font.BOLD, 16));
        headingLabel.setBounds(235, 400, 700, 35);
        backgroundLabel.add(headingLabel);

        // Buttons
        rs100Button = new JButton("Rs 100");
        rs500Button = new JButton("Rs 500");
        rs1000Button = new JButton("Rs 1000");
        rs2000Button = new JButton("Rs 2000");
        rs5000Button = new JButton("Rs 5000");
        rs10000Button = new JButton("Rs 10000");
        backButton = new JButton("BACK");

        // Positioning buttons
        rs100Button.setBounds(170, 499, 150, 35);
        rs500Button.setBounds(390, 499, 150, 35);
        rs1000Button.setBounds(170, 543, 150, 35);
        rs2000Button.setBounds(390, 543, 150, 35);
        rs5000Button.setBounds(170, 588, 150, 35);
        rs10000Button.setBounds(390, 588, 150, 35);
        backButton.setBounds(390, 633, 150, 35);

        // Add buttons to background
        backgroundLabel.add(rs100Button);
        backgroundLabel.add(rs500Button);
        backgroundLabel.add(rs1000Button);
        backgroundLabel.add(rs2000Button);
        backgroundLabel.add(rs5000Button);
        backgroundLabel.add(rs10000Button);
        backgroundLabel.add(backButton);

        // Add action listeners
        rs100Button.addActionListener(this);
        rs500Button.addActionListener(this);
        rs1000Button.addActionListener(this);
        rs2000Button.addActionListener(this);
        rs5000Button.addActionListener(this);
        rs10000Button.addActionListener(this);
        backButton.addActionListener(this);

        // Frame settings
        setLayout(null);
        setSize(960, 1080);
        setLocation(250, 0);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    try {
        String buttonText = ((JButton) e.getSource()).getText();

        if (e.getSource() == backButton) {
            this.setVisible(false);
            new Transactions(userPin).setVisible(true);
            return;
        }

        String withdrawalAmountStr = buttonText.substring(3); // Remove "Rs " prefix
        double withdrawalAmount = Double.parseDouble(withdrawalAmountStr); // Supports decimals

        Conn dbConnection = new Conn();

        // Check current balance
        ResultSet resultSet = dbConnection.s.executeQuery("SELECT * FROM bank WHERE pin = '" + userPin + "'");
        double balance = 0;

        while (resultSet.next()) {
            String mode = resultSet.getString("type");
            double amount = Double.parseDouble(resultSet.getString("amount")); // Changed to double
            balance += mode.equalsIgnoreCase("Deposit") ? amount : -amount;
        }

        if (balance < withdrawalAmount) {
            JOptionPane.showMessageDialog(null, "Insufficient Balance");
            return;
        }

        // Format current date for SQL
SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String currentDate = sdf.format(new Date());

        // Insert withdrawal transaction
        String query = "INSERT INTO bank (pin, date, type, amount) VALUES ('" + userPin + "', '" + currentDate + "', 'Withdrawl', '" + withdrawalAmount + "')";
        dbConnection.s.executeUpdate(query);

        JOptionPane.showMessageDialog(null, "Rs. " + withdrawalAmount + " Debited Successfully");

        this.setVisible(false);
        new Transactions(userPin).setVisible(true);

    } catch (NumberFormatException nfe) {
        JOptionPane.showMessageDialog(null, "Invalid amount format.");
        nfe.printStackTrace();
    } catch (Exception ex) {
        ex.printStackTrace();
    }
}


    public static void main(String[] args) {
        new FastCash("").setVisible(true);
    }
}
