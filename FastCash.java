package BankManagementSystem12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    JButton b1, b2, b3, b4, b5, b6, b7;
    String formno;

    FastCash(String formno) {
        this.formno = formno;

        ImageIcon i1 = new ImageIcon(
                ClassLoader.getSystemResource("BankManagementSystem12/icon/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1550, 830, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(i2));
        background.setBounds(0, 0, 1550, 830);
        add(background);

        JLabel label = new JLabel("SELECT WITHDRAWAL AMOUNT");
        label.setBounds(445, 180, 700, 35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System", Font.BOLD, 23));
        background.add(label);

        b1 = createButton("Rs. 100", 410, 274, background);
        b2 = createButton("Rs. 500", 700, 274, background);
        b3 = createButton("Rs. 1000", 410, 318, background);
        b4 = createButton("Rs. 2000", 700, 318, background);
        b5 = createButton("Rs. 5000", 410, 362, background);
        b6 = createButton("Rs. 10000", 700, 362, background);

        b7 = new JButton("BACK");
        b7.setBounds(700, 406, 150, 35);
        b7.setBackground(new Color(65, 125, 128));
        b7.setForeground(Color.WHITE);
        b7.addActionListener(this);
        background.add(b7);

        setLayout(null);
        setSize(1550, 1080);
        setLocation(0, 0);
        setVisible(true);
    }

    private JButton createButton(String text, int x, int y, JLabel bg) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 150, 35);
        btn.setBackground(new Color(65, 125, 128));
        btn.setForeground(Color.WHITE);
        btn.addActionListener(this);
        bg.add(btn);
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b7) {
            setVisible(false);
            new Main_Class(formno);
            return;
        }

        String amount = ((JButton) e.getSource()).getText().substring(4);

        try {
            Conn c = new Conn();

            String q1 = "SELECT * FROM bank WHERE formno = ?";
            PreparedStatement ps1 = c.connection.prepareStatement(q1);
            ps1.setString(1, formno);
            ResultSet rs = ps1.executeQuery();

            int balance = 0;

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
        }
    }

    public static void main(String[] args) {
        new FastCash("1001");
    }
}