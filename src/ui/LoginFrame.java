package ui;

import service.Auth;
import model.Utente;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private Auth auth;

    public LoginFrame() {

        auth = new Auth();

        setTitle("Login");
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
        JLabel title = new JLabel("Area riservata");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(20));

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

        // Bottone login
        JButton loginButton = new JButton("Accedi");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setFocusPainted(false);
        loginButton.setBackground(new Color(66, 133, 244));
        loginButton.setForeground(Color.WHITE);

        // Bottone reset
        JButton resetButton = new JButton("Reset campi");
        resetButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        resetButton.setFocusPainted(false);
        resetButton.setBackground(new Color(66, 133, 244));
        resetButton.setForeground(Color.WHITE);

        // Bottone registrazione
        JButton registrazioneButton = new JButton("Registrazione");
        registrazioneButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registrazioneButton.setFocusPainted(false);
        registrazioneButton.setBackground(new Color(66, 133, 244));
        registrazioneButton.setForeground(Color.WHITE);

        card.add(loginButton);
        card.add(resetButton);
        card.add(registrazioneButton);

        mainPanel.add(card, BorderLayout.CENTER);
        add(mainPanel);

        // Evento login
        loginButton.addActionListener(e -> login());
        resetButton.addActionListener(e -> reset());
        registrazioneButton.addActionListener(e -> registrazione());

        // Permette di premere INVIO
        getRootPane().setDefaultButton(loginButton);
    }

    private void reset() {
        emailField.setText("");
        passwordField.setText("");
        emailField.requestFocus();
    }

    private void login() {

        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        Utente u = auth.controlla(email, password);

        if (u != null) {
            dispose();
            new AreaRiservataFrame(u);
        }
        else {
            JOptionPane.showMessageDialog(this,
                    "Credenziali errate",
                    "Errore",
                    JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            passwordField.requestFocus();
        }
    }

    private void registrazione() {
        dispose();
        new RegistrazioneFrame().setVisible(true);
    }
}