package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquriy extends JFrame implements ActionListener {

    String pin;
    JLabel label2;
    JButton b1;

    public BalanceEnquriy(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        JLabel bg = new JLabel(new ImageIcon(i2));
        bg.setBounds(0, 0, 1550, 830);
        add(bg);

        JLabel label1 = new JLabel("Your Current Balance is $");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 22));
        label1.setBounds(430, 180, 400, 35);
        bg.add(label1);

        label2 = new JLabel("");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 22));
        label2.setBounds(430, 220, 400, 35);
        bg.add(label2);

        b1 = new JButton("BACK");
        b1.setBounds(700, 406, 150, 35);
        b1.setBackground(new Color(65, 125, 128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        bg.add(b1);

        // FIXED BALANCE CALCULATION
        double balance = 0;

        try {
            Connn c = new Connn();
            ResultSet rs = c.statement.executeQuery("SELECT * FROM bank WHERE pin='" + pin + "'");

            while (rs.next()) {
                double amount = Double.parseDouble(rs.getString("amount"));

                if (rs.getString("type").equals("Deposit")) {
                    balance += amount;
                } else {
                    balance -= amount;
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Show balance with 2 decimal places
        label2.setText(String.format("%.2f", balance));

        setLayout(null);
        setSize(1550, 1080);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new main_Class(pin);
    }

    public static void main(String[] args) {
        new BalanceEnquriy("");
    }
}
