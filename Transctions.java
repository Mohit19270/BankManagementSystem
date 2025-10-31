package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transctions extends JFrame implements ActionListener {
    JButton deposit, Withdrawl, FastCash, MiniStatement, PinChange, BalanceEnquiry, Exit;
    String pinnumber;

    Transctions(String pinnumber) {
        this.pinnumber = pinnumber;
        
        setLayout(null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("BankManagementSystem/Icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Please select your Transaction");
        text.setBounds(210, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        deposit = new JButton("Deposit");
        deposit.setBounds(170, 415, 150, 30);
        deposit.addActionListener(this);
        image.add(deposit);

        Withdrawl = new JButton("Cash Withdrawl");
        Withdrawl.setBounds(355, 415, 150, 30);
        Withdrawl.addActionListener(this);
        image.add(Withdrawl);

        FastCash = new JButton("Fast Cash");
        FastCash.setBounds(170, 450, 150, 30);
        FastCash.addActionListener(this);
        image.add(FastCash);

        MiniStatement = new JButton("Mini Statement");
        MiniStatement.setBounds(355, 450, 150, 30);
        MiniStatement.addActionListener(this);
        image.add(MiniStatement);

        PinChange = new JButton("Pin Change");
        PinChange.setBounds(170, 485, 150, 30);
        PinChange.addActionListener(this);
        image.add(PinChange);

        BalanceEnquiry = new JButton("Balance Enquiry");
        BalanceEnquiry.setBounds(355, 485, 150, 30);
        BalanceEnquiry.addActionListener(this);
        image.add(BalanceEnquiry);

        Exit = new JButton("Exit");
        Exit.setBounds(355, 520, 150, 30);
        Exit.addActionListener(this);
        image.add(Exit);

        setTitle("Transactions");
        setSize(900, 900);
        setLocation(300, 0);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == Exit) {
            System.exit(0);
        } else if(ae.getSource() == deposit) {
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        } else if(ae.getSource() == Withdrawl) {
            setVisible(false);
            new Withdrawl(pinnumber).setVisible(true);
        } else if(ae.getSource() == FastCash) {
            setVisible(false);
            new FastCash(pinnumber).setVisible(true);
        } else if(ae.getSource() == PinChange) {
            setVisible(false);
            new PinChange(pinnumber).setVisible(true);
        } else if(ae.getSource() == BalanceEnquiry) {
            setVisible(false);
            new BalanceEnquiry(pinnumber).setVisible(true);
        } else if(ae.getSource() == MiniStatement) {
            new MiniStatement(pinnumber).setVisible(true);
        }
    }
    public static void main(String args[]) {
      try {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
      } catch (Exception e) {
        e.printStackTrace();
      }
        new Transctions("");
    }
}


