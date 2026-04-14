package BankManagementSystem12;

import javax.swing.*;
// import java.awt.*;
import java.sql.*;

public class Pin extends JFrame {

    JPasswordField newPin;
    JButton changeBtn;
    String pin;

    Pin(String pin) {
        this.pin = pin;

        setTitle("PIN Change");
        setSize(400, 250);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel l1 = new JLabel("Enter New PIN:");
        l1.setBounds(50, 50, 150, 30);
        add(l1);

        newPin = new JPasswordField();
        newPin.setBounds(200, 50, 120, 30);
        add(newPin);

        changeBtn = new JButton("Change");
        changeBtn.setBounds(120, 120, 120, 30);
        add(changeBtn);

        changeBtn.addActionListener(e -> changePin());

        setVisible(true);
    }

    private void changePin() {

        String npin = String.valueOf(newPin.getPassword());

        if (npin.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter new PIN");
            return;
        }

        try {
            Conn c = new Conn();

            // ✅ Update login table
            String q1 = "UPDATE login SET pin = ? WHERE pin = ?";
            PreparedStatement ps1 = c.connection.prepareStatement(q1);
            ps1.setString(1, npin);
            ps1.setString(2, pin);

            int result1 = ps1.executeUpdate();

            // ✅ Update signup3 table also
            String q2 = "UPDATE signup3 SET pin = ? WHERE pin = ?";
            PreparedStatement ps2 = c.connection.prepareStatement(q2);
            ps2.setString(1, npin);
            ps2.setString(2, pin);

            ps2.executeUpdate();

            if (result1 > 0) {
                JOptionPane.showMessageDialog(null, "PIN Changed Successfully ✅");
                setVisible(false);
                new Login();
            } else {
                JOptionPane.showMessageDialog(null, "Wrong Old PIN ❌");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error changing PIN ❌");
        }
    }
}