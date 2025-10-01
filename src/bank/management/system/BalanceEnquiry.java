
package bank.management.system;


import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;

public class BalanceEnquiry extends JFrame implements ActionListener {

    private JLabel balanceLabel;
    private JButton backButton;
    private String userPin;

    public BalanceEnquiry(String pin) {
        this.userPin = pin;

        // ATM Background Image
        ImageIcon atmIcon = new ImageIcon(ClassLoader.getSystemResource("icon/atm.jpg"));
        Image scaledImage = atmIcon.getImage().getScaledInstance(1000, 1180, Image.SCALE_DEFAULT);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        JLabel background = new JLabel(scaledIcon);
        background.setBounds(0, 0, 960, 1080);
        add(background);

        // Balance Label
        balanceLabel = new JLabel();
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setFont(new Font("System", Font.BOLD, 16));
        balanceLabel.setBounds(190, 350, 400, 35);
        background.add(balanceLabel);

        // Back Button
        backButton = new JButton("BACK");
        backButton.setBounds(390, 633, 150, 35);
        backButton.addActionListener(this);
        background.add(backButton);

        // Calculate and show balance
        int balance = 0;
        try {
            Conn db = new Conn();
            ResultSet rs = db.s.executeQuery("SELECT * FROM bank WHERE pin = '" + userPin + "'");
            while (rs.next()) {
                String mode = rs.getString("type");
                double amtDouble = Double.parseDouble(rs.getString("amount"));
                int amount = (int) Math.round(amtDouble);

                balance += mode.equals("Deposit") ? amount : -amount;
            }
            balanceLabel.setText("Your Current Account Balance is Rs " + balance);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error retrieving balance.");
            e.printStackTrace();
        }

        // Frame Settings
        setLayout(null);
        setSize(960, 1080);
        setUndecorated(true);
        setLocation(250, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Transactions(userPin).setVisible(true);
    }

    public static void main(String[] args) {
        new BalanceEnquiry("").setVisible(true);
    }
}
