package bank.management.system;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import javax.xml.crypto.Data;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {


    JButton b1,b2,b3,b4,b5,b6,b7;
    String pin;
    FastCash(String pin){
        this.pin = pin;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/ATM.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1550, 830);
        add(l3);


        JLabel label = new JLabel("SELECT WITHDRAWAL AMOUNT");
        label.setBounds(430,180,700,35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Releway",Font.BOLD,28));
        l3.add(label);

        b1 = new JButton("RS. 100");
        b1.setForeground(Color.white);
        b1.setBackground(new Color(65,125,128));
        b1.setBounds(390,390,150,25);
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("RS. 500");
        b2.setForeground(Color.white);
        b2.setBackground(new Color(65,125,128));
        b2.setBounds(710,390,150,25);
        b2.addActionListener(this);
        l3.add(b2);

        b3 = new JButton("RS. 1000");
        b3.setForeground(Color.white);
        b3.setBackground(new Color(65,125,128));
        b3.setBounds(390,430,150,25);
        b3.addActionListener(this);
        l3.add(b3);

        b4 = new JButton("RS. 2000");
        b4.setForeground(Color.white);
        b4.setBackground(new Color(65,125,128));
        b4.setBounds(710,430,150,25);
        b4.addActionListener(this);
        l3.add(b4);

        b5 = new JButton("RS. 5000");
        b5.setForeground(Color.white);
        b5.setBackground(new Color(65,125,128));
        b5.setBounds(390,470,150,25);
        b5.addActionListener(this);
        l3.add(b5);

        b6= new JButton("RS. 10000");
        b6.setForeground(Color.white);
        b6.setBackground(new Color(65,125,128));
        b6.setBounds(710,470,150,25);
        b6.addActionListener(this);
        l3.add(b6);

        b7 = new JButton("BACK");
        b7.setForeground(Color.white);
        b7.setBackground(new Color(65,125,128));
        b7.setBounds(710,510,150,25);
        b7.addActionListener(this);
        l3.add(b7);





        setLayout(null);
        setSize(1550,1080);
        setUndecorated(true);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b7) {
            setVisible(false);
            new main_Class(pin);
        } else {
            String amount = ((JButton) e.getSource()).getText().substring(4);
            Con c = new Con();
            Date date = new Date();

            try {
                ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '" + pin + "'");
                int balance = 0;

                while (resultSet.next()) {
                    if (resultSet.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(resultSet.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(resultSet.getString("amount")); // Fixing balance deduction
                    }
                }

                if (balance < Integer.parseInt(amount)) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }

                c.statement.executeUpdate("insert into bank values ('" + pin + "', '" + date + "', 'withdrawal', '" + amount + "')");
                JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully");

            } catch (Exception ex) {
                ex.printStackTrace();
            }

            setVisible(false);
            new main_Class(pin);
        }
    }


    public static void main(String[] args) {
        new FastCash("");
    }
}
