package BankManagementSystem12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
// import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {

    JRadioButton saving, current;
    JCheckBox atm, internet, mobile, declare;
    JButton submit, cancel;

    String formno;

    Signup3(String formno) {

        this.formno = formno;

        setTitle("APPLICATION FORM - PAGE 3");
        setSize(850, 750);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(200, 230, 230));

        JLabel heading = new JLabel("Page 3 : Account Details");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setBounds(200, 40, 400, 40);
        add(heading);

        saving = new JRadioButton("Saving Account");
        current = new JRadioButton("Current Account");

        saving.setBounds(100, 150, 200, 30);
        current.setBounds(300, 150, 200, 30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(saving);
        bg.add(current);

        add(saving);
        add(current);

        atm = new JCheckBox("ATM Card");
        internet = new JCheckBox("Internet Banking");
        mobile = new JCheckBox("Mobile Banking");

        atm.setBounds(100, 250, 200, 30);
        internet.setBounds(300, 250, 200, 30);
        mobile.setBounds(500, 250, 200, 30);

        add(atm);
        add(internet);
        add(mobile);

        declare = new JCheckBox("I declare all details are correct");
        declare.setBounds(100, 350, 400, 30);
        add(declare);

        submit = new JButton("Submit");
        submit.setBounds(250, 450, 100, 35);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(400, 450, 100, 35);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == submit) {

            if (!declare.isSelected()) {
                JOptionPane.showMessageDialog(null, "Please accept declaration");
                return;
            }

            String account = saving.isSelected() ? "Saving Account" : "Current Account";

            String services = "";
            if (atm.isSelected())
                services += "ATM Card, ";
            if (internet.isSelected())
                services += "Internet Banking, ";
            if (mobile.isSelected())
                services += "Mobile Banking, ";

            // 🔥 GENERATE CARD + PIN
            String card = "5040936" + (long) (Math.random() * 90000000L);
            String pin = "" + (int) (Math.random() * 9000 + 1000);

            try {
                Conn c = new Conn();

                // ✅ INSERT INTO signup3
                String query1 = "INSERT INTO signup3 (formno, account, services, card, pin) VALUES (?,?,?,?,?)";
                PreparedStatement ps1 = c.connection.prepareStatement(query1);

                ps1.setString(1, formno);
                ps1.setString(2, account);
                ps1.setString(3, services);
                ps1.setString(4, card);
                ps1.setString(5, pin);

                ps1.executeUpdate();

                // ✅ INSERT INTO login TABLE (IMPORTANT FIX)
                String query2 = "INSERT INTO login (card_no, pin) VALUES (?, ?)";
                PreparedStatement ps2 = c.connection.prepareStatement(query2);

                ps2.setString(1, card);
                ps2.setString(2, pin);

                ps2.executeUpdate();

                // ✅ SHOW DETAILS
                JOptionPane.showMessageDialog(null,
                        "Account Created Successfully\n\nCard No: " + card + "\nPIN: " + pin);

                new Login().setVisible(true);
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error ❌");
            }
        }

        if (e.getSource() == cancel) {
            System.exit(0);
        }
    }
}