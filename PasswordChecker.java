import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PasswordChecker {
    private JPanel mainPanel;
    private JTextField passwordField1;
    private JTextField passwordField2;
    private JCheckBox showPasswordCheckBox;
    private JButton okButton;
    private JLabel labelPassword;
    private JLabel labelRepeatPassword;

    public PasswordChecker() {

        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String password1 = passwordField1.getText();
                String password2 = passwordField2.getText();

                if (password1.isEmpty() || password2.isEmpty()) {
                    JOptionPane.showMessageDialog(mainPanel,
                            "Proszę wpisać oba hasła!",
                            "Błąd",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (!password1.equals(password2)) {
                    JOptionPane.showMessageDialog(mainPanel,
                            "Passwords are not matched!",
                            "Błąd",
                            JOptionPane.ERROR_MESSAGE);
                }
                else if (password1.equals("codejava")) {
                    JOptionPane.showMessageDialog(mainPanel,
                            "Hasła są poprawne i równe 'codejava'!",
                            "Sukces",
                            JOptionPane.INFORMATION_MESSAGE);
                }
                else {
                    JOptionPane.showMessageDialog(mainPanel,
                            "Hasła są zgodne, ale nie równe 'codejava'",
                            "Informacja",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        showPasswordCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPasswordCheckBox.isSelected()) {

                    passwordField1.setFont(passwordField1.getFont().deriveFont(Font.PLAIN));
                    passwordField2.setFont(passwordField2.getFont().deriveFont(Font.PLAIN));
                } else {

                    JOptionPane.showMessageDialog(mainPanel,
                            "Dla JTextField nie można ukryć hasła kropkami",
                            "Informacja",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("Password Checker");
        frame.setContentPane(new PasswordChecker().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}