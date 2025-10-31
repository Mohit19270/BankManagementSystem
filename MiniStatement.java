package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MiniStatement extends JFrame implements ActionListener {
  String pinnumber;
  JButton back;
  JLabel mini, bank, card, balance;

  MiniStatement(String pinnumber) {
    this.pinnumber = pinnumber;
    setLayout(null);

    JLabel text = new JLabel("Mini Statement");
    text.setBounds(150, 20, 200, 20);
    text.setFont(new Font("System", Font.BOLD, 16));
    add(text);

    bank = new JLabel("Indian Bank");
    bank.setBounds(150, 80, 200, 20);
    add(bank);

    card = new JLabel();
    card.setBounds(20, 120, 300, 20);
    add(card);

    mini = new JLabel();
    mini.setBounds(20, 140, 400, 200);
    add(mini);

    balance = new JLabel();
    balance.setBounds(20, 400, 300, 20);
    add(balance);

    try {
      Conn c = new Conn();
      ResultSet rs = c.s.executeQuery("select * from login where pin = '" + pinnumber + "'");
      while (rs.next()) {
        card.setText("Card Number: " + rs.getString("cardnumber").substring(0, 4) + "XXXXXXXX"
            + rs.getString("cardnumber").substring(12));
      }
    } catch (Exception e) {
      System.out.println(e);
    }

    try {
      int bal = 0;
      Conn c = new Conn();
      ResultSet rs = c.s.executeQuery("select * from bank where pin = '" + pinnumber + "'");
      while (rs.next()) {
        mini.setText(mini.getText() + "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
            + rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("amount") + "<br><br><html>");
        if (rs.getString("type").equals("Deposit")) {
          bal += Integer.parseInt(rs.getString("amount"));
        } else {
          bal -= Integer.parseInt(rs.getString("amount"));
        }
      }
      balance.setText("Your current account balance is Rs " + bal);
    } catch (Exception e) {
      System.out.println(e);
    }

    back = new JButton("Back");
    back.setBounds(355, 520, 150, 30);
    back.addActionListener(this);
    add(back);

    setTitle("Mini Statement");
    setSize(400, 600);
    setLocation(20, 20);
    getContentPane().setBackground(Color.WHITE);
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
    new MiniStatement("");
  }
}