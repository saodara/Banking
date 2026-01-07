package bank.management.system;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Signup2 extends JFrame implements ActionListener {

    JComboBox<String> comboReligion, comboCategory, comboIncome, comboEducation, comboOccupation;
    JTextField textPan, textAadhar;
    JRadioButton rSeniorYes, rSeniorNo, rExistingYes, rExistingNo;
    JButton next;
    String formNo;

    public Signup2(String formNo) {
        super("Bank Application Form - Page 2");

        this.formNo = formNo;

        // Modern UI
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel header = new JLabel("Bank Application Form - Page 2: Additional Details");
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(header, gbc);

        gbc.gridwidth = 1;

        // Religion (English + Buddhism)
        gbc.gridy++;
        add(new JLabel("Religion:"), gbc);
        comboReligion = new JComboBox<>(new String[]{"Hindu", "Muslim", "Sikh", "Christian", "Buddhism", "Other"});
        comboReligion.setBackground(new Color(252, 208, 76));
        gbc.gridx = 1;
        add(comboReligion, gbc);

        // Category (Neutral)
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Category:"), gbc);
        comboCategory = new JComboBox<>(new String[]{"General", "Business", "Professional", "Other"});
        comboCategory.setBackground(new Color(252, 208, 76));
        gbc.gridx = 1;
        add(comboCategory, gbc);

        // Income
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Annual Income:"), gbc);
        comboIncome = new JComboBox<>(new String[]{"None", "< 50,000", "< 100,000", "< 500,000", "< 1,000,000", "Above 1,000,000"});
        comboIncome.setBackground(new Color(252, 208, 76));
        gbc.gridx = 1;
        add(comboIncome, gbc);

        // Education
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Educational Qualification:"), gbc);
        comboEducation = new JComboBox<>(new String[]{"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Other"});
        comboEducation.setBackground(new Color(252, 208, 76));
        gbc.gridx = 1;
        add(comboEducation, gbc);

        // Occupation
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Occupation:"), gbc);
        comboOccupation = new JComboBox<>(new String[]{"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"});
        comboOccupation.setBackground(new Color(252, 208, 76));
        gbc.gridx = 1;
        add(comboOccupation, gbc);

        // PAN / Tax ID
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("PAN / Tax ID:"), gbc);
        textPan = new JTextField(20);
        gbc.gridx = 1;
        add(textPan, gbc);

        // National ID
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("National ID Number:"), gbc);
        textAadhar = new JTextField(20);
        gbc.gridx = 1;
        add(textAadhar, gbc);

        // Senior Citizen
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Senior Citizen:"), gbc);
        JPanel seniorPanel = new JPanel();
        rSeniorYes = new JRadioButton("Yes");
        rSeniorNo = new JRadioButton("No");
        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(rSeniorYes);
        seniorGroup.add(rSeniorNo);
        seniorPanel.add(rSeniorYes);
        seniorPanel.add(rSeniorNo);
        gbc.gridx = 1;
        add(seniorPanel, gbc);

        // Existing Account
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Existing Account:"), gbc);
        JPanel existingPanel = new JPanel();
        rExistingYes = new JRadioButton("Yes");
        rExistingNo = new JRadioButton("No");
        ButtonGroup existingGroup = new ButtonGroup();
        existingGroup.add(rExistingYes);
        existingGroup.add(rExistingNo);
        existingPanel.add(rExistingYes);
        existingPanel.add(rExistingNo);
        gbc.gridx = 1;
        add(existingPanel, gbc);

        // Form No display
        gbc.gridx = 0;
        gbc.gridy++;
        add(new JLabel("Form No:"), gbc);
        JLabel lblFormNo = new JLabel(formNo);
        gbc.gridx = 1;
        add(lblFormNo, gbc);

        // Next button
        gbc.gridx = 1;
        gbc.gridy++;
        next = new JButton("Next");
        next.addActionListener(this);
        add(next, gbc);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String religion = (String) comboReligion.getSelectedItem();
        String category = (String) comboCategory.getSelectedItem();
        String income = (String) comboIncome.getSelectedItem();
        String education = (String) comboEducation.getSelectedItem();
        String occupation = (String) comboOccupation.getSelectedItem();

        String pan = textPan.getText().trim();
        String nationalId = textAadhar.getText().trim();

        String senior = rSeniorYes.isSelected() ? "Yes" : rSeniorNo.isSelected() ? "No" : "";
        String existing = rExistingYes.isSelected() ? "Yes" : rExistingNo.isSelected() ? "No" : "";

        if (pan.isEmpty() || nationalId.isEmpty() || senior.isEmpty() || existing.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        if (pan.length() != 10) {
            JOptionPane.showMessageDialog(this, "PAN / Tax ID must be 10 characters.");
            return;
        }

        if (nationalId.length() != 12 || !nationalId.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "National ID number must be 12 digits.");
            return;
        }

        try {
            Connn c = new Connn();
            String query = "INSERT INTO Signuptwo VALUES('" + formNo + "', '" + religion + "', '" + category + "', '" +
                    income + "', '" + education + "', '" + occupation + "', '" + pan + "', '" + nationalId + "', '" +
                    senior + "', '" + existing + "')";
            c.statement.executeUpdate(query);

            JOptionPane.showMessageDialog(this, "Details saved successfully.");
            new Signup3(formNo);  // Move to page 3
            setVisible(false);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Signup2("1234"); // example form number
    }
}
