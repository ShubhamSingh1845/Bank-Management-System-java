package BankManagementSystem12;

import javax.swing.*;
//
import java.awt.event.*;

public class Main_Class extends JFrame implements ActionListener {

    JButton deposit, withdraw, pinChange, balance, exit;
    String pin;

    Main_Class(String pin) {
        this.pin = pin;

        setTitle("ATM");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Select Transaction");
        label.setBounds(150, 30, 200, 30);
        add(label);

        deposit = new JButton("Deposit");
        deposit.setBounds(150, 80, 200, 30);
        add(deposit);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(150, 120, 200, 30);
        add(withdraw);

        pinChange = new JButton("PIN Change");
        pinChange.setBounds(150, 160, 200, 30);
        add(pinChange);

        balance = new JButton("Balance");
        balance.setBounds(150, 200, 200, 30);
        add(balance);

        exit = new JButton("Exit");
        exit.setBounds(150, 240, 200, 30);
        add(exit);

        deposit.addActionListener(this);
        withdraw.addActionListener(this);
        pinChange.addActionListener(this);
        balance.addActionListener(this);
        exit.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == pinChange) {
            new Pin(pin);
            setVisible(false);

        } else if (e.getSource() == balance) {
            new Blance(pin);

        } else if (e.getSource() == exit) {
            System.exit(0);
        }
    }
}