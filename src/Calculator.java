import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    // ========== COMPONENTS ==========
    private JTextField display;
    private JLabel expressionLabel;

    // ========== VARIABLES FOR CALCULATION ==========
    private double firstNum = 0;
    private String operator = "";
    private boolean isNewNumber = true;

    // ========== CONSTRUCTOR - SET UP THE GUI ==========
    public Calculator() {
        // Frame settings
        setTitle("Calculator");
        setSize(400, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(28, 28, 30));
        setLayout(null);   // Using null layout (same style as the presentation)

        // ----- Display Area -----
        expressionLabel = new JLabel(" ");
        expressionLabel.setBounds(20, 20, 350, 30);
        expressionLabel.setForeground(Color.LIGHT_GRAY);
        expressionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        expressionLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        add(expressionLabel);

        display = new JTextField("0");
        display.setBounds(20, 50, 350, 70);
        display.setFont(new Font("Arial", Font.BOLD, 42));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(28, 28, 30));
        display.setForeground(Color.WHITE);
        display.setBorder(null);
        add(display);

        // ----- Buttons (arranged in rows matching the design) -----
        String[] buttonTexts = {
                "⌫", "AC", "%", "÷",
                "7", "8", "9", "×",
                "4", "5", "6", "−",
                "1", "2", "3", "+",
                "±", "0", ".", "="
        };

        int x = 20;
        int y = 140;
        int buttonWidth = 80;
        int buttonHeight = 70;
        int gap = 10;

        for (int i = 0; i < buttonTexts.length; i++) {
            JButton btn = new JButton(buttonTexts[i]);
            btn.setBounds(x, y, buttonWidth, buttonHeight);
            btn.setFont(new Font("Arial", Font.BOLD, 22));
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            btn.setOpaque(true);
            btn.addActionListener(this);

            // Color arrangement to match the Mac calculator design
            String text = buttonTexts[i];
            if (text.equals("÷") || text.equals("×") || text.equals("−") || text.equals("+") || text.equals("=")) {
                btn.setBackground(new Color(255, 149, 0));   // Orange
                btn.setForeground(Color.WHITE);
            } else if (text.equals("AC") || text.equals("⌫") || text.equals("%") || text.equals("±")) {
                btn.setBackground(new Color(165, 165, 165)); // Light gray
                btn.setForeground(Color.BLACK);
            } else {
                btn.setBackground(new Color(80, 80, 80));    // Dark gray
                btn.setForeground(Color.WHITE);
            }

            add(btn);

            // Move to next position
            x += buttonWidth + gap;
            if ((i + 1) % 4 == 0) {
                x = 20;
                y += buttonHeight + gap;
            }
        }

        setVisible(true);
    }

    // ========== BUTTON CLICK HANDLING (using if and if-else) ==========
    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        // Clear All
        if (cmd.equals("AC")) {
            display.setText("0");
            expressionLabel.setText(" ");
            firstNum = 0;
            operator = "";
            isNewNumber = true;
        }
        // Backspace
        else if (cmd.equals("⌫")) {
            String current = display.getText();
            if (current.length() > 1) {
                display.setText(current.substring(0, current.length() - 1));
            } else {
                display.setText("0");
            }
        }
        // Change Sign
        else if (cmd.equals("±")) {
            String current = display.getText();
            if (current.startsWith("-")) {
                display.setText(current.substring(1));
            } else if (!current.equals("0")) {
                display.setText("-" + current);
            }
        }
        // Percentage
        else if (cmd.equals("%")) {
            double value = Double.parseDouble(display.getText().replace(",", ""));
            display.setText(formatNumber(value / 100));
            isNewNumber = true;
        }
        // Operators
        else if (cmd.equals("÷") || cmd.equals("×") || cmd.equals("−") || cmd.equals("+")) {
            firstNum = Double.parseDouble(display.getText().replace(",", ""));
            operator = cmd;
            expressionLabel.setText(formatNumber(firstNum) + " " + operator);
            isNewNumber = true;
        }
        // Equals
        else if (cmd.equals("=")) {
            if (!operator.isEmpty()) {
                double secondNum = Double.parseDouble(display.getText().replace(",", ""));
                double result = 0;

                if (operator.equals("+")) {
                    result = firstNum + secondNum;
                } else if (operator.equals("−")) {
                    result = firstNum - secondNum;
                } else if (operator.equals("×")) {
                    result = firstNum * secondNum;
                } else if (operator.equals("÷")) {
                    if (secondNum != 0) {
                        result = firstNum / secondNum;
                    } else {
                        display.setText("Error");
                        return;
                    }
                }

                expressionLabel.setText(formatNumber(firstNum) + " " + operator + " " + formatNumber(secondNum) + " =");
                display.setText(formatNumber(result));
                operator = "";
                isNewNumber = true;
            }
        }
        // Decimal point
        else if (cmd.equals(".")) {
            if (isNewNumber) {
                display.setText("0.");
                isNewNumber = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        }
        // Numbers 0-9
        else {
            if (isNewNumber) {
                display.setText(cmd);
                isNewNumber = false;
            } else {
                if (display.getText().equals("0")) {
                    display.setText(cmd);
                } else {
                    display.setText(display.getText() + cmd);
                }
            }
        }
    }

    // ========== HELPER METHOD ==========
    private String formatNumber(double num) {
        if (num == (long) num) {
            return String.format("%,d", (long) num);
        } else {
            String formatted = String.format("%,.4f", num);
            formatted = formatted.replaceAll("0+$", "").replaceAll("\\.$", "");
            return formatted;
        }
    }

    // ========== MAIN METHOD ==========
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}