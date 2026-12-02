package functionality;

import javafx.scene.layout.GridPane;

/**
 * Classe che permette di gestire un array di griglie (GridPane)
 * Mostra una sola griglia alla volta e permette di aumentare o diminuire la "dimensione" della
 * griglia visualizzata (passando ad un'altra preconfigurata nell'array)
 * 
 * author: Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class GridManager {
    // Array di griglie disponibili
    private final GridPane[] grids;
    // Indice della griglia attualmente visualizzata
    private int indiceCorrenteGriglia;
    // Flag che indica se la griglia è attualmente visibile
    private boolean grigliaOn;

    /**
     * Costruttore che inizializza la classe GridManager
     *
     * @param grids array di griglie da gestire
     */
    public GridManager(GridPane[] grids) {
        this.grids = grids;
        // Parte da una griglia "media" al centro dell'array
        this.indiceCorrenteGriglia = grids.length / 2;
        this.grigliaOn = false;

        // Imposta l'opacità di tutte le griglie al 30% (visibilità leggera)
        for (GridPane grid : grids) {grid.setOpacity(0.3);}
    }

    /**
     * Metodo che aumenta la dimensione della griglia
     * (passa alla prossima nell'array)
     */
    public void getBigger() {
        if (grigliaOn) {
            if (indiceCorrenteGriglia < grids.length - 1) {
                indiceCorrenteGriglia++;
                // Nasconde la griglia precedente
                grids[indiceCorrenteGriglia - 1].setGridLinesVisible(false);
                // Mostra la nuova griglia
                grids[indiceCorrenteGriglia].setGridLinesVisible(true);
            }
        }
    }

    /**
     * Metodo che riduce la dimensione della griglia
     * (passa alla precedente nell'array)
     */
    public void getSmaller() {
        if (grigliaOn) {
            if (indiceCorrenteGriglia > 0) {
                indiceCorrenteGriglia--;
                // Nasconde la griglia precedente
                grids[indiceCorrenteGriglia + 1].setGridLinesVisible(false);
                // Mostra la nuova griglia
                grids[indiceCorrenteGriglia].setGridLinesVisible(true);
            }
        }
    }

    /**
     * Metodo che attiva/disattiva la visualizzazione della griglia corrente
     */
    public void gridSwitch() {
        if (grigliaOn) {
            grigliaOn = false;
            grids[indiceCorrenteGriglia].setGridLinesVisible(false);
        } else {
            grigliaOn = true;
            grids[indiceCorrenteGriglia].setGridLinesVisible(true);
        }
    }
}
