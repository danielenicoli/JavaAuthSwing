package ui;

import model.Utente;

import javax.swing.*;
import java.awt.*;

public class AreaRiservataFrame extends JFrame {

    public AreaRiservataFrame(Utente utente) {
        setTitle("Area riservata");
        setSize(300,150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel label = new JLabel(
                "Benvenuto " + utente.getNome() + " " + utente.getCognome(),
                SwingConstants.CENTER
        );

        add(label, BorderLayout.CENTER);

        setVisible(true);
    }
}