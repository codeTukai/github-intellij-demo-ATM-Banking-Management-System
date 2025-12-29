package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {

    JButton next;

    JComboBox comboBox;
    JComboBox comboBox2;
    JComboBox comboBox3;
    JComboBox comboBox4;
    JComboBox comboBox5;
    JTextField textPan;
    JTextField textAadhar;
    JTextField textMobile;
    JRadioButton c1;
    JRadioButton c2;
    JRadioButton e1;
    JRadioButton e2;

    String formno;


    Signup2(String formno) {





        // Set the window title
        super("Application Form");

        // Add the bank logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/BANK.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150, 5, 100, 100);
        add(image);
        this.formno = formno;

        JLabel l1= new JLabel("page-  2 ");
        l1.setFont(new Font("Releway",Font.BOLD,22));
        l1.setBounds(710,30,600,40);
        add(l1);

        JLabel l2= new JLabel("Additional Details :-");
        l2.setFont(new Font("Releway",Font.BOLD,22));
        l2.setBounds(300,60,600,40);
        add(l2);

        JLabel l3= new JLabel("Religion:-");
        l3.setFont(new Font("Releway",Font.BOLD,20));
        l3.setBounds(100,120,600,40);
        add(l3);

        String[] religion = {"Hindu","Muslim","Sikh","Christian","Other"};
        comboBox = new JComboBox(religion);
        comboBox.setBackground(new Color(252,208,76));
        comboBox.setFont(new Font("Releway",Font.BOLD,18 ));
        comboBox.setBounds(350,120,320,30);
        add(comboBox);

        JLabel l4= new JLabel("Catagory :-");
        l4.setFont(new Font("Releway",Font.BOLD,22));
        l4.setBounds(100,170,320,30);
        add(l4);

        String[] Catagory = {"GENERAL","OBC","SC","ST","OTHERS"};
        comboBox2 = new JComboBox(Catagory);
        comboBox2.setBackground(new Color(252,208,76));
        comboBox2.setFont(new Font("Releway",Font.BOLD,14));
        comboBox2.setBounds(350,170,320,30);
        add(comboBox2);

        JLabel l5= new JLabel("Income :-");
        l5.setFont(new Font("Releway",Font.BOLD,22));
        l5.setBounds(100,220,320,30);
        add(l5);

        String[] income = {"Null","<1,50,000","<2,50,000","upto 10,00,000","Above 10,00,000"};
        comboBox3 = new JComboBox(income);
        comboBox3.setBackground(new Color(252,208,76));
        comboBox3.setFont(new Font("Releway",Font.BOLD,14));
        comboBox3.setBounds(350,220,320,30);
        add(comboBox3);

        JLabel l6= new JLabel("Educational :-");
        l6.setFont(new Font("Releway",Font.BOLD,22));
        l6.setBounds(100,270,320,30);
        add(l6);

        String[] education = {"Non-Graduate","Graduated","Post-Graduated","Others"};
        comboBox4 = new JComboBox(education);
        comboBox4.setBackground(new Color(252,208,76));
        comboBox4.setFont(new Font("Releway",Font.BOLD,14));
        comboBox4.setBounds(350,270,320,30);
        add(comboBox4);

        JLabel l7= new JLabel("Ocupation :-");
        l7.setFont(new Font("Releway",Font.BOLD,22));
        l7.setBounds(100,320,320,30);
        add(l7);

        String[] ocupation = {"Cultivation","Student","Self-Employed","Business","Others"};
        comboBox5 = new JComboBox(ocupation);
        comboBox5.setBackground(new Color(252,208,76));
        comboBox5.setFont(new Font("Releway",Font.BOLD,14));
        comboBox5.setBounds(350,320,320,30);
        add(comboBox5);

        JLabel l8= new JLabel("Aadhar Number :-");
        l8.setFont(new Font("Releway",Font.BOLD,22));
        l8.setBounds(100,370,320,30);
        add(l8);

        textAadhar = new JTextField();
        textAadhar.setFont(new Font("Releway",Font.BOLD,22));
        textAadhar.setBounds(350,370,320,30);
        add(textAadhar);

        JLabel l9= new JLabel("PAN Number :-");
        l9.setFont(new Font("Releway",Font.BOLD,22));
        l9.setBounds(100,420,320,30);
        add(l9);

        textPan = new JTextField();
        textPan.setFont(new Font("Releway",Font.BOLD,22));
        textPan.setBounds(350,470,320,30);
        add(textPan);

        JLabel l10= new JLabel("Mobile Number :-");
        l10.setFont(new Font("Releway",Font.BOLD,22));
        l10.setBounds(100,470,320,30);
        add(l10);


        textMobile = new JTextField();
        textMobile.setFont(new Font("Releway",Font.BOLD,22));
        textMobile.setBounds(350,420,320,30);
        add(textMobile);

        JLabel l11= new JLabel("Citizenship :-");
        l11.setFont(new Font("Releway",Font.BOLD,22));
        l11.setBounds(100,520,320,30);
        add(l11);

        c1 = new JRadioButton("Yes");
        c1.setFont(new Font("Raleway", Font.BOLD,14));
        c1.setBackground(new Color(222,255,228));
        c1.setBounds(350,520,80,30);
        add(c1);

        c2 = new JRadioButton("No");
        c2.setFont(new Font("Raleway", Font.BOLD,14));
        c2.setBackground(new Color(222,255,228));
        c2.setBounds(490,520,150,30);
        add(c2);

        ButtonGroup citizenGroup = new ButtonGroup();
        citizenGroup.add(c1);
        citizenGroup.add(c2);

        JLabel l12= new JLabel("Existing Account :-");
        l12.setFont(new Font("Releway",Font.BOLD,22));
        l12.setBounds(100,570,230,30);
        add(l12);


        e1 = new JRadioButton("Yes");
        e1.setFont(new Font("Raleway", Font.BOLD,14));
        e1.setBackground(new Color(222,255,228));
        e1.setBounds(350,570,80,30);
        add(e1);

        e2 = new JRadioButton("No");
        e2.setFont(new Font("Raleway", Font.BOLD,14));
        e2.setBackground(new Color(222,255,228));
        e2.setBounds(490,570,150,30);
        add(e2);

        ButtonGroup existingGroup = new ButtonGroup();
        existingGroup.add(e1);
        existingGroup.add(e2);


        JLabel l13= new JLabel("Form No :-");
        l13.setFont(new Font("Releway",Font.BOLD,22));
        l13.setBounds(590,10,150,30);
        add(l13);

        JLabel l14= new JLabel(formno);
        l14.setFont(new Font("Releway",Font.BOLD,22));
        l14.setBounds(710,10,60,30);
        add(l14);


        next = new JButton("Next");
        next.setFont(new Font("Releway",Font.BOLD,14));
        next.setBackground(Color.WHITE);
        next.setForeground(Color.BLACK);
        next.setBounds(570,640,100,30);
        next.addActionListener(this);
        add(next);






        // Add a title label
//        JLabel label = new JLabel("Welcome to Step 2: Additional Information");
//        label.setFont(new Font("Raleway", Font.BOLD, 22));
//        label.setBounds(250, 150, 400, 40);
//        add(label);

        // Optionally, add form fields or further instructions here...

        // Set the frame layout and size
        setLayout(null);
        setSize(850, 750);
        setLocation(450, 80);
        getContentPane().setBackground(new Color(252, 208, 79));
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String rel = (String) comboBox.getSelectedItem();
        String cate = (String) comboBox2.getSelectedItem();
        String inc = (String) comboBox3.getSelectedItem();
        String edu = (String) comboBox4.getSelectedItem();
        String ocu = (String) comboBox5.getSelectedItem();

        String aadhar = textAadhar.getText();
        String pan = textPan.getText();
        String mob = textMobile.getText();


        String scitizen = "";
        if ((c1.isSelected())){
            scitizen = "Yes";
        } else if (c2.isSelected()) {
            scitizen = "No";

        }

        String eAccount = "";
        if ((e1.isSelected())){
            eAccount = "Yes";
        } else if (e2.isSelected()) {
            eAccount = "No";

        }


        try{
            if(textAadhar.getText().equals("") || textPan.getText().equals("")|| textMobile.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Fill all the fields");
            }else {
                Con c1 = new Con();
                String q = "insert into signup2 values ('"+formno+"','"+rel+"','"+cate+"','"+inc+"','"+edu+"','"+ocu+"','"+aadhar+"','"+pan+"','"+mob+"','"+scitizen+"','"+eAccount+"')";
                c1.statement.executeUpdate(q);
                new Signup3(formno);
                setVisible(false);
            }
        }catch (Exception E){
            E.printStackTrace();
        }







    }

    public static void main(String[] args) {
        new Signup2("");
    }
}
