package BankManagementSystem12;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {

    JTextField amountField;
    JButton depositBtn, backBtn;
    String formno;

    Deposit(String formno) {

        this.formno = formno;

        setTitle("Deposit Money");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setLayout(null);

        
        ImageIcon icon = new ImageIcon(
                ClassLoader.getSystemResource("BankManagementSystem12/icon/atm.jpg"));
        Image img = icon.getImage().getScaledInstance(900, 700, Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, 900, 700);
        add(background);

        
        JLabel text = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        text.setBounds(200, 150, 500, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 18));
        background.add(text);

        
        amountField = new JTextField();
        amountField.setBounds(220, 200, 450, 30);
        amountField.setFont(new Font("System", Font.BOLD, 18));
        background.add(amountField);

        
        depositBtn = new JButton("DEPOSIT");
        depositBtn.setBounds(370, 300, 150, 35);
        depositBtn.setBackground(new Color(0, 102, 102));
        depositBtn.setForeground(Color.WHITE);
        depositBtn.addActionListener(this);
        background.add(depositBtn);

       
        backBtn = new JButton("BACK");
        backBtn.setBounds(370, 350, 150, 35);
        backBtn.setBackground(new Color(0, 102, 102));
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        background.add(backBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == depositBtn) {

            String amount = amountField.getText();

            
            if (amount.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter amount");
                return;
            }

            if (!amount.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Enter valid amount");
                return;
            }

            try {
                
                Conn c = new Conn();

                String query = "INSERT INTO bank (formno, date, type, amount) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = c.connection.prepareStatement(query);

                ps.setString(1, formno);
                ps.setString(2, new Date().toString());
                ps.setString(3, "Deposit");
                ps.setString(4, amount);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "Money Deposited Successfully ");

                setVisible(false);
                new Main_Class(formno);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database Error ");
            }
        }

        if (e.getSource() == backBtn) {
            setVisible(false);
            new Main_Class(formno);
        }
    }

    public static void main(String[] args) {
        new Deposit("1234");
    }
}