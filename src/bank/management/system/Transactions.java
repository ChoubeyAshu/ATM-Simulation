package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Transactions extends JFrame implements ActionListener {

    JLabel instructionLabel;
    JButton depositButton, withdrawButton, fastCashButton, miniStatementButton;
    JButton pinChangeButton, balanceEnquiryButton, exitButton;

    String userPin;

    Transactions(String pin) {
        this.userPin = pin;

        // ATM background
        ImageIcon icon = new ImageIcon(ClassLoader.getSystemResource("icon/atm.jpg"));
        Image scaledImage = icon.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon backgroundIcon = new ImageIcon(scaledImage);
        JLabel backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setBounds(0, 0, 960, 1080);
        add(backgroundLabel);

        // Instruction
        instructionLabel = new JLabel("Please Select Your Transaction");
        instructionLabel.setForeground(Color.WHITE);
        instructionLabel.setFont(new Font("System", Font.BOLD, 16));
        instructionLabel.setBounds(235, 400, 700, 35);
        backgroundLabel.add(instructionLabel);

        // Buttons
        depositButton = new JButton("DEPOSIT");
        withdrawButton = new JButton("CASH WITHDRAWAL");
        fastCashButton = new JButton("FAST CASH");
        miniStatementButton = new JButton("MINI STATEMENT");
        pinChangeButton = new JButton("PIN CHANGE");
        balanceEnquiryButton = new JButton("BALANCE ENQUIRY");
        exitButton = new JButton("EXIT");

        // Set positions
        depositButton.setBounds(170, 499, 150, 35);
        withdrawButton.setBounds(390, 499, 150, 35);
        fastCashButton.setBounds(170, 543, 150, 35);
        miniStatementButton.setBounds(390, 543, 150, 35);
        pinChangeButton.setBounds(170, 588, 150, 35);
        balanceEnquiryButton.setBounds(390, 588, 150, 35);
        exitButton.setBounds(390, 633, 150, 35);

        // Add to background
        backgroundLabel.add(depositButton);
        backgroundLabel.add(withdrawButton);
        backgroundLabel.add(fastCashButton);
        backgroundLabel.add(miniStatementButton);
        backgroundLabel.add(pinChangeButton);
        backgroundLabel.add(balanceEnquiryButton);
        backgroundLabel.add(exitButton);

        // Add action listeners
        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        fastCashButton.addActionListener(this);
        miniStatementButton.addActionListener(this);
        pinChangeButton.addActionListener(this);
        balanceEnquiryButton.addActionListener(this);
        exitButton.addActionListener(this);

        // Frame setup
        setLayout(null);
        setSize(960, 1080);
        setLocation(250, 0);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == depositButton) {
            setVisible(false);
            new Deposit(userPin).setVisible(true);

        } else if (source == withdrawButton) {
            setVisible(false);
            new Withdrawl(userPin).setVisible(true);

        } else if (source == fastCashButton) {
            setVisible(false);
            new FastCash(userPin).setVisible(true);

        } else if (source == miniStatementButton) {
            new MiniStatement(userPin).setVisible(true);

        } else if (source == pinChangeButton) {
            setVisible(false);
            new ChangePin(userPin).setVisible(true);

        } else if (source == balanceEnquiryButton) {
            setVisible(false);
            new BalanceEnquiry(userPin).setVisible(true);

        } else if (source == exitButton) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Transactions("").setVisible(true);
    }
}
