package tools;

import javafx.scene.shape.Shape;
import javafx.scene.text.Font;
import newShape.TextAdapter;

/**
 * Strumento per creare e posizionare oggetti/figure di testo sulla finestra.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class TextTool extends Tool {
    // Testo da visualizzare nell'oggetto TextAdapter.
    private String text = "";

    /**
     * Imposta il punto finale del testo e restituisce una forma che lo rappresenta.
     *
     * @param x coordinata orizzontale (ascissa) del punto finale
     * @param y coordinata verticale (ordinata) del punto finale
     * @return una forma di tipo Shape che rappresenta il testo
     */
    @Override
    public Shape setEndPoint(double x, double y) {
        // Salva le coordinate finali fornite come parametri
        this.xEnd = x;
        this.yEnd = y;
        // Crea un oggetto TextAdapter con il punto iniziale e il testo da visualizzare
        TextAdapter t = new TextAdapter(xStart, yStart, text);
        // Imposta un font di dimensione 1 per il testo (può essere modificato successivamente)
        t.setFont(Font.font(1));
        // Restituisce l'oggetto TextAdapter come forma grafica
        return t;
    }

    /**
     * Restituisce il testo corrente da visualizzare.
     *
     * @return il contenuto testuale attualmente impostato
     */
    public String getText() {
        return text;
    }

    /**
     * Imposta il testo da visualizzare.
     *
     * @param text la nuova stringa di testo da associare all'oggetto grafico
     */
    public void setText(String text) {
        this.text = text;
    }
}
