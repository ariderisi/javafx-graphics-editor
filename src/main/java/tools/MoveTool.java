package tools;

import javafx.scene.shape.Shape;

/**
 * Classe che rappresenta lo strumento di spostamento di una forma.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class MoveTool extends ShapeTool {

    /**
     * Imposta la posizione finale della shape spostandola alle coordinate (x, y).
     * Se la shape non è stata inizializzata, lancia un'eccezione IllegalStateException.
     * Restituisce la shape aggiornata.
     *
     * @param x coordinata X finale
     * @param y coordinata Y finale
     * @return la shape spostata alle nuove coordinate
     * @throws IllegalStateException se la shape non è inizializzata
     */

    @Override
    public Shape setEndPoint(double x, double y) {
        if (this.shape != null) {
            this.shape.move(x, y);
        }
        return (Shape) this.shape;
    }
}