package ui;

import model.Utente;
import service.Auth;
import service.FileManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegistrazioneFrame extends JFrame {

    private JTextField nomeField;
    private JTextField cognomeField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField passwordVerificaField;
    private FileManager fileManager;

    public RegistrazioneFrame() {
        fileManager = new FileManager();

        setTitle("Registrazione utente");
        setSize(1000, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel background
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Card centrale
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(20, 30, 20, 30)
        ));

        // Titolo
        JLabel title = new JLabel("Registrazione utente");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(20));

        // Nome
        JLabel nomeLabel = new JLabel("Nome");
        nomeField = new JTextField();
        nomeField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        card.add(nomeLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(nomeField);
        card.add(Box.createVerticalStrut(15));

        // Cognome
        JLabel cognomeLabel = new JLabel("Cognome");
        cognomeField = new JTextField();
        cognomeField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        card.add(cognomeLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(cognomeField);
        card.add(Box.createVerticalStrut(15));

        // Email
        JLabel emailLabel = new JLabel("Email");
        emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        card.add(emailLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(emailField);
        card.add(Box.createVerticalStrut(15));

        // Password
        JLabel passwordLabel = new JLabel("Password");
        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        card.add(passwordLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(20));

        // Password verifica
        JLabel passwordVerificaLabel = new JLabel("Conferma password");
        passwordVerificaField = new JPasswordField();
        passwordVerificaField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        card.add(passwordVerificaLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(passwordVerificaField);
        card.add(Box.createVerticalStrut(20));

        // Bottone login
        JButton registratiButton = new JButton("Registrati");
        registratiButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registratiButton.setFocusPainted(false);
        registratiButton.setBackground(new Color(66, 133, 244));
        registratiButton.setForeground(Color.WHITE);

        card.add(registratiButton);

        mainPanel.add(card, BorderLayout.CENTER);
        add(mainPanel);

        // Evento login
        registratiButton.addActionListener(e -> registrazione());

        // Permette di premere INVIO
        getRootPane().setDefaultButton(registratiButton);
    }

    public void registrazione() {
        String nome =  nomeField.getText();
        String cognome = cognomeField.getText();
        String email = emailField.getText();
        String password = String.valueOf(passwordField.getPassword());
        String passwordVerifica = String.valueOf(passwordVerificaField.getPassword());

        if(!password.equals(passwordVerifica) || password.length() < 8) {
            JOptionPane.showMessageDialog(this,
                    "Le due password inserite non corrispondono OPPURE non rispettano i requisiti di sicurezza (almeno 8 caratteri)",
                    "Errore",
                    JOptionPane.ERROR_MESSAGE);
        }

        else {
            Utente nuovoUtente = new Utente(nome, cognome, email, password);
            if(!fileManager.addUtente(nuovoUtente)) {
                JOptionPane.showMessageDialog(this,
                        "Errore nella registrazione",
                        "Errore",
                        JOptionPane.ERROR_MESSAGE);
            }
            else {
                dispose();
                new LoginFrame().setVisible(true);
            }
        }
    }
}