package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import com.toedter.calendar.JDateChooser;

public class Signup extends JFrame implements ActionListener {

    JRadioButton r1;
    JRadioButton r2;
    JRadioButton m1;
    JRadioButton m2;
    JButton next;




    JTextField textName, textFname, textEmail, textAdd, textloc, textPin, textState;
    JDateChooser dateChooser;

    Random ran = new Random();
    long first4 = (ran.nextLong() % 9000L) + 1000L;
    String formNumber = "" + Math.abs(first4);

    Signup() {
        super("APPLICATION FORM");

        // Bank logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/BANK.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25, 10, 100, 100);
        add(image);

        // Form title
        JLabel label1 = new JLabel("APPLICATION FORM NO. " + formNumber);
        label1.setFont(new Font("Raleway", Font.BOLD, 22));
        label1.setBounds(150, 20, 400, 40);
        add(label1);

        JLabel label2 = new JLabel("Page 1: Personal Details");
        label2.setFont(new Font("Raleway", Font.BOLD, 18));
        label2.setBounds(290, 70, 400, 30);
        add(label2);

        // Name field
        JLabel labelName = new JLabel("Name:");
        labelName.setFont(new Font("Raleway", Font.PLAIN, 18));
        labelName.setBounds(100, 150, 150, 30);
        add(labelName);

        textName = new JTextField();
        textName.setFont(new Font("Raleway", Font.PLAIN, 14));
        textName.setBounds(300, 150, 400, 30);
        add(textName);

        // Father's Name field
        JLabel labelFname = new JLabel("Father's Name:");
        labelFname.setFont(new Font("Raleway", Font.PLAIN, 18));
        labelFname.setBounds(100, 200, 150, 30);
        add(labelFname);

        textFname = new JTextField();
        textFname.setFont(new Font("Raleway", Font.PLAIN, 14));
        textFname.setBounds(300, 200, 400, 30);
        add(textFname);

        // DOB field
        JLabel labelDOB = new JLabel("Date Of Birth:");
        labelDOB.setFont(new Font("Raleway", Font.PLAIN, 18));
        labelDOB.setBounds(100, 250, 150, 30);
        add(labelDOB);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 250, 400, 30);
        dateChooser.setForeground(Color.BLACK);
        add(dateChooser);

        JLabel labelG = new JLabel("Gender");
        labelG.setFont(new Font("Raleway", Font.BOLD,20));
        labelG.setBounds(100,350,200,30);
        add(labelG);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Raleway", Font.BOLD,14));
        r1.setBackground(new Color(222,255,228));
        r1.setBounds(300,350,60,30);
        add(r1);


        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Raleway", Font.BOLD,14));
        r2.setBackground(new Color(222,255,228));
        r2.setBounds(450,350,90,30);
        add(r2);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(r1);
        genderGroup.add(r2);

        // Email field
        JLabel labelEmail = new JLabel("Email Address:");
        labelEmail.setFont(new Font("Raleway", Font.PLAIN, 18));
        labelEmail.setBounds(100, 300, 150, 30);
        add(labelEmail);

        textEmail = new JTextField();
        textEmail.setFont(new Font("Raleway", Font.PLAIN, 14));
        textEmail.setBounds(300, 300, 400, 30);
        add(textEmail);

        JLabel labelMs = new JLabel("Marital Status:");
        labelMs.setFont(new Font("Raleway", Font.PLAIN, 20));
        labelMs.setBounds(100, 400, 220, 30);
        add(labelMs);

        m1 = new JRadioButton("Married");
        m1.setFont(new Font("Raleway", Font.BOLD,14));
        m1.setBackground(new Color(222,255,228));
        m1.setBounds(300,400,100,30);
        add(m1);


        m2 = new JRadioButton("Unmarried");
        m2.setFont(new Font("Raleway", Font.BOLD,14));
        m2.setBackground(new Color(222,255,228));
        m2.setBounds(450,400,100,30);
        add(m2);

        ButtonGroup maritalStatusGroup = new ButtonGroup();
        maritalStatusGroup.add(m1);
        maritalStatusGroup.add(m2);


        JLabel labelAdd = new JLabel("Address:");
        labelAdd.setFont(new Font("Raleway", Font.PLAIN, 20));
        labelAdd.setBounds(100, 440, 200, 30);
        add(labelAdd);

        textAdd = new JTextField();
        textAdd.setFont(new Font("Raleway", Font.PLAIN, 14));
        textAdd.setBounds(300, 440, 400, 30);
        add(textAdd);

        JLabel labelCt = new JLabel("Location:");
        labelCt.setFont(new Font("Raleway", Font.PLAIN, 20));
        labelCt.setBounds(100, 490, 200, 30);
        add(labelCt);

        textloc = new JTextField();
        textloc.setFont(new Font("Raleway", Font.PLAIN, 14));
        textloc.setBounds(300, 490, 400, 30);
        add(textloc);

        JLabel labelPin = new JLabel("Pin Code:");
        labelPin.setFont(new Font("Raleway", Font.PLAIN, 20));
        labelPin.setBounds(100, 540, 200, 30);
        add(labelPin);

        textPin = new JTextField();
        textPin.setFont(new Font("Raleway", Font.PLAIN, 14));
        textPin.setBounds(300, 540, 400, 30);
        add(textPin);


        JLabel labelState = new JLabel("State:");
        labelState.setFont(new Font("Raleway", Font.PLAIN, 20));
        labelState.setBounds(100, 590, 200, 30);
        add(labelState);

        textState = new JTextField();
        textState.setFont(new Font("Raleway", Font.PLAIN, 14));
        textState.setBounds(300, 590, 400, 30);
        add(textState);




        // Next
        next = new JButton("Next");
        next.setFont(new Font("Releway",Font.BOLD,14));
        next.setBounds(600, 680, 100, 30);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);

        // Frame setup
        getContentPane().setBackground(new Color(222, 255, 228));
        setLayout(null);
        setSize(850, 800);
        setLocation(360, 40);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Signup();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String formno = formNumber;
        String Uname = textName.getName();
        String Fname = textFname.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender = null;
        if(r1.isSelected()){
             gender = "Male";
        } else if (r2.isSelected()) {
            gender = "Female";
           }
            String email = textEmail.getText();
            String marital = null;
            if (m1.isSelected()){
                marital = "Married";
            } else if (m2.isSelected()) {
                marital = "Unmarried";
            }


            String address = textAdd.getText();
            String location = textloc.getText();
            String pin_code = textPin.getText();
            String state = textState.getText();


            try{
                if(textName.getText().equals("")){
                    JOptionPane.showMessageDialog(null,"Fill all the fields");
                }else {
                    Con con1 = new Con();
                    String q = "insert into signup values('"+formno+"','"+Uname+"','"+Fname+"','"+dob+"','"+email+"','"+gender+"','"+marital+"','"+address+"','"+location+"','"+pin_code+"','"+state+"')";
                    con1.statement.executeUpdate(q);
                    new Signup2(formno);
                    setVisible(false);
                }


            }catch (Exception E){
                E.printStackTrace();
            }




        }
}
