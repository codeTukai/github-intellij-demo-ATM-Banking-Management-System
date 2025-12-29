package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Mini extends JFrame implements ActionListener {
    String pin;
    JButton button;

    Mini(String pin) {
        this.pin = pin;

        setLayout(null);
        setSize(400, 600);
        setLocation(20, 20);
        setUndecorated(true);
        getContentPane().setBackground(new Color(255, 204, 204));

        JLabel label1 = new JLabel("<html>");
        label1.setBounds(20, 140, 400, 200);
        add(label1);

        JLabel label2 = new JLabel("Bank Statement");
        label2.setFont(new Font("Raleway", Font.BOLD, 15));
        label2.setBounds(150, 20, 200, 20);
        add(label2);

        JLabel label3 = new JLabel();
        label3.setBounds(20, 80, 300, 20);
        add(label3);

        JLabel label4 = new JLabel();
        label4.setBounds(20, 400, 300, 20);
        add(label4);

        try {
            Con c = new Con();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM login WHERE pin = '" + pin + "'");
            while (resultSet.next()) {
                label3.setText("Card Number: " + resultSet.getString("card_number").substring(0, 4) +
                        " XXXXXXXX " + resultSet.getString("card_number").substring(12));
            }
            resultSet.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            int balance = 0;
            Con c = new Con();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "'");
            StringBuilder statement = new StringBuilder("<html>");

            while (resultSet.next()) {
                statement.append(resultSet.getString("date"))
                        .append(" &nbsp; &nbsp; &nbsp; ")
                        .append(resultSet.getString("type"))
                        .append(" &nbsp; &nbsp; ")
                        .append(resultSet.getString("amount"))
                        .append("<br>");

                if (resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                } else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }
            statement.append("</html>");
            label1.setText(statement.toString());
            label4.setText("Your Total Balance is Rs " + balance);

            resultSet.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        button = new JButton("Exit");
        button.setBounds(20, 500, 100, 25);
        button.addActionListener(this);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        add(button);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new Mini("");
    }
}
