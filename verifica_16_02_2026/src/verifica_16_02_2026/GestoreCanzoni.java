/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package verifica_16_02_2026;

import java.util.ArrayList;

/**
 *
 * @author lleshi.alessandro
 */
public class GestoreCanzoni {
    private FileManager f;
    private ArrayList<Canzone> canzoni;
    private float media;
    int conta = 0;
    String titolo = "";
    int punteggioMin = 10000;
    int punteggioMax = 0;


    public GestoreCanzoni() {
        f = new FileManager();
        canzoni = f.leggiFile();
    }
    
    
    
    public float calcolaMedia(){
        for(Canzone c : canzoni){
            conta = conta + 1;
            media +=c.getPunteggio();
        }
        return media/conta;
    }
    
    public int contaMaggiore(){
        
        for(Canzone c : canzoni){
            if(c.getPunteggio() > 8){
                conta++;
            }
        }
        return conta;
    }
    
    public int contaMinore(){
        int conta = 0;
        for(Canzone c : canzoni){
            if(c.getPunteggio() < 5){
                conta++;
            }
        }
        return conta;
    }
    
    public String canzoneMax(){
        for(Canzone c : canzoni){
            if(c.getPunteggio() > punteggioMax){
                punteggioMax = c.getPunteggio();
                titolo = c.getTitolo();
            }
        }
        return titolo;
    }
    
    public String canzoneMin(){
        for(Canzone c : canzoni){
            if(c.getPunteggio() < punteggioMin){
                punteggioMin = c.getPunteggio();
                titolo = c.getTitolo();
            }
        }
        return titolo;
    }
    
    public void start(){
        f.leggiFile();
        this.calcolaMedia();
        this.contaMaggiore();
        this.contaMinore();
        this.canzoneMax();
        this.canzoneMin();
        f.scrittoreFile();
    }
    
}
