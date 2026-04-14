package BankManagementSystem12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField cardField;
    JPasswordField pinField;
    JButton loginBtn, clearBtn, signupBtn, exitBtn, togglePinBtn;

    boolean isVisible = false;

    Login() {

        setTitle("Bank Management System");
        setSize(800, 480);
        setLayout(null);
        setLocationRelativeTo(null);

        // 🔹 BACKGROUND IMAGE
        ImageIcon bgIcon = new ImageIcon(
                "C:\\Users\\Administrator\\Desktop\\shubham.java\\BankManagementSystem12\\icon\\backbg.png");
        Image bgImg = bgIcon.getImage().getScaledInstance(800, 480, Image.SCALE_DEFAULT);
        JLabel bg = new JLabel(new ImageIcon(bgImg));
        bg.setBounds(0, 0, 800, 480);
        add(bg);

        // 🔹 BANK LOGO (TOP CENTER)
        ImageIcon bankIcon = new ImageIcon(
                "C:\\Users\\Administrator\\Desktop\\shubham.java\\BankManagementSystem12\\icon\\bank.png");
        Image bankImg = bankIcon.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        JLabel bankLabel = new JLabel(new ImageIcon(bankImg));
        bankLabel.setBounds(350, 20, 100, 100);
        bg.add(bankLabel);

        // 🔹 HEADING
        JLabel heading = new JLabel("WELCOME TO ATM");
        heading.setBounds(260, 120, 300, 40);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        bg.add(heading);

        // 🔹 CARD NUMBER
        JLabel cardLabel = new JLabel("Card No:");
        cardLabel.setBounds(200, 180, 100, 30);
        cardLabel.setForeground(Color.WHITE);
        cardLabel.setFont(new Font("Arial", Font.BOLD, 14));
        bg.add(cardLabel);

        cardField = new JTextField();
        cardField.setBounds(300, 180, 200, 30);
        bg.add(cardField);

        // 🔹 PIN
        JLabel pinLabel = new JLabel("PIN:");
        pinLabel.setBounds(200, 230, 100, 30);
        pinLabel.setForeground(Color.WHITE);
        pinLabel.setFont(new Font("Arial", Font.BOLD, 14));
        bg.add(pinLabel);

        pinField = new JPasswordField();
        pinField.setBounds(300, 230, 200, 30);
        bg.add(pinField);

        // 👁 SHOW / HIDE BUTTON
        togglePinBtn = new JButton("SHOW");
        togglePinBtn.setBounds(510, 230, 80, 30);
        bg.add(togglePinBtn);

        // 🔹 BUTTONS
        loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(200, 290, 100, 30);
        bg.add(loginBtn);

        clearBtn = new JButton("CLEAR");
        clearBtn.setBounds(320, 290, 100, 30);
        bg.add(clearBtn);

        signupBtn = new JButton("SIGNUP");
        signupBtn.setBounds(440, 290, 100, 30);
        bg.add(signupBtn);

        exitBtn = new JButton("EXIT");
        exitBtn.setBounds(320, 330, 100, 30);
        bg.add(exitBtn);

        // 🔹 CARD IMAGE (BOTTOM RIGHT)
        ImageIcon cardIcon = new ImageIcon(
                "C:\\Users\\Administrator\\Desktop\\shubham.java\\BankManagementSystem12\\icon\\card.png");
        Image cardImg = cardIcon.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
        JLabel cardLabelImg = new JLabel(new ImageIcon(cardImg));
        cardLabelImg.setBounds(650, 320, 120, 120);
        bg.add(cardLabelImg);

        // 🔹 ACTIONS
        loginBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        signupBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        togglePinBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == loginBtn) {
            login();
        }

        else if (ae.getSource() == clearBtn) {
            cardField.setText("");
            pinField.setText("");
        }

        else if (ae.getSource() == signupBtn) {
            setVisible(false);
            new Signup().setVisible(true);
        }

        else if (ae.getSource() == exitBtn) {
            System.exit(0);
        }

        // 👁 SHOW / HIDE PIN
        else if (ae.getSource() == togglePinBtn) {
            if (isVisible) {
                pinField.setEchoChar('*');
                togglePinBtn.setText("SHOW");
                isVisible = false;
            } else {
                pinField.setEchoChar((char) 0);
                togglePinBtn.setText("HIDE");
                isVisible = true;
            }
        }
    }

    private void login() {
        String card = cardField.getText();
        String pin = String.valueOf(pinField.getPassword());

        try {
            Conn c = new Conn(); // ✅ SAME CONNECTION

            String q = "SELECT * FROM login WHERE card_no=? AND pin=?";
            PreparedStatement ps = c.connection.prepareStatement(q);

            ps.setString(1, card);
            ps.setString(2, pin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Login Successful");
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Card or PIN");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}