package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {
  String pinnumber;
  JButton back;
  JLabel balanceLabel;

  BalanceEnquiry(String pinnumber) {
    this.pinnumber = pinnumber;

    setLayout(null);

    ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
    Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
    ImageIcon i3 = new ImageIcon(i2);
    JLabel image = new JLabel(i3);
    image.setBounds(0, 0, 900, 900);
    add(image);

    // Add balance display
    balanceLabel = new JLabel();
    balanceLabel.setForeground(Color.WHITE);
    balanceLabel.setFont(new Font("System", Font.BOLD, 16));
    balanceLabel.setBounds(170, 300, 400, 35);
    image.add(balanceLabel);

    // Add back button
    back = new JButton("Back");
    back.setBounds(355, 520, 150, 30);
    back.addActionListener(this);
    image.add(back);

    // Get and display balance
    int balance = 0;
    try {
      Conn c = new Conn();
      ResultSet rs = c.s.executeQuery("select * from bank where pin = '" + pinnumber + "'");
      while (rs.next()) {
        if (rs.getString("type").equals("Deposit")) {
          balance += Integer.parseInt(rs.getString("amount"));
        } else {
          balance -= Integer.parseInt(rs.getString("amount"));
        }
      }
    } catch (Exception e) {
      System.out.println(e);
    }

    balanceLabel.setText("Your Current Balance is Rs " + balance);

    setTitle("Balance Enquiry");
    setSize(900, 900);
    setLocation(300, 0);
    setUndecorated(true);
    setVisible(true);
  }

  public void actionPerformed(ActionEvent ae) {
    setVisible(false);
    new Transctions(pinnumber).setVisible(true);
  }

  public static void main(String[] args) {
    try {
      UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    } catch (Exception e) {
      e.printStackTrace();
    }
    new BalanceEnquiry("");
  }
}