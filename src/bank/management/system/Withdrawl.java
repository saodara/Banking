package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Withdrawl extends JFrame implements ActionListener {

    String pin;
    JTextField amountField;
    JButton withdrawBtn, backBtn;

    public Withdrawl(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        JLabel bgLabel = new JLabel(new ImageIcon(i2));
        bgLabel.setBounds(0, 0, 1550, 830);
        add(bgLabel);
        setLayout(null);

        JLabel label1 = new JLabel("MAXIMUM WITHDRAWAL IS $10,000");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 16));
        label1.setBounds(460, 180, 700, 35);
        bgLabel.add(label1);

        JLabel label2 = new JLabel("PLEASE ENTER YOUR AMOUNT");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 16));
        label2.setBounds(460, 220, 400, 35);
        bgLabel.add(label2);

        amountField = new JTextField();
        amountField.setBackground(new Color(65, 125, 128));
        amountField.setForeground(Color.WHITE);
        amountField.setBounds(460, 260, 320, 25);
        amountField.setFont(new Font("Raleway", Font.BOLD, 22));
        bgLabel.add(amountField);

        withdrawBtn = new JButton("WITHDRAW");
        withdrawBtn.setBounds(700, 362, 150, 35);
        withdrawBtn.setBackground(new Color(65, 125, 128));
        withdrawBtn.setForeground(Color.WHITE);
        withdrawBtn.addActionListener(this);
        bgLabel.add(withdrawBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(700, 406, 150, 35);
        backBtn.setBackground(new Color(65, 125, 128));
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        bgLabel.add(backBtn);

        setSize(1550, 1080);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == withdrawBtn) {

            String amountText = amountField.getText().trim();
            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw.");
                return;
            }

            double amount;
            try {
                amount = Double.parseDouble(amountText);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Enter a valid numeric amount.");
                return;
            }

            if (amount > 10000) {
                JOptionPane.showMessageDialog(null, "Maximum withdrawal limit is $10,000.");
                return;
            }

            try {
                Connn c = new Connn();
                ResultSet rs = c.statement.executeQuery("SELECT * FROM bank WHERE pin='" + pin + "'");
                double balance = 0;

                while (rs.next()) {
                    double amt = Double.parseDouble(rs.getString("amount"));
                    if (rs.getString("type").equals("Deposit")) balance += amt;
                    else balance -= amt;
                }

                if (balance < amount) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance.");
                    return;
                }

                String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
                c.statement.executeUpdate("INSERT INTO bank VALUES('" + pin + "', '" + date + "', 'Withdraw', '" + amount + "')");

                JOptionPane.showMessageDialog(null, "$" + amount + " withdrawn successfully.");
                setVisible(false);
                new main_Class(pin);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage());
            }

        } else if (e.getSource() == backBtn) {
            setVisible(false);
            new main_Class(pin);
        }
    }

    public static void main(String[] args) {
        new Withdrawl("");
    }
}
