package BankManagementSystem12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Mini extends JFrame implements ActionListener {

    String formno;
    JButton button;

    Mini(String formno) {
        this.formno = formno;

        getContentPane().setBackground(new Color(255, 204, 204));
        setSize(400, 600);
        setLocation(20, 20);
        setLayout(null);

        JLabel label1 = new JLabel();
        label1.setBounds(20, 140, 350, 200);
        add(label1);

        JLabel label2 = new JLabel("ATM Mini Statement");
        label2.setFont(new Font("System", Font.BOLD, 15));
        label2.setBounds(130, 20, 200, 20);
        add(label2);

        JLabel label3 = new JLabel();
        label3.setBounds(20, 80, 300, 20);
        add(label3);

        JLabel label4 = new JLabel();
        label4.setBounds(20, 400, 300, 20);
        add(label4);

        try {
            Conn c = new Conn();

            String q1 = "SELECT card FROM signup3 WHERE formno = ?";
            PreparedStatement ps1 = c.connection.prepareStatement(q1);
            ps1.setString(1, formno);
            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                String card = rs1.getString("card");
                label3.setText("Card: " + card.substring(0, 4) + "XXXXXXXX" + card.substring(12));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            int balance = 0;
            Conn c = new Conn();

            String q2 = "SELECT * FROM bank WHERE formno = ?";
            PreparedStatement ps2 = c.connection.prepareStatement(q2);
            ps2.setString(1, formno);
            ResultSet rs2 = ps2.executeQuery();

            String text = "<html>";

            while (rs2.next()) {

                text += rs2.getString("date") + " &nbsp;&nbsp; "
                        + rs2.getString("type") + " &nbsp;&nbsp; "
                        + rs2.getString("amount") + "<br><br>";

                if (rs2.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs2.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs2.getString("amount"));
                }
            }

            text += "</html>";
            label1.setText(text);

            label4.setText("Total Balance: ₹ " + balance);

        } catch (Exception e) {
            e.printStackTrace();
        }

        button = new JButton("Exit");
        button.setBounds(20, 500, 100, 25);
        button.addActionListener(this);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        add(button);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
    }

    public static void main(String[] args) {
        new Mini("1001");
    }
}
