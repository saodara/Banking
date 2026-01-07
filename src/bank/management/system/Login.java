package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JLabel label1, label2, label3;
    JTextField textFieldCard;
    JPasswordField passwordFieldPin;
    JButton buttonSignIn, buttonClear, buttonSignUp;

    public Login() {
        super("Bank Management System");

        // Top image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(350, 10, 100, 100);
        add(image);

        // Bottom image
        ImageIcon ii1 = new ImageIcon(ClassLoader.getSystemResource("icon/card.png"));
        Image ii2 = ii1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel iimage = new JLabel(new ImageIcon(ii2));
        iimage.setBounds(630, 350, 100, 100);
        add(iimage);

        // Labels
        label1 = new JLabel("WELCOME TO ATM");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("AvantGarde", Font.BOLD, 38));
        label1.setBounds(230, 125, 450, 40);
        add(label1);

        label2 = new JLabel("Card No:");
        label2.setFont(new Font("Raleway", Font.BOLD, 28));
        label2.setForeground(Color.WHITE);
        label2.setBounds(150, 190, 200, 30);
        add(label2);

        textFieldCard = new JTextField(15);
        textFieldCard.setBounds(325, 190, 230, 30);
        textFieldCard.setFont(new Font("Arial", Font.BOLD, 14));
        add(textFieldCard);

        label3 = new JLabel("PIN: ");
        label3.setFont(new Font("Raleway", Font.BOLD, 28));
        label3.setForeground(Color.WHITE);
        label3.setBounds(150, 250, 200, 30);
        add(label3);

        passwordFieldPin = new JPasswordField(15);
        passwordFieldPin.setBounds(325, 250, 230, 30);
        passwordFieldPin.setFont(new Font("Arial", Font.BOLD, 14));
        add(passwordFieldPin);

        // Buttons
        buttonSignIn = new JButton("SIGN IN");
        buttonSignIn.setFont(new Font("Arial", Font.BOLD, 14));
        buttonSignIn.setForeground(Color.WHITE);
        buttonSignIn.setBackground(Color.BLACK);
        buttonSignIn.setBounds(300, 300, 100, 30);
        buttonSignIn.addActionListener(this);
        add(buttonSignIn);

        buttonClear = new JButton("CLEAR");
        buttonClear.setFont(new Font("Arial", Font.BOLD, 14));
        buttonClear.setForeground(Color.WHITE);
        buttonClear.setBackground(Color.BLACK);
        buttonClear.setBounds(430, 300, 100, 30);
        buttonClear.addActionListener(this);
        add(buttonClear);

        buttonSignUp = new JButton("SIGN UP");
        buttonSignUp.setFont(new Font("Arial", Font.BOLD, 14));
        buttonSignUp.setForeground(Color.WHITE);
        buttonSignUp.setBackground(Color.BLACK);
        buttonSignUp.setBounds(300, 350, 230, 30);
        buttonSignUp.addActionListener(this);
        add(buttonSignUp);

        // Background
        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2 = iii1.getImage().getScaledInstance(850, 480, Image.SCALE_DEFAULT);
        JLabel iiimage = new JLabel(new ImageIcon(iii2));
        iiimage.setBounds(0, 0, 850, 480);
        add(iiimage);

        setLayout(null);
        setSize(850, 480);
        setLocation(450, 200);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            Connn c = new Connn();

            if (e.getSource() == buttonSignIn) {
                String cardNo = textFieldCard.getText();
                String pin = new String(passwordFieldPin.getPassword());

                String query = "SELECT * FROM login WHERE card_number = ? AND pin = ?";
                PreparedStatement pst = c.con.prepareStatement(query);
                pst.setString(1, cardNo);
                pst.setString(2, pin);

                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    setVisible(false);
                    new main_Class(pin);
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect Card Number or PIN");
                }

            } else if (e.getSource() == buttonClear) {
                textFieldCard.setText("");
                passwordFieldPin.setText("");

            } else if (e.getSource() == buttonSignUp) {
                setVisible(false);
                new Signup();
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error connecting to database");
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
