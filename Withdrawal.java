package BankManagementSystem12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class Withdrawal extends JFrame implements ActionListener {

    String formno;
    JTextField textField;
    JButton b1, b2;

    Withdrawal(String formno) {
        this.formno = formno;

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("BankManagementSystem12/icon/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(i2));
        background.setBounds(0, 0, 1550, 830);
        add(background);

        JLabel label1 = new JLabel("MAXIMUM WITHDRAWAL IS RS. 10,000");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 16));
        label1.setBounds(460, 180, 400, 35);
        background.add(label1);

        JLabel label2 = new JLabel("PLEASE ENTER YOUR AMOUNT");
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 16));
        label2.setBounds(460, 220, 400, 35);
        background.add(label2);

        textField = new JTextField();
        textField.setBounds(460, 260, 320, 30);
        textField.setFont(new Font("System", Font.BOLD, 18));
        background.add(textField);

        b1 = new JButton("WITHDRAW");
        b1.setBounds(700, 362, 150, 35);
        b1.setBackground(new Color(65, 125, 128));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        background.add(b1);

        // ✅ Back Button
        b2 = new JButton("BACK");
        b2.setBounds(700, 406, 150, 35);
        b2.setBackground(new Color(65, 125, 128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        background.add(b2);

        setLayout(null);
        setSize(1550, 1080);
        setLocation(0, 0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b2) {
            setVisible(false);
            new Main_Class(formno);
            return;
        }

        if (e.getSource() == b1) {

            String amount = textField.getText();

            if (amount.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter amount");
                return;
            }

            if (!amount.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Enter valid amount");
                return;
            }

            if (Integer.parseInt(amount) > 10000) {
                JOptionPane.showMessageDialog(null, "Max limit is 10,000");
                return;
            }

            try {
                Conn c = new Conn();

                int balance = 0;

                String q1 = "SELECT * FROM bank WHERE formno = ?";
                PreparedStatement ps1 = c.connection.prepareStatement(q1);
                ps1.setString(1, formno);
                ResultSet rs = ps1.executeQuery();

                while (rs.next()) {
                    if (rs.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(rs.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }

                if (balance < Integer.parseInt(amount)) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance ");
                    return;
                }

                String q2 = "INSERT INTO bank (formno, date, type, amount) VALUES (?, ?, ?, ?)";
                PreparedStatement ps2 = c.connection.prepareStatement(q2);

                ps2.setString(1, formno);
                ps2.setString(2, new Date().toString());
                ps2.setString(3, "Withdrawal");
                ps2.setString(4, amount);

                ps2.executeUpdate();

                JOptionPane.showMessageDialog(null, "Rs. " + amount + " Debited Successfully ");

                setVisible(false);
                new Main_Class(formno);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Transaction Failed ");
            }
        }
    }

    public static void main(String[] args) {
        new Withdrawal("1001");
    }
}
