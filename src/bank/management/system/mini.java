package bank.management.system;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class mini extends JFrame implements ActionListener {

    String pin;
    JButton exitBtn;
    JTable table;
    DefaultTableModel model;
    JLabel balanceLabel;

    public mini(String pin) {
        this.pin = pin;
        FlatLightLaf.setup();

        setTitle("Mini Statement");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(255, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(panel);

        JLabel header = new JLabel("TechCoder A.V - Mini Statement", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(header, BorderLayout.NORTH);

        // Table setup (non-editable)
        model = new DefaultTableModel(new Object[]{"Date & Time", "Type", "Amount"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table non-editable
            }
        };

        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(25);
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.setBackground(new Color(255, 235, 235));

        balanceLabel = new JLabel("Your Total Balance: $0", SwingConstants.CENTER);
        balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        bottomPanel.add(balanceLabel, BorderLayout.CENTER);

        exitBtn = new JButton("Exit");
        exitBtn.setBackground(Color.BLACK);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        exitBtn.addActionListener(this);

        bottomPanel.add(exitBtn, BorderLayout.SOUTH);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        loadMiniStatement();

        setVisible(true);
    }

    private void loadMiniStatement() {
        try {
            Connn c = new Connn();

            // Load card details for window title
            ResultSet rsCard = c.statement.executeQuery("SELECT * FROM login WHERE pin = '" + pin + "'");
            if (rsCard.next()) {
                String card = rsCard.getString("card_number");
                if (card.length() >= 16) {
                    setTitle("Mini Statement - Card: " +
                            card.substring(0, 4) + "XXXXXXXX" + card.substring(12));
                }
            }

            // Load transactions
            double balance = 0;
            ResultSet rs = c.statement.executeQuery("SELECT * FROM bank WHERE pin = '" + pin + "' ORDER BY date_time DESC");

            while (rs.next()) {
                String dateTime = rs.getString("date_time");
                String type = rs.getString("type");
                double amount = Double.parseDouble(rs.getString("amount"));

                model.addRow(new Object[]{dateTime, type, "$" + String.format("%.2f", amount)});

                if (type.equalsIgnoreCase("Deposit"))
                    balance += amount;
                else
                    balance -= amount;
            }

            balanceLabel.setText("Your Total Balance: $ " + String.format("%.2f", balance));

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading statement");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == exitBtn) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new mini("1111"); // For testing
    }
}
