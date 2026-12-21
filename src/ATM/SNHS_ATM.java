package ATM;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static java.awt.Color.*;

public class SNHS_ATM {
    public static void main(String[] args) {
        JFrame frame = new JFrame("ATM Simulator");
        frame.setSize(350, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);

        JPanel panel = new JPanel();
        frame.add(panel);
        panel.setLayout(null);
        frame.setLocationRelativeTo(null);

        JLabel label1 = new JLabel("SNHS ATM MACHINE");
        label1.setBounds(80, 10, 170, 20);
        label1.setForeground(blue);
        label1.setFont(new Font("Arial", Font.BOLD, 17));
        panel.add(label1);

        JLabel label2 = new JLabel("Current Balance:");
        label2.setBounds(10, 40, 140, 20);
        label2.setForeground(black);
        label2.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(label2);

        JTextField txtnum2 = new JTextField();
        txtnum2.setBounds(10, 90, 315, 30);
        panel.add(txtnum2);

        JLabel lblResult = new JLabel(String.valueOf(2000));
        lblResult.setBounds(130, 40, 170, 20);
        lblResult.setForeground(red);
        panel.add(lblResult);
        lblResult.setFont(new Font("Arial", Font.ITALIC, 15));

        JLabel label3 = new JLabel("Enter Amount:");
        label3.setBounds(110, 70, 170, 20);
        panel.add(label3);
        label3.setFont(new Font("Arial", Font.ITALIC, 12));

        JButton btnADD = new JButton("WITHDRAW");
        btnADD.setBounds(10, 120, 150, 20);
        panel.add(btnADD);

        JButton btnSUB = new JButton("DEPOSIT");
        btnSUB.setBounds(10, 150, 150, 20);
        panel.add(btnSUB);

        JButton btnCLr = new JButton("CHECK BALANCE");
        btnCLr.setBounds(170, 120, 150, 20);
        panel.add(btnCLr);

        JButton btnEX = new JButton("EXIT");
        btnEX.setBounds(170, 150, 150, 20);
        panel.add(btnEX);

        // WITHDRAW
        btnADD.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (txtnum2.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please add number!");
                        return;
                    }

                    double num1 = Double.parseDouble(lblResult.getText());
                    double num2 = Double.parseDouble(txtnum2.getText());

                    if (num2 <= 0) {
                        JOptionPane.showMessageDialog(null, "Invalid amount!");
                    } else if (num2 > num1) {
                        JOptionPane.showMessageDialog(null, "Insufficient balance!");
                    } else {
                        double sum = num1 - num2;
                        lblResult.setText(String.valueOf(sum));
                        txtnum2.setText("");
                    }

                } catch (NumberFormatException e1) {
                    JOptionPane.showMessageDialog(null, "Only number");
                }
            }
        });

        // CHECK BALANCE
        btnCLr.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Current Balance: " + lblResult.getText());
            }
        });

        // DEPOSIT
        btnSUB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (txtnum2.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please add number!");
                        return;
                    }

                    double num1 = Double.parseDouble(lblResult.getText());
                    double num2 = Double.parseDouble(txtnum2.getText());

                    if (num2 <= 0) {
                        JOptionPane.showMessageDialog(null, "Invalid amount!");
                    } else {
                        double sub = num1 + num2;
                        lblResult.setText(String.valueOf(sub));
                        txtnum2.setText("");
                    }

                } catch (NumberFormatException e1) {
                    JOptionPane.showMessageDialog(null, "Only number");
                }
            }
        });

        frame.setVisible(true);
    }
}
