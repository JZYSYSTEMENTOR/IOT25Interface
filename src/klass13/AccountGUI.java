package klass13;

import javax.swing.*;

public class AccountGUI {
    public static void main(String[] args) {
        // Example accounts
        SavingsAccount[] accounts = {
                new SavingsAccount(1111, "Qurat", 1000000.0),
                new SavingsAccount(2222, "Shadi", 1000000.0),
                new SavingsAccount(3333, "Sally", 1000000.0),
                new SavingsAccount(4444, "Venus", 1000000),
                new SavingsAccount(5555, "Queenie", 1000000),
                new SavingsAccount(7777, "Essie", 1000000)
        };

        JFrame frame = new JFrame("Rich People's Bank");
        JLabel label = new JLabel();
        label.setVisible(false);
        label.setOpaque(true);
        label.setBackground(java.awt.Color.WHITE);
        label.setBounds(50, 210, 300, 80);

        JButton[] buttons = new JButton[accounts.length];
        int[] selected = { -1 }; // To keep track of selected account
        int buttonHeight = 30;
        int buttonGap = 10;
        int labelHeight = 80;
        int baseY = 50;
        for (int i = 0; i < accounts.length; i++) {
            buttons[i] = new JButton(accounts[i].AccountHolder);
            buttons[i].setBounds(50, baseY + i * (buttonHeight + buttonGap), 200, buttonHeight);
            int index = i;
            buttons[i].addActionListener(e -> {
                for (int j = 0; j < accounts.length; j++) {
                    int y = baseY + j * (buttonHeight + buttonGap);
                    if (j > index)
                        y += labelHeight + buttonGap;
                    buttons[j].setLocation(50, y);
                }
                label.setLocation(50, buttons[index].getY() + buttonHeight + buttonGap / 2); // Show the info just below
                                                                                             // the button for the
                                                                                             // selected account holder
                SavingsAccount acc = accounts[index];
                selected[0] = index;
                label.setText(
                        "<html><table>" +
                                "<tr><td><b>Account Holder:</b></td><td>" + acc.AccountHolder + "</td></tr>" +
                                "<tr><td><b>Account Number:</b></td><td>" + acc.AccountNumber + "</td></tr>" +
                                "<tr><td><b>Balance:</b></td><td>" + acc.balance + "</td></tr>" +
                                "</table></html>"

                );
                label.setVisible(true);
            });
            frame.add(buttons[i]);
        }

        JButton depositButton = new JButton("Deposit");
        depositButton.setBounds(150, 600, 100, 30);
        depositButton.addActionListener(e -> {
            if (selected[0] != -1) {
                String input = JOptionPane.showInputDialog(frame, "Enter deposit amount:");
                try {
                    double amount = Double.parseDouble(input);
                    if (amount > 0) {
                        accounts[selected[0]].deposit(amount);
                        SavingsAccount acc = accounts[selected[0]];
                        label.setText(
                                "<html><table>" +
                                        "<tr><td><b>Account Holder:</b></td><td>" + acc.AccountHolder + "</td></tr>" +
                                        "<tr><td><b>Account Number:</b></td><td>" + acc.AccountNumber + "</td></tr>" +
                                        "<tr><td><b>Balance:</b></td><td>" + acc.balance + "</td></tr>" +
                                        "</table></html>");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid amount.");
                }
            }
        });
        frame.add(depositButton);

        JButton withdrawButton = new JButton("Withdraw");
        withdrawButton.setBounds(270, 600, 100, 30);
        withdrawButton.addActionListener(e -> {
            if (selected[0] != -1) {
                String input = JOptionPane.showInputDialog(frame, "Enter withdrawal amount:");
                try {
                    double amount = Double.parseDouble(input);
                    if (amount > 0) {
                        accounts[selected[0]].withdraw(amount);
                        SavingsAccount acc = accounts[selected[0]];
                        label.setText(
                                "<html>Account Holder: " + acc.AccountHolder +
                                        "<br>Account Number: " + acc.AccountNumber +
                                        "<br>Balance: " + acc.balance + "</html>");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid amount.");
                }
            }
        });
        frame.add(withdrawButton);

        frame.add(label);
        frame.setSize(400, 700);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new java.awt.Color(64, 224, 208));
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}