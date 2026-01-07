package bank.management.system;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {

    JRadioButton rSaving, rFixed, rCurrent, rRecurring;
    JCheckBox cATM, cInternet, cMobile, cEmail, cCheque, cEStatement;
    JButton submitBtn, cancelBtn;
    String formNo;

    public Signup3(String formNo) {
        super("Application Form - Page 3");

        this.formNo = formNo;

        // FlatLaf modern theme
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel header = new JLabel("Application Form - Page 3: Account Details");
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(header, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;

        // Account Type
        add(new JLabel("Account Type:"), gbc);
        JPanel accountPanel = new JPanel();
        accountPanel.setBackground(Color.WHITE);
        rSaving = new JRadioButton("Saving Account");
        rFixed = new JRadioButton("Fixed Deposit Account");
        rCurrent = new JRadioButton("Current Account");
        rRecurring = new JRadioButton("Recurring Deposit Account");
        ButtonGroup group = new ButtonGroup();
        group.add(rSaving);
        group.add(rFixed);
        group.add(rCurrent);
        group.add(rRecurring);
        accountPanel.add(rSaving);
        accountPanel.add(rFixed);
        accountPanel.add(rCurrent);
        accountPanel.add(rRecurring);
        gbc.gridx = 1;
        add(accountPanel, gbc);

        // Card Number and PIN info
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Card Number:"), gbc);
        gbc.gridx = 1;
        add(new JLabel("XXXX-XXXX-XXXX-4841"), gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("PIN:"), gbc);
        gbc.gridx = 1;
        add(new JLabel("XXXX"), gbc);

        // Services Required
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Services Required:"), gbc);
        JPanel servicePanel = new JPanel();
        servicePanel.setBackground(Color.WHITE);
        cATM = new JCheckBox("ATM Card");
        cInternet = new JCheckBox("Internet Banking");
        cMobile = new JCheckBox("Mobile Banking");
        cEmail = new JCheckBox("Email Alerts");
        cCheque = new JCheckBox("Cheque Book");
        cEStatement = new JCheckBox("E-Statement");
        servicePanel.add(cATM);
        servicePanel.add(cInternet);
        servicePanel.add(cMobile);
        servicePanel.add(cEmail);
        servicePanel.add(cCheque);
        servicePanel.add(cEStatement);
        gbc.gridx = 1;
        add(servicePanel, gbc);

        // Declaration
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JCheckBox declaration = new JCheckBox("I hereby declare that the above details are correct.", true);
        add(declaration, gbc);
        gbc.gridwidth = 1;

        // Form No
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Form No:"), gbc);
        gbc.gridx = 1;
        add(new JLabel(formNo), gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy++;
        submitBtn = new JButton("Submit");
        submitBtn.addActionListener(this);
        add(submitBtn, gbc);

        gbc.gridx = 1;
        cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(this);
        add(cancelBtn, gbc);

        getContentPane().setBackground(Color.WHITE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitBtn) {

            String accountType = null;
            if (rSaving.isSelected()) accountType = "Saving Account";
            else if (rFixed.isSelected()) accountType = "Fixed Deposit Account";
            else if (rCurrent.isSelected()) accountType = "Current Account";
            else if (rRecurring.isSelected()) accountType = "Recurring Deposit Account";

            if (accountType == null) {
                JOptionPane.showMessageDialog(this, "Please select an account type.");
                return;
            }

            StringBuilder facilities = new StringBuilder();
            if (cATM.isSelected()) facilities.append("ATM Card ");
            if (cInternet.isSelected()) facilities.append("Internet Banking ");
            if (cMobile.isSelected()) facilities.append("Mobile Banking ");
            if (cEmail.isSelected()) facilities.append("Email Alerts ");
            if (cCheque.isSelected()) facilities.append("Cheque Book ");
            if (cEStatement.isSelected()) facilities.append("E-Statement ");

            // Random card number and PIN generation
            Random ran = new Random();
            long cardNo = Math.abs((ran.nextLong() % 9000000000000000L) + 1000000000000000L);
            int pin = ran.nextInt(9000) + 1000;

            try {
                Connn c = new Connn();
                String q1 = "INSERT INTO signupthree VALUES('" + formNo + "', '" + accountType + "', '" + cardNo + "', '" + pin + "', '" + facilities.toString().trim() + "')";
                String q2 = "INSERT INTO login VALUES('" + formNo + "', '" + cardNo + "', '" + pin + "')";
                c.statement.executeUpdate(q1);
                c.statement.executeUpdate(q2);

                JOptionPane.showMessageDialog(this, "Card Number: " + cardNo + "\nPIN: " + pin);
                new Deposit(String.valueOf(pin));
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }

        } else if (e.getSource() == cancelBtn) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Signup3("1234");
    }
}
