package bank.management.system;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main_Class extends JFrame implements ActionListener {

    JButton depositBtn, withdrawBtn, fastCashBtn, miniStatementBtn, pinChangeBtn, balanceBtn, exitBtn;
    String pin;

    public main_Class(String pin) {
        this.pin = pin;
        FlatLightLaf.setup();

        setTitle("ATM Dashboard");
        setSize(600, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(25, 118, 210)); // Modern blue
        panel.setLayout(new GridBagLayout());
        add(panel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 18, 12, 18);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel header = new JLabel("Select Your Transaction");
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(header, gbc);

        gbc.gridwidth = 1;

        depositBtn = createButton("Deposit", gbc, 0, 1, panel);
        withdrawBtn = createButton("Cash Withdraw", gbc, 1, 1, panel);

        fastCashBtn = createButton("Fast Cash", gbc, 0, 2, panel);
        miniStatementBtn = createButton("Mini Statement", gbc, 1, 2, panel);

        pinChangeBtn = createButton("PIN Change", gbc, 0, 3, panel);
        balanceBtn = createButton("Balance Enquiry", gbc, 1, 3, panel);

        // Exit button centered
        gbc.gridwidth = 2;
        exitBtn = createButton("Exit", gbc, 0, 4, panel);

        setVisible(true);
    }

    private JButton createButton(String text, GridBagConstraints gbc, int x, int y, JPanel panel) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(new Color(0, 105, 217));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        gbc.gridx = x;
        gbc.gridy = y;

        panel.add(button, gbc);
        button.addActionListener(this);
        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == depositBtn) {
            new Deposit(pin);
            setVisible(false);
        } else if (e.getSource() == withdrawBtn) {
            new Withdrawl(pin);
            setVisible(false);
        } else if (e.getSource() == fastCashBtn) {
            new FastCash(pin);
            setVisible(false);
        } else if (e.getSource() == miniStatementBtn) {
            new mini(pin);
        } else if (e.getSource() == pinChangeBtn) {
            new Pin(pin);
            setVisible(false);
        } else if (e.getSource() == balanceBtn) {
            new BalanceEnquriy(pin);
            setVisible(false);
        } else if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new main_Class("");
    }
}
