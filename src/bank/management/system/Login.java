
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener{
    
    JButton login, signup, clear;
    JTextField cardTextField;
    JPasswordField pinTextField;
    
    
    Login(){
        
        setTitle("AUTOMATED TELLER MACHINE");
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        
        setLayout(null);
        label.setBounds(70, 10, 100, 100);
        add(label);
        
        JLabel text = new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setBounds(200, 40, 400, 40);
        add(text);
        
        JLabel card = new JLabel("Card:");
        card.setFont(new Font("Raleway", Font.BOLD, 28));
        card.setBounds(120, 150, 150, 40);
        add(card);
        
        cardTextField = new JTextField();
        cardTextField.setBounds(300, 150, 230, 40);
        add(cardTextField);
        
        JLabel pin = new JLabel("Pin:");
        pin.setFont(new Font("Raleway", Font.BOLD, 28));
        pin.setBounds(120, 220, 150, 40);
        add(pin);
        
        pinTextField = new JPasswordField();
        pinTextField.setBounds(300, 220, 230, 40);
        add(pinTextField);
        
        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 100, 30); // Wider to fit text
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.setOpaque(true);              // Make background visible
        login.setBorderPainted(false);      // Optional: cleaner look
        login.addActionListener(this);
        add(login);
        
        clear = new JButton("CLEAR");
        clear.setBounds(430, 300, 100, 30); // Wider to fit text
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.setOpaque(true);              // Make background visible
        clear.setBorderPainted(false);      // Optional: cleaner look
        clear.addActionListener(this);

        add(clear);
        
        signup = new JButton("SIGN UP");
        signup.setBounds(300, 350, 230, 30); // Wider to fit text
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.setOpaque(true);              // Make background visible
        signup.setBorderPainted(false);      // Optional: cleaner look
        signup.addActionListener(this);
        add(signup);

        
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(800, 480);
        setVisible(true);
        setLocation(350, 200);
    }
    
    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource() == clear){
            
            cardTextField.setText("");
            pinTextField.setText("");
            
        }else if(ae.getSource() == login){
            Conn c = new Conn();
            String cardNumber = cardTextField.getText();
            String pin = pinTextField.getText();
            
            String query = "SELECT * FROM login WHERE cardno = '"+cardNumber+"' and pin = '"+pin+"'";
            
            try{
                ResultSet rs = c.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Transactions(pin).setVisible(true);
                }
                else{
                    JOptionPane.showMessageDialog(this, "Incorrect CardNo. or PIN!");
                }
            }catch(Exception e){
                System.out.println(e);
            }
            
        }else if(ae.getSource() == signup){
            setVisible(false);
            new Signup1().setVisible(true);
            
        }
        
    };
    
    public static void main(String args[]){
        
        new Login();
    }
    
}
