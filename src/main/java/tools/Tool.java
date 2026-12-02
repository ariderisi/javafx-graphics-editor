package tools;

import javafx.scene.shape.Shape;

/**
 * <p>
 * Classe astratta che rappresenta uno strumento di disegno.</p>
 * Contiene le coordinate di inizio e fine della forma.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public abstract class Tool {

    public double xStart;
    public double yStart;
    public double xEnd;
    public double yEnd;

    /**
     * <p>
     * Metodo che permette di "registrare il punto iniziale" della forma.</p>
     * Restituisce <b>void</b> perché non viene ancora creata nessuna forma,
     * <i>non si hanno ancora le dimensioni della figura</i>. Si salva solo il
     * punto iniziale, ovvero l'angolo superiore sx.</p>
     *
     * @param x coordinata orizzontale (ascissa) del punto iniziale
     * @param y coordinata verticale (ordinata) del punto iniziale
     */
    public void setStartPoint(double x, double y) {
        this.xStart = x;
        this.yStart = y;
    }

    /**
     * Metodo che permette di "registrare il punto finale" della forma
     * Restituisce Shape perché quando si rilascia il mouse, si hanno entrambe
     * coordinate, e quindi si può creare la forma effettiva.
     * <p>
     * Ovviamente è un metodo <i>astratto</i> perché ogni forma ha una sua
     * rappresentazione.</p>
     *
     * @param x coordinata orizzontale (ascissa) del punto finale
     * @param y coordinata verticale (ordinata) del punto finale
     * @return Shape
     */
    public abstract Shape setEndPoint(double x, double y);

    public double getxStart() {
        return xStart;
    }

    public void setxStart(double xStart) {
        this.xStart = xStart;
    }

    public double getyStart() {
        return yStart;
    }

    public void setyStart(double yStart) {
        this.yStart = yStart;
    }

    public double getxEnd() {
        return xEnd;
    }

    public void setxEnd(double xEnd) {
        this.xEnd = xEnd;
    }

    public double getyEnd() {
        return yEnd;
    }

    public void setyEnd(double yEnd) {
        this.yEnd = yEnd;
    }

}
