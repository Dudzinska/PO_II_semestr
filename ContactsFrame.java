import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ContactsFrame extends JFrame {
    private JPanel panelGlowny;
    private JPanel JPanel1;
    private JPanel panelLewy;
    private JLabel labelLista;
    private JList<String> listaKontaktow;
    private JPanel panelFormularz;
    private JLabel labelImie;
    private JTextField poleImie;
    private JLabel labelTelefon;
    private JTextField poleTelefon;
    private JLabel labelAdres;
    private JTextField poleAdres;
    private JLabel labelDataUrodzenia;
    private JTextField poleDataUrodzenia;
    private JLabel labelWiek;
    private JTextField poleWiek;
    private JLabel labelPlec;
    private JTextField polePlec;
    private JPanel panelPrzyciski;
    private JButton przyciskNowy;
    private JButton przyciskZapisz;
    private JButton przyciskClear; // NOWY PRZYCISK

    private ArrayList<Contact> kontakty;
    private DefaultListModel<String> modelListy;
    private int wybranyIndex = -1;

    public ContactsFrame() {
        super("Contacts Project");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        inicjalizujDane();
        konfigurujGUI();
        przyciskZapisz.setEnabled(false);

        setContentPane(panelGlowny);
        setVisible(true);
    }

    private void inicjalizujDane() {
        kontakty = new ArrayList<>();
        modelListy = new DefaultListModel<>();
        kontakty.add(new Contact("Jan Komaba", "123456789", "Warszawa", "1990-05-15", "Mężczyzna"));
        kontakty.add(new Contact("Jan Kowalski", "987654321", "Kraków", "1985-03-20", "Mężczyzna"));
        kontakty.add(new Contact("Jaryna Nowak", "555444333", "Gdańsk", "1992-07-30", "Kobieta"));
        kontakty.add(new Contact("Julian Bates", "111222333", "Poznań", "1988-11-25", "Mężczyzna"));
        kontakty.add(new Contact("Krystian Nowak-Miciej", "444555666", "Wrocław", "1975-12-10", "Mężczyzna"));

        odswiezListeKontaktow();
        listaKontaktow.setModel(modelListy);
    }

    private void konfigurujGUI() {
        if (poleWiek != null) {
            poleWiek.setEditable(false);
            poleWiek.setBackground(new Color(220, 220, 220));
        }
        if (labelLista != null) labelLista.setText("Contacts:");
        if (labelImie != null) labelImie.setText("Name:");
        if (labelTelefon != null) labelTelefon.setText("Phone number:");
        if (labelAdres != null) labelAdres.setText("Address:");
        if (labelDataUrodzenia != null) labelDataUrodzenia.setText("Date of birth (YYYY-MM-DD):");
        if (labelWiek != null) labelWiek.setText("Age:");
        if (labelPlec != null) labelPlec.setText("Gender:");
        if (przyciskNowy != null) przyciskNowy.setText("Save New");
        if (przyciskZapisz != null) przyciskZapisz.setText("Save Existing");

        przyciskClear = new JButton("Clear");
        przyciskClear.setBackground(new Color(220, 100, 100));
        przyciskClear.setForeground(Color.WHITE);
        przyciskClear.addActionListener(e -> wyczyscPola());

        if (panelPrzyciski != null) {
            panelPrzyciski.add(przyciskClear);
        }

        if (listaKontaktow != null) {
            listaKontaktow.addListSelectionListener(new ListSelectionListener() {
                @Override
                public void valueChanged(ListSelectionEvent e) {
                    if (!e.getValueIsAdjusting()) {
                        wybranyIndex = listaKontaktow.getSelectedIndex();
                        if (wybranyIndex != -1 && wybranyIndex < kontakty.size()) {
                            wyswietlKontakt(kontakty.get(wybranyIndex));
                            przyciskZapisz.setEnabled(true);
                        }
                    }
                }
            });
        }

        if (przyciskNowy != null) {
            przyciskNowy.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    zapiszNowyKontakt();
                }
            });
        }

        if (przyciskZapisz != null) {
            przyciskZapisz.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    zapiszIstniejacyKontakt();
                }
            });
        }
    }

    private void odswiezListeKontaktow() {
        modelListy.clear();
        for (Contact kontakt : kontakty) {
            modelListy.addElement(kontakt.getName());
        }
    }

    private void wyswietlKontakt(Contact kontakt) {
        if (poleImie != null) poleImie.setText(kontakt.getName());
        if (poleTelefon != null) poleTelefon.setText(kontakt.getPhoneNumber());
        if (poleAdres != null) poleAdres.setText(kontakt.getAddress());
        if (poleDataUrodzenia != null) poleDataUrodzenia.setText(kontakt.getDateOfBirth());
        if (polePlec != null) polePlec.setText(kontakt.getGender());

        if (poleWiek != null) {
            int wiek = kontakt.calculateAge();
            poleWiek.setText(wiek + " years");
        }
    }

    private void wyczyscPola() {
        if (poleImie != null) poleImie.setText("");
        if (poleTelefon != null) poleTelefon.setText("");
        if (poleAdres != null) poleAdres.setText("");
        if (poleDataUrodzenia != null) poleDataUrodzenia.setText("");
        if (poleWiek != null) poleWiek.setText("");
        if (polePlec != null) polePlec.setText("");
        przyciskZapisz.setEnabled(false);
    }

    private void zapiszNowyKontakt() {
        if (poleImie == null || poleTelefon == null) return;

        String imie = poleImie.getText().trim();
        String telefon = poleTelefon.getText().trim();
        String adres = poleAdres != null ? poleAdres.getText().trim() : "";
        String data = poleDataUrodzenia != null ? poleDataUrodzenia.getText().trim() : "";
        String plec = polePlec != null ? polePlec.getText().trim() : "";

        if (imie.isEmpty() || telefon.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Name and phone number are required!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!data.isEmpty() && !data.matches("\\d{4}-\\d{2}-\\d{2}")) {
            JOptionPane.showMessageDialog(this,
                    "Date must be in format YYYY-MM-DD (e.g., 2000-02-01)",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Contact nowy = new Contact(imie, telefon, adres, data, plec);
        kontakty.add(nowy);

        odswiezListeKontaktow();

        int nowyIndex = kontakty.size() - 1;
        listaKontaktow.setSelectedIndex(nowyIndex);
        if (poleWiek != null) {
            int wiek = nowy.calculateAge();
            poleWiek.setText(wiek + " years");
        }

        przyciskZapisz.setEnabled(true);

        JOptionPane.showMessageDialog(this,
                "New contact saved successfully!\nAge calculated: " + nowy.calculateAge() + " years",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void zapiszIstniejacyKontakt() {
        if (wybranyIndex == -1 || wybranyIndex >= kontakty.size()) return;

        Contact kontakt = kontakty.get(wybranyIndex);
        kontakt.setName(poleImie.getText().trim());
        kontakt.setPhoneNumber(poleTelefon.getText().trim());

        if (poleAdres != null) kontakt.setAddress(poleAdres.getText().trim());
        if (poleDataUrodzenia != null) kontakt.setDateOfBirth(poleDataUrodzenia.getText().trim());
        if (polePlec != null) kontakt.setGender(polePlec.getText().trim());

        if (poleWiek != null) {
            int wiek = kontakt.calculateAge();
            poleWiek.setText(wiek + " years");
        }

        odswiezListeKontaktow();

        JOptionPane.showMessageDialog(this,
                "Contact updated successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ContactsFrame();
            }
        });
    }
    private void createUIComponents() {

    }
}