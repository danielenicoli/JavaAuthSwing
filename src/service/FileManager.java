package service;

import model.Utente;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private final String SEPARATORE = ";";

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
}
