package com.mycompany.arya;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Arya extends JFrame implements ActionListener {

    JTextField display;
    String input = "";
    double num1, num2, result;
    char operator;

    public Arya() {
        setTitle("Kalkulator PBO");
        setSize(320, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Display
        display = new JTextField("0");
        display.setEditable(false);
        display.setFont(new Font("Segoe UI", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        add(display, BorderLayout.NORTH);

        // Panel tombol
        JPanel panel = new JPanel(new GridLayout(4, 4, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(Color.DARK_GRAY);

        String[] tombol = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0","C","=","+"
        };

        for (String t : tombol) {
            JButton btn = new JButton(t);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
            btn.setFocusPainted(false);
            btn.addActionListener(this);

            // Styling tombol
            if ("+-*/=".contains(t)) {
                btn.setBackground(new Color(255, 149, 0));
                btn.setForeground(Color.WHITE);
            } else if (t.equals("C")) {
                btn.setBackground(new Color(200, 0, 0));
                btn.setForeground(Color.WHITE);
            } else {
                btn.setBackground(new Color(60, 60, 60));
                btn.setForeground(Color.WHITE);
            }

            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        // Angka
        if (cmd.matches("[0-9]")) {
            if (input.equals("0")) input = "";
            input += cmd;
            display.setText(input);
        }

        // Clear
        else if (cmd.equals("C")) {
            input = "";
            display.setText("0");
        }

        // Operator
        else if ("+-*/".contains(cmd)) {
            num1 = Double.parseDouble(display.getText());
            operator = cmd.charAt(0);
            input = "";
        }

        // Sama dengan
        else if (cmd.equals("=")) {
            num2 = Double.parseDouble(display.getText());

            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 == 0) {
                        display.setText("Error");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            display.setText(String.valueOf(result));
            input = "0";
        }
    }

    public static void main(String[] args) {
        new Arya();
    }
}
