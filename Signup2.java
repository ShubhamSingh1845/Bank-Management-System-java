package BankManagementSystem12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Signup2 extends JFrame implements ActionListener {

    String formno;

    JComboBox religionBox, categoryBox, incomeBox, educationBox, occupationBox;
    JTextField panField, aadhaarField;
    JRadioButton seniorYes, seniorNo, existYes, existNo;
    JButton next;

    Signup2(String formno) {

        this.formno = formno;

        setTitle("APPLICATION FORM - PAGE 2");
        setSize(850, 750);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(255, 215, 100));

        JLabel heading = new JLabel("Page 2 : Additional Details");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setBounds(200, 40, 400, 40);
        add(heading);

        // Religion
        String[] religionList = { "Hindu", "Muslim", "Sikh", "Christian", "Other" };
        religionBox = new JComboBox(religionList);
        religionBox.setBounds(300, 120, 400, 30);
        addLabel("Religion:", 100, 120);
        add(religionBox);

        // Category
        String[] categoryList = { "General", "OBC", "SC", "ST" };
        categoryBox = new JComboBox(categoryList);
        categoryBox.setBounds(300, 170, 400, 30);
        addLabel("Category:", 100, 170);
        add(categoryBox);

        // Income
        String[] incomeList = { "<1,00,000", "1,00,000-5,00,000", "5,00,000-10,00,000", ">10,00,000" };
        incomeBox = new JComboBox(incomeList);
        incomeBox.setBounds(300, 220, 400, 30);
        addLabel("Income:", 100, 220);
        add(incomeBox);

        // Education
        String[] educationList = { "Non-Graduate", "Graduate", "Post-Graduate", "Doctorate" };
        educationBox = new JComboBox(educationList);
        educationBox.setBounds(300, 270, 400, 30);
        addLabel("Education:", 100, 270);
        add(educationBox);

        // Occupation
        String[] occupationList = { "Student", "Employee", "Business", "Self-Employed", "Other" };
        occupationBox = new JComboBox(occupationList);
        occupationBox.setBounds(300, 320, 400, 30);
        addLabel("Occupation:", 100, 320);
        add(occupationBox);

        // PAN
        panField = new JTextField();
        panField.setBounds(300, 370, 400, 30);
        addLabel("PAN:", 100, 370);
        add(panField);

        // Aadhaar
        aadhaarField = new JTextField();
        aadhaarField.setBounds(300, 420, 400, 30);
        addLabel("Aadhaar:", 100, 420);
        add(aadhaarField);

        // Senior Citizen
        addLabel("Senior Citizen:", 100, 470);
        seniorYes = new JRadioButton("Yes");
        seniorNo = new JRadioButton("No");
        seniorYes.setBounds(300, 470, 100, 30);
        seniorNo.setBounds(420, 470, 100, 30);
        add(seniorYes);
        add(seniorNo);

        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(seniorYes);
        bg1.add(seniorNo);

        // Existing Account
        addLabel("Existing Account:", 100, 520);
        existYes = new JRadioButton("Yes");
        existNo = new JRadioButton("No");
        existYes.setBounds(300, 520, 100, 30);
        existNo.setBounds(420, 520, 100, 30);
        add(existYes);
        add(existNo);

        ButtonGroup bg2 = new ButtonGroup();
        bg2.add(existYes);
        bg2.add(existNo);

        // Next Button
        next = new JButton("Next");
        next.setBounds(620, 600, 100, 35);
        next.addActionListener(this);
        add(next);

        setVisible(true);
    }

    JLabel addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 200, 30);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        add(label);
        return label;
    }

    public void actionPerformed(ActionEvent e) {

        try {
            Conn c = new Conn();

            // 🔥 UPDATED QUERY (NOW MATCHING UI)
            String query = "INSERT INTO signup2 (formno, religion, category, income, education, occupation, pan, aadhaar, senior, exist) VALUES (?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = c.connection.prepareStatement(query);

            ps.setString(1, formno);
            ps.setString(2, (String) religionBox.getSelectedItem());
            ps.setString(3, (String) categoryBox.getSelectedItem());
            ps.setString(4, (String) incomeBox.getSelectedItem());
            ps.setString(5, (String) educationBox.getSelectedItem());
            ps.setString(6, (String) occupationBox.getSelectedItem());
            ps.setString(7, panField.getText());
            ps.setString(8, aadhaarField.getText());

            String senior = seniorYes.isSelected() ? "Yes" : "No";
            String exist = existYes.isSelected() ? "Yes" : "No";

            ps.setString(9, senior);
            ps.setString(10, exist);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Signup2 Saved");

            new Signup3(formno).setVisible(true);
            setVisible(false);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database Error ❌");
        }
    }
}