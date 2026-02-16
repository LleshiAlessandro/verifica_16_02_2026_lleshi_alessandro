/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package verifica_16_02_2026;

/**
 *
 * @author lleshi.alessandro
 */
public class Canzone {
    private String titolo;
    private String autore;
    private String dataUscita;
    private int punteggio;

    public Canzone(String titolo, String autore, String dataUscita, int punteggio) {
        this.titolo = titolo;
        this.autore = autore;
        this.dataUscita = dataUscita;
        this.punteggio = punteggio;
    }

    public int getPunteggio() {
        return punteggio;
    }

    public String getTitolo() {
        return titolo;
    }
    
    
}
