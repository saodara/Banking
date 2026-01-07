package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    String pin;
    JTextField amountField;
    JButton depositBtn, backBtn;

    public Deposit(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_DEFAULT);
        JLabel bg = new JLabel(new ImageIcon(i2));
        bg.setBounds(0, 0, 1550, 830);
        add(bg);
        setLayout(null);

        JLabel text = new JLabel("ENTER DEPOSIT AMOUNT");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(460, 220, 400, 35);
        bg.add(text);

        amountField = new JTextField();
        amountField.setBounds(460, 260, 320, 25);
        amountField.setFont(new Font("Raleway", Font.BOLD, 22));
        amountField.setBackground(new Color(65, 125, 128));
        amountField.setForeground(Color.WHITE);
        bg.add(amountField);

        depositBtn = new JButton("DEPOSIT");
        depositBtn.setBounds(700, 362, 150, 35);
        depositBtn.addActionListener(this);
        depositBtn.setBackground(new Color(65, 125, 128));
        depositBtn.setForeground(Color.WHITE);
        bg.add(depositBtn);

        backBtn = new JButton("BACK");
        backBtn.setBounds(700, 406, 150, 35);
        backBtn.setBackground(new Color(65, 125, 128));
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        bg.add(backBtn);

        setSize(1550, 1080);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == depositBtn) {
            String amountText = amountField.getText().trim();
            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter the amount to deposit.");
                return;
            }

            double amount;
            try {
                amount = Double.parseDouble(amountText);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Enter a valid number.");
                return;
            }

            try {
                Connn c = new Connn();
                String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

                c.statement.executeUpdate("INSERT INTO bank VALUES('" + pin + "', '" + date + "', 'Deposit', '" + amount + "')");

                JOptionPane.showMessageDialog(null, "$" + amount + " deposited successfully.");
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
        new Deposit("");
    }
}
