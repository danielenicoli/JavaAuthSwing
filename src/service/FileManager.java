package service;

import model.Utente;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private final String SEPARATORE = ";";
    private final String ARCHIVIO = "Utenti.csv";

    public ArrayList<Utente> getUtenti(String pathUtenti){
        ArrayList<Utente> utenti = new ArrayList<Utente>();
        File archivioUtenti = new File(pathUtenti);

        if(archivioUtenti.exists()){
            try(BufferedReader br = new BufferedReader(new FileReader(archivioUtenti.getAbsolutePath()))){
                String linea; // Mario;Rossi;mario.rossi@example.com;password

                while((linea = br.readLine()) != null){
                    String campi[] = linea.split(SEPARATORE);

                    String nome = campi[0];
                    String cognome = campi[1];
                    String email = campi[2];
                    String password = campi[3];

                    utenti.add(new Utente(nome, cognome, email, password));
                }
            }
            catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
            catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        else {
            System.out.println("Nessun utente esistente");
        }


        return utenti;
    }

    private boolean checkUtente(String email) {
        ArrayList<Utente> utentiEsistenti = getUtenti(ARCHIVIO);
        for(Utente utente : utentiEsistenti){
            if(utente.getEmail().equals(email))
                return false;
        }
        return true;
    }

    public boolean addUtente(Utente utente){
        File file = new File(ARCHIVIO);

        if (!file.exists()) {
            try {
                file.createNewFile();
            }
            catch (IOException e) {
                System.out.println("Errore durante la creazione del file: " + file.getAbsolutePath());
                return false;
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
                if(checkUtente(utente.getEmail())){
                    writer.newLine();
                    writer.write(utente.toCsv());
                    return true;
                }
                else {
                    return false;
                }
        }
        catch (IOException e) {
            System.out.println("Errore durante la scrittura del file: " + file.getAbsolutePath());
            e.printStackTrace();
        }
        return false;
    }
}
