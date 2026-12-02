package tools;

import javafx.scene.shape.Shape;
import newShape.PolygonAdapter;

import java.util.ArrayList;

/**
 * Classe che permette di creare un nuovo poligono.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class PolygonTool extends Tool {
    // Lista di coordinate del poligono
    private final ArrayList<Double> list = new ArrayList<>();

    /**
     * Metodo che restituisce una forma rappresentante il poligono.
     *
     * @param x coordinate dell'asse orizzontale
     * @param y coordinate dell'asse verticale
     * @return una forma rappresentante il poligono
     */
    @Override
    public Shape setEndPoint(double x, double y) {
        this.list.add(x);
        this.list.add(y);
        return new PolygonAdapter(list);
    }

    public void setList(ArrayList<Double> list) {
        this.list.clear();
        this.list.addAll(list);
    }
}
