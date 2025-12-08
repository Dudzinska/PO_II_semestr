        import javax.swing.*;
        import java.awt.*;
        import java.awt.event.*;

public class PizzaOrderGui {
    private JPanel mainPanel;
    private JPasswordField passwordField1;
    private JComboBox comboBox1;
    private JRadioButton MałaButton;
    private JRadioButton średniaRadioButton;
    private JRadioButton dużaRadioButton;
    private JButton złóżZamówienieButton;
    private JButton wyczyśćButton;
    private JTextArea textArea1;
    private JTextField textField1; // Zmienimy to na drugie pole PIN
    private JLabel pinLabel2;
    private JLabel pinLabel1;
    private JLabel pizzaLabel;
    private JLabel sizeLabel;
    private JLabel statusLabel;

    private ButtonGroup sizeButtonGroup;

    public PizzaOrderGui() {
        // Inicjalizacja ButtonGroup i dodanie radio buttons
        sizeButtonGroup = new ButtonGroup();
        sizeButtonGroup.add(MałaButton);
        sizeButtonGroup.add(średniaRadioButton);
        sizeButtonGroup.add(dużaRadioButton);
        MałaButton.setSelected(true);

        textArea1.setEditable(false);
        textArea1.setLineWrap(true);
        textArea1.setText("Tutaj pojawi się podsumowanie zamówienia...\n");

        if (pinLabel1 != null) pinLabel1.setText("PIN płatności:");
        if (pinLabel2 != null) pinLabel2.setText("Potwierdź PIN:");
        if (pizzaLabel != null) pizzaLabel.setText("Rodzaj pizzy:");
        if (sizeLabel != null) sizeLabel.setText("Rozmiar:");
        if (statusLabel != null) {
            statusLabel.setText("Gotowy do zamówienia");
            statusLabel.setForeground(Color.BLUE);
        }

        if (textField1 != null) {
            textField1.setToolTipText("Wpisz PIN ponownie");
        }
        if (comboBox1 != null && comboBox1.getItemCount() == 0) {
            comboBox1.addItem("Margherita");
            comboBox1.addItem("Pepperoni");
            comboBox1.addItem("Hawajska");
            comboBox1.addItem("Wegetariańska");
            comboBox1.addItem("Capricciosa");
        }

        złóżZamówienieButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sprawdźZamówienie();
            }
        });

        wyczyśćButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                wyczyśćFormularz();
            }
        });
    }

    private void sprawdźZamówienie() {

        String pin1 = new String(passwordField1.getPassword());
        String pin2 = "";

        if (textField1 != null) {
            pin2 = textField1.getText();
        }

        if (!pin1.equals(pin2)) {
            JOptionPane.showMessageDialog(null,
                    "PIN-y nie są identyczne!",
                    "Błąd",
                    JOptionPane.ERROR_MESSAGE);
            statusLabel.setText("Błąd: PIN-y się różnią");
            statusLabel.setForeground(Color.RED);
            return;
        }

        if (pin1.equals("1234")) {
            String pizza = (String) comboBox1.getSelectedItem();

            String rozmiar = "Nie wybrano";
            if (MałaButton.isSelected()) rozmiar = "Mała";
            else if (średniaRadioButton.isSelected()) rozmiar = "Średnia";
            else if (dużaRadioButton.isSelected()) rozmiar = "Duża";

            int cena = obliczCenę(rozmiar);

            textArea1.setText("=== ZAMÓWIENIE PRZYJĘTE ===\n\n");
            textArea1.append("Rodzaj pizzy: " + pizza + "\n");
            textArea1.append("Rozmiar: " + rozmiar + "\n");
            textArea1.append("Cena: " + cena + " zł\n");
            textArea1.append("PIN: zaakceptowany ✓\n");
            textArea1.append("\nDziękujemy za zamówienie!");

            JOptionPane.showMessageDialog(null,
                    "Zamówienie złożone pomyślnie!\n" +
                            pizza + " (" + rozmiar.toLowerCase() + ")\n" +
                            "Cena: " + cena + " zł",
                    "Sukces",
                    JOptionPane.INFORMATION_MESSAGE);

            statusLabel.setText("Zamówienie złożone!");
            statusLabel.setForeground(Color.GREEN);

        } else {
            JOptionPane.showMessageDialog(null,
                    "Nieprawidłowy PIN!\nPoprawny PIN to: 1234",
                    "Błąd autoryzacji",
                    JOptionPane.WARNING_MESSAGE);
            statusLabel.setText("Nieprawidłowy PIN");
            statusLabel.setForeground(Color.RED);
        }
    }

    private int obliczCenę(String rozmiar) {
        switch (rozmiar) {
            case "Mała":
                return 20;
            case "Średnia":
                return 25;
            case "Duża":
                return 30;
            default:
                return 0;
        }
    }

    private void wyczyśćFormularz() {
        passwordField1.setText("");
        if (textField1 != null) {
            textField1.setText("");
        }

        comboBox1.setSelectedIndex(0);
        MałaButton.setSelected(true);
        textArea1.setText("Tutaj pojawi się podsumowanie zamówienia...\n");
        statusLabel.setText("Gotowy do zamówienia");
        statusLabel.setForeground(Color.BLUE);
        JOptionPane.showMessageDialog(null,
                "Formularz został wyczyszczony",
                "Informacja",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }

                JFrame frame = new JFrame("Zamówienie Pizzy - Demo Komponentów GUI");
                PizzaOrderGui pizzaOrder = new PizzaOrderGui();

                frame.setContentPane(pizzaOrder.getMainPanel());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(500, 450);
                frame.setLocationRelativeTo(null); // Wyśrodkowanie
                frame.setVisible(true);
            }
        });
    }
}