package bank.management.system;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    JButton b1, b2, b3, b4, b5, b6, b7;
    String pin;

    public FastCash(String pin) {
        this.pin = pin;

        FlatLightLaf.setup();
        setTitle("Fast Cash Withdrawal");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 144, 255));
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel("Select Withdrawal Amount:");
        label.setBounds(150, 30, 400, 30);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 20));
        panel.add(label);

        // Create buttons
        b1 = createButton("$100", 100, 100);
        b2 = createButton("$500", 300, 100);
        b3 = createButton("$1000", 100, 160);
        b4 = createButton("$2000", 300, 160);
        b5 = createButton("$5000", 100, 220);
        b6 = createButton("$10000", 300, 220);
        b7 = createButton("BACK", 200, 300, new Color(220, 53, 69));

        panel.add(b1);
        panel.add(b2);
        panel.add(b3);
        panel.add(b4);
        panel.add(b5);
        panel.add(b6);
        panel.add(b7);

        setVisible(true);
    }

    private JButton createButton(String text, int x, int y) {
        return createButton(text, x, y, new Color(0, 123, 255));
    }

    private JButton createButton(String text, int x, int y, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 150, 40);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.addActionListener(this);
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b7) {
            // Back button
            setVisible(false);
            new main_Class(pin);
            return;
        }

        String amountStr = ((JButton) e.getSource()).getText().replaceAll("[^0-9]", "");
        double withdrawAmount = Double.parseDouble(amountStr);

        Connn c = new Connn(); // Ensure Connn has public Connection con
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formattedDate = sdf.format(date);

        try {
            // Calculate current balance
            ResultSet rs = c.statement.executeQuery("SELECT * FROM bank WHERE pin='" + pin + "'");
            double balance = 0;

            while (rs.next()) {
                double dbAmount = Double.parseDouble(rs.getString("amount"));
                String type = rs.getString("type");
                balance += type.equals("Deposit") ? dbAmount : -dbAmount;
            }

            if (balance < withdrawAmount) {
                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;
            }

            // Insert withdrawal using PreparedStatement
            String query = "INSERT INTO bank (pin, date_time, type, amount) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = c.con.prepareStatement(query);
            pst.setString(1, pin);
            pst.setString(2, formattedDate);
            pst.setString(3, "Withdraw");
            pst.setDouble(4, withdrawAmount);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "$" + withdrawAmount + " Debited Successfully");

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurred: " + ex.getMessage());
        }

        setVisible(false);
        new main_Class(pin);
    }

    public static void main(String[] args) {
        new FastCash("1234"); // Example PIN
    }
}
