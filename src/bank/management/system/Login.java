package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JLabel label1, label2, label3;
    JTextField textField2; // Text field for card number
    JPasswordField passwordField3; // Password field for PIN
    JButton button1, button2, button3; // Buttons for SIGN IN, CLEAR, and SIGN UP

    Login() {
        super("Bank Management System");

        // Set layout for absolute positioning
        setLayout(null);

        // Background image setup
        ImageIcon backgroundImage = new ImageIcon(ClassLoader.getSystemResource("icon/Bank1.png"));
        Image bg = backgroundImage.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        ImageIcon resizedBg = new ImageIcon(bg);
        JLabel background = new JLabel(resizedBg);
        background.setBounds(0, 0, 850, 480);
        add(background);

        // Bank icon setup
        ImageIcon bankIcon = new ImageIcon(ClassLoader.getSystemResource("icon/BANK.png"));
        Image bankImg = bankIcon.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel bankImageLabel = new JLabel(new ImageIcon(bankImg));
        bankImageLabel.setBounds(50, 10, 130, 130);
        background.add(bankImageLabel); // Add to background

        // Card icon setup
        ImageIcon cardIcon = new ImageIcon(ClassLoader.getSystemResource("icon/CARD.png"));
        Image cardImg = cardIcon.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel cardImageLabel = new JLabel(new ImageIcon(cardImg));
        cardImageLabel.setBounds(630, 350, 100, 100);
        background.add(cardImageLabel); // Add to background

        // Welcome label
        label1 = new JLabel("WELCOME TO ATM SYSTEM");
        label1.setForeground(new Color(178, 24, 48));
        label1.setFont(new Font("AvantGarde", Font.BOLD, 30));
        label1.setBounds(230, 50, 720, 40);
        background.add(label1);

        // Card No. label
        label2 = new JLabel("Card No");
        label2.setFont(new Font("Raleway", Font.BOLD, 28));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150, 190, 375, 30);
        background.add(label2);

        // Card No. text field
        textField2 = new JTextField(15);
        textField2.setBounds(310, 190, 230, 30);
        textField2.setFont(new Font("Arial", Font.BOLD, 14));
        background.add(textField2);

        // PIN label
        label3 = new JLabel("PIN");
        label3.setFont(new Font("Raleway", Font.BOLD, 28));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150, 250, 375, 30);
        background.add(label3);

        // PIN password field
        passwordField3 = new JPasswordField(15);
        passwordField3.setBounds(310, 250, 230, 30);
        passwordField3.setFont(new Font("Arial", Font.BOLD, 14));
        background.add(passwordField3);

        // SIGN IN button
        button1 = new JButton("SIGN IN");
        button1.setFont(new Font("Arial", Font.BOLD, 14));
        button1.setForeground(Color.WHITE);
        button1.setBackground(Color.BLACK);
        button1.setBounds(305, 300, 100, 30);
        button1.addActionListener(this);
        background.add(button1);

        // CLEAR button
        button2 = new JButton("CLEAR");
        button2.setFont(new Font("Arial", Font.BOLD, 14));
        button2.setForeground(Color.WHITE);
        button2.setBackground(Color.BLACK);
        button2.setBounds(440, 300, 100, 30);
        button2.addActionListener(this);
        background.add(button2);

        // SIGN UP button
        button3 = new JButton("SIGN UP");
        button3.setFont(new Font("Arial", Font.BOLD, 14));
        button3.setForeground(Color.WHITE);
        button3.setBackground(Color.BLACK);
        button3.setBounds(300, 350, 230, 30);
        button3.addActionListener(this);
        background.add(button3);

        // Frame setup
        setLayout(null);
        setSize(850, 480);

        setLocation(450,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame on the screen
        setUndecorated(true);
        setVisible(true); // Make the frame visible
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            if (e.getSource() == button1) {
                Con c =new Con();
                String cardno =textField2.getText();
                String pin = passwordField3.getText();
                String q = "select * from login where card_number = '" + cardno + "' and pin = '" + pin + "'";
                ResultSet resultSet = c.statement.executeQuery(q);
                if (resultSet.next()){
                    setVisible(false);
                    new main_Class(pin);
                }else {
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                }


                // Handle SIGN IN button logic
                //JOptionPane.showMessageDialog(this, "SIGN IN functionality not implemented.");
            } else if (e.getSource() == button2) {
                // Clear text fields
                textField2.setText("");
                passwordField3.setText("");
            } else if (e.getSource() == button3) {
                new Signup();
                setVisible(false);
                // Handle SIGN UP button logic
                //JOptionPane.showMessageDialog(this, "SIGN UP functionality not implemented.");
            }
        } catch (Exception E) {
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
