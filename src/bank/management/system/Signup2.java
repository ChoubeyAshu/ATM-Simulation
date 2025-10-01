
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Signup2 extends JFrame implements ActionListener{
    
   JComboBox relegionCombobox, categoryCombobox, incomeCatCombobox, qualificationCombobox, occupationCombobox;
    JTextField panTextField, adharTextField;
    JButton next;
    JRadioButton yes, no;   
    String formNo;
    
    Signup2(String formno){
        
        this.formNo = formno;
        
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        
        
        JLabel additionalDetails = new JLabel("PAGE 2 : ADDITIONAL DETAILS");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 60, 400, 40);
        add(additionalDetails);
        
        JLabel relegion = new JLabel("Relegion:");
        relegion.setFont(new Font("Raleway", Font.BOLD, 20));
        relegion.setBounds(100, 140, 100, 30);
        add(relegion);
        
        String rel[] = {"Hindu", "Muslim", "Sikhh", "Christian", "Other"};
        relegionCombobox = new JComboBox(rel);
        relegionCombobox.setFont(new Font("Raleway", Font.BOLD, 16));
        relegionCombobox.setBounds(300, 140, 400, 40);
        add(relegionCombobox);
        
        JLabel category = new JLabel("Category:");
        category.setFont(new Font("Raleway", Font.BOLD, 20));
        category.setBounds(100, 190, 200, 30);
        add(category);
        
        String cat[] = {"General", "OBC", "SC", "ST"};
        categoryCombobox = new JComboBox(cat);
        categoryCombobox.setFont(new Font("Raleway", Font.BOLD, 16));
        categoryCombobox.setBounds(300, 190, 400, 40);
        add(categoryCombobox);
        
        JLabel incomeCategory = new JLabel("Income:");
        incomeCategory.setFont(new Font("Raleway", Font.BOLD, 20));
        incomeCategory.setBounds(100, 240, 200, 30);
        add(incomeCategory);
        
        String inc[] = {"Null", "< 2,00,000", "< 5,00,000", "upto 10,00,000"};
        incomeCatCombobox = new JComboBox(inc);
        incomeCatCombobox.setFont(new Font("Raleway", Font.BOLD, 16));
        incomeCatCombobox.setBounds(300, 240, 400, 30);
        add(incomeCatCombobox);
        
        JLabel education = new JLabel("Educational ");
        education.setFont(new Font("Raleway", Font.BOLD, 20));
        education.setBounds(100, 300, 200, 30);
        add(education);
   

        JLabel qualification = new JLabel("Qualification:");
        qualification.setFont(new Font("Raleway", Font.BOLD, 20));
        qualification.setBounds(100, 320, 200, 30);
        add(qualification);
        
        String qual[] = {"Non-Graduate", "Graduate", "Post-Graduate", "Other"};
        qualificationCombobox = new JComboBox(qual);
        qualificationCombobox.setFont(new Font("Raleway", Font.BOLD, 16));
        qualificationCombobox.setBounds(300, 310, 400, 40);
        add(qualificationCombobox);
        
        
        JLabel occupation = new JLabel("Occupation");
        occupation.setFont(new Font("Raleway", Font.BOLD, 20));
        occupation.setBounds(100, 390, 200, 30);
        add(occupation);
        
        String occ[] = {"Salaried", "Self_Employed", "Business","Student", "Other"};
        occupationCombobox = new JComboBox(occ);
        occupationCombobox.setFont(new Font("Raleway", Font.BOLD, 16));
        occupationCombobox.setBounds(300, 390, 400, 30);
        add(occupationCombobox);
        
        
        JLabel pan = new JLabel("Pan Number :");
        pan.setFont(new Font("Raleway", Font.BOLD, 20));
        pan.setBounds(100, 440, 200, 30);
        add(pan);
        
        panTextField = new JTextField();
        panTextField.setFont(new Font("Raleway", Font.BOLD, 16));
        panTextField.setBounds(300, 440, 400, 30);
        add(panTextField);
        
        JLabel adhar = new JLabel("Adhar No. :");
        adhar.setFont(new Font("Raleway", Font.BOLD, 20));
        adhar.setBounds(100, 490, 200, 30);
        add(adhar);
        
        adharTextField = new JTextField();
        adharTextField.setFont(new Font("Raleway", Font.BOLD, 16));
        adharTextField.setBounds(300, 490, 400, 30);
        add(adharTextField);
        
        JLabel seniorCitizen = new JLabel("Senior Citizen:");
        seniorCitizen.setFont(new Font("Raleway", Font.BOLD, 20));
        seniorCitizen.setBounds(100, 540, 200, 30);
        add(seniorCitizen);
        
        yes = new JRadioButton("Yes");
        yes.setBounds(300, 540, 80, 30);
        add(yes);
        
        no = new JRadioButton("No");
        no.setBounds(450, 540, 120, 30);
        add(no);
        
        ButtonGroup senioriyStatusGroup = new ButtonGroup();
        senioriyStatusGroup.add(yes);
        senioriyStatusGroup.add(no);
        
        JLabel existingAccount = new JLabel("Existing Account: ");
        existingAccount.setFont(new Font("Raleway", Font.BOLD, 20));
        existingAccount.setBounds(100, 590, 200, 30);
        add(existingAccount);
        
        yes = new JRadioButton("Yes");
        yes.setBounds(300, 590, 80, 30);
        add(yes);
        
        no = new JRadioButton("No");
        no.setBounds(450, 590, 120, 30);
        add(no);
        
        ButtonGroup existingStatusGroup = new ButtonGroup();
        existingStatusGroup.add(yes);
        existingStatusGroup.add(no);
   

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setOpaque(true);
        next.setBorderPainted(false);      // Optional: cleaner look
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);
        
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(850,800);
        setLocation(350, 10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        String relegion = (String)relegionCombobox.getSelectedItem();
        String category = (String)categoryCombobox.getSelectedItem();
        String income = (String)incomeCatCombobox.getSelectedItem();
        String qualification = (String)qualificationCombobox.getSelectedItem();
        String occupation = (String)occupationCombobox.getSelectedItem();
        String pan = panTextField.getText();
        String adhar = adharTextField.getText();
        
        String seniority = "";
        if(yes.isSelected()){
            seniority = "Yes";
        }else{
            seniority = "No";
        }
        String existingAcc = "";
        if(yes.isSelected()){
        existingAcc = "Yes";
        } else {
        existingAcc = "No";
}
        
        try{
                Conn c = new Conn();
                String query = "INSERT INTO signup2 VALUES ('"+formNo+"', '"+relegion+"', '"+category+"', '"+income+"', '"+qualification+"', '"+occupation+"', '"+pan+"', '"+adhar+"', '"+seniority+"', '"+existingAcc+"')";
                
                c.s.executeUpdate(query);
                
                setVisible(false);
                new Signup3(formNo).setVisible(true);

            
        }catch(Exception e){
            System.out.println(e);
        }
        
    }
    
    public static void main(String args[]){
        
       new Signup2("");
    }
}
