package BankManagementSystem12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {

    JTextField nameField, fnameField, emailField, addressField, cityField, stateField, pinField;
    JRadioButton male, female, married, unmarried, other;
    JDateChooser dateChooser;
    JButton nextBtn;

    JLabel formNoLabel; // 👈 FORM NUMBER LABEL
    String formno; // 👈 STORE FORM NUMBER

    Signup() {
        setTitle("APPLICATION FORM");
        setSize(850, 800);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(222, 255, 228));

        // 🔹 GENERATE FORM NUMBER (ONLY ONCE)
        formno = String.valueOf(100000 + new Random().nextInt(900000));

        // 🔹 FORM NUMBER DISPLAY
        formNoLabel = new JLabel("Form No: " + formno);
        formNoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        formNoLabel.setBounds(650, 20, 200, 30);
        add(formNoLabel);

        // 🔹 BANK IMAGE
        ImageIcon bankIcon = new ImageIcon(
                "C:\\Users\\Administrator\\Desktop\\shubham.java\\BankManagementSystem12\\icon\\bank.png");
        Image img = bankIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel bankLabel = new JLabel(new ImageIcon(img));
        bankLabel.setBounds(20, 20, 80, 80);
        add(bankLabel);

        JLabel title = new JLabel("APPLICATION FORM");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setBounds(250, 20, 400, 40);
        add(title);

        JLabel subtitle = new JLabel("Personal Details");
        subtitle.setFont(new Font("Arial", Font.BOLD, 20));
        subtitle.setBounds(320, 70, 200, 30);
        add(subtitle);

        addLabel("Name:", 100, 150);
        nameField = addTextField(300, 150);

        addLabel("Father's Name:", 100, 200);
        fnameField = addTextField(300, 200);

        addLabel("Date of Birth:", 100, 250);
        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 250, 400, 30);
        add(dateChooser);

        addLabel("Gender:", 100, 300);
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        male.setBounds(300, 300, 100, 30);
        female.setBounds(400, 300, 100, 30);

        add(male);
        add(female);

        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(male);
        bg1.add(female);

        addLabel("Email:", 100, 350);
        emailField = addTextField(300, 350);

        addLabel("Marital Status:", 100, 400);
        married = new JRadioButton("Married");
        unmarried = new JRadioButton("Unmarried");
        other = new JRadioButton("Other");

        married.setBounds(300, 400, 100, 30);
        unmarried.setBounds(420, 400, 120, 30);
        other.setBounds(560, 400, 100, 30);

        add(married);
        add(unmarried);
        add(other);

        ButtonGroup bg2 = new ButtonGroup();
        bg2.add(married);
        bg2.add(unmarried);
        bg2.add(other);

        addLabel("Address:", 100, 450);
        addressField = addTextField(300, 450);

        addLabel("City:", 100, 500);
        cityField = addTextField(300, 500);

        addLabel("Pin Code:", 100, 550);
        pinField = addTextField(300, 550);

        addLabel("State:", 100, 600);
        stateField = addTextField(300, 600);

        nextBtn = new JButton("Next");
        nextBtn.setBounds(620, 650, 100, 30);
        nextBtn.addActionListener(this);
        add(nextBtn);

        setVisible(true);
    }

    JLabel addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setBounds(x, y, 200, 30);
        add(label);
        return label;
    }

    JTextField addTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 400, 30);
        add(field);
        return field;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String name = nameField.getText();
        String fname = fnameField.getText();

        String dob = "";
        if (dateChooser.getDate() != null) {
            dob = new java.text.SimpleDateFormat("yyyy-MM-dd")
                    .format(dateChooser.getDate());
        }

        String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : "";

        String email = emailField.getText();

        String marital = married.isSelected() ? "Married"
                : unmarried.isSelected() ? "Unmarried"
                        : other.isSelected() ? "Other" : "";

        String address = addressField.getText();
        String city = cityField.getText();
        String pin = pinField.getText();
        String state = stateField.getText();

        if (name.isEmpty() || fname.isEmpty() || dob.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill required fields");
            return;
        }
        try {
            Conn c = new Conn();

            String query = "INSERT INTO signup (formno, name, fname, dob, gender, email, marital, address, city, pin, state) VALUES (?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = c.connection.prepareStatement(query);

            ps.setString(1, formno);
            ps.setString(2, name);
            ps.setString(3, fname);
            ps.setString(4, dob);
            ps.setString(5, gender);
            ps.setString(6, email);
            ps.setString(7, marital);
            ps.setString(8, address);
            ps.setString(9, city);
            ps.setString(10, pin);
            ps.setString(11, state);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Signup Successful");

            // 🔥 OPEN NEXT FORM
            new Signup2(formno).setVisible(true);
            setVisible(false);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}