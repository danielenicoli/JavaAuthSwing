package service;

import model.Utente;

import java.util.ArrayList;

public class Auth {
    private static final String file = "Utenti.csv";
    private ArrayList<Utente> utenti;

    public Auth() {
        FileManager fileManager = new FileManager();
        utenti = fileManager.getUtenti(file);
    }

    public Utente controlla(String email, String password) {
        for(Utente utente : utenti) {
            if(utente.getEmail().equals(email) && utente.getPassword().equals(password)) {
                return utente;
            }
        }

        return null;
    }
}
