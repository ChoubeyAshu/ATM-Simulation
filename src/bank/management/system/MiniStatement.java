package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MiniStatement extends JFrame implements ActionListener {

    private JLabel transactionLabel;
    private JLabel cardNumberLabel;
    private JLabel balanceLabel;
    private JButton exitButton;
    private final String userPin;

    public MiniStatement(String pin) {
        super("Mini Statement");
        this.userPin = pin;

        // Frame settings
        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // Bank title
        JLabel bankLabel = new JLabel("Indian Bank");
        bankLabel.setFont(new Font("System", Font.BOLD, 20));
        bankLabel.setBounds(130, 20, 200, 30);
        add(bankLabel);

        // Card number (masked)
        cardNumberLabel = new JLabel();
        cardNumberLabel.setBounds(20, 70, 360, 25);
        cardNumberLabel.setFont(new Font("System", Font.PLAIN, 14));
        add(cardNumberLabel);

        // Transaction history label (with scroll)
        transactionLabel = new JLabel();
        transactionLabel.setVerticalAlignment(SwingConstants.TOP);

        JScrollPane transactionScrollPane = new JScrollPane(transactionLabel);
        transactionScrollPane.setBounds(20, 110, 340, 300);
        transactionScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        transactionScrollPane.setBorder(BorderFactory.createTitledBorder("Recent Transactions"));
        add(transactionScrollPane);

        // Balance label
        balanceLabel = new JLabel();
        balanceLabel.setBounds(20, 430, 340, 25);
        balanceLabel.setFont(new Font("System", Font.BOLD, 14));
        add(balanceLabel);

        // Exit button
        exitButton = new JButton("Exit");
        exitButton.setBounds(140, 480, 100, 30);
        exitButton.addActionListener(this);
        add(exitButton);

        // Load data
        loadCardNumber();
        loadTransactionData();

        setVisible(true);
    }

    private void loadCardNumber() {
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT cardno FROM login WHERE pin = '" + userPin + "'");
            if (rs.next()) {
                String cardNumber = rs.getString("cardno");
                String maskedCard = cardNumber.substring(0, 4) + "XXXXXXXX" + cardNumber.substring(12);
                cardNumberLabel.setText("Card Number: " + maskedCard);
            }
        } catch (Exception e) {
            e.printStackTrace();
            cardNumberLabel.setText("Card Number: Error");
        }
    }

    private void loadTransactionData() {
        int balance = 0;
        StringBuilder transactionHtml = new StringBuilder("<html><body style='font-family:sans-serif;'>");

        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + userPin + "'");

            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type");
                String amount = rs.getString("amount");

                // Transaction line
                transactionHtml.append("<b>").append(date).append("</b>")
                        .append("&nbsp;&nbsp;&nbsp;")
                        .append(type)
                        .append("&nbsp;&nbsp;&nbsp;Rs. ")
                        .append(amount)
                        .append("<br>");

                // Update balance
                if ("Deposit".equalsIgnoreCase(type)) {
                balance += (int) Math.round(Double.parseDouble(amount));
                } else {
                balance -= (int) Math.round(Double.parseDouble(amount));
}

            }

            transactionHtml.append("</body></html>");
            transactionLabel.setText(transactionHtml.toString());
            balanceLabel.setText("Total Balance: Rs. " + balance);

        } catch (Exception e) {
            e.printStackTrace();
            transactionLabel.setText("<html><body style='font-family:sans-serif;'>Unable to load transactions.</body></html>");
            balanceLabel.setText("Balance: Error");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new MiniStatement("").setVisible(true);
    }
}
