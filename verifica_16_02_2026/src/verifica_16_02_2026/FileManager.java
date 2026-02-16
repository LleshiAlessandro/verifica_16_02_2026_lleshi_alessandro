/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package verifica_16_02_2026;

import java.io.*;
import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author lleshi.alessandro
 */
public class FileManager {
    private String file = "canzoni_trap.txt";
    private String fileScritto = "output.txt";
    private ArrayList<Canzone> canzoni = new ArrayList();
    
    public ArrayList<Canzone> leggiFile(){
        try(BufferedReader reader = new BufferedReader( new FileReader(file))){
            String line;
            reader.readLine();
            while((line = reader.readLine()) != null){
                String[] column = line.split(";");
                Canzone c = new Canzone(column[0], column[1],column[2],Integer.parseInt(column[3]));
                canzoni.add(c);
            }
        }
            catch(IOException e){

            }
            return canzoni;
    }
        
    public void scrittoreFile(){
        GestoreCanzoni gestore = new GestoreCanzoni();
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileScritto))){
            writer.write("Punteggio medio delle canzoni: " + gestore.calcolaMedia() + "\n" + "\n" + "Numero di canzoni con punteggio superiore a 8: " + gestore.contaMaggiore() + "\n" + "Numero di canzoni con punteggio inferiore a 5: " + gestore.contaMinore() + "\n" + "\n" + "La canzone con il punteggio più alto e': " + gestore.canzoneMax() + "\n" + "La canzone con il punteggio più basso e': " + gestore.canzoneMin());
        }
        catch(IOException e){

        }
    }
}
