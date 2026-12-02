package functionality;

import tools.*;

import java.util.ArrayList;

/**
 * Classe che permette di creare e gestire diversi strumenti di disegno
 *
 * @author: Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class ToolBox {

    private final SegmentTool lineSegmentTool;
    private final EllipseTool ellipseTool;
    private final RectangleTool rectangleTool;
    private final MoveTool moveTool;
    private final StretchTool stretchTool;
    private final PolygonTool polygonTool;
    private double fattoreDiScala;
    private String text;
    private final TextTool textTool;
    private final ArrayList<Double> list = new ArrayList<>();

    /**
     * Crea una nuova istanza di ToolBox con tutti gli strumenti inizializzati
     */
    public ToolBox() {
        this.lineSegmentTool = new SegmentTool();
        this.ellipseTool = new EllipseTool();
        this.rectangleTool = new RectangleTool();
        this.moveTool = new MoveTool();
        this.stretchTool = new StretchTool();
        this.polygonTool = new PolygonTool();
        this.textTool = new TextTool();
    }

    public double getScaleFactor() {
        return fattoreDiScala;
    }

    public void setScaleFactor(double scaleFactor) {
        this.fattoreDiScala = scaleFactor;
    }

    /**
     * Metodo che restituisce uno strumento di disegno in base al nome
     *
     * @param tool stringa che rappresenta il tipo di strumento
     * @return oggetto Tool corrispondente
     */
    public Tool getShapeTool(String tool) {
        if (tool.equalsIgnoreCase("RECTANGLE")) {
            return this.rectangleTool;
        } else if (tool.equalsIgnoreCase("ELLIPSE")) {
            return this.ellipseTool;
        } else if (tool.equalsIgnoreCase("LINE")) {
            return this.lineSegmentTool;
        } else if (tool.equalsIgnoreCase("POLYGON")) {
            this.polygonTool.setList(list);
            this.list.clear();
            return this.polygonTool;
        } else if (tool.equalsIgnoreCase("TEXT")) {
            this.textTool.setText(text);
            this.text = "";
            return this.textTool;
        }
        return null;
    }

    /**
     * Metodo che ritorna una ShapeTool specificando una stringa
     *
     * @param tool string rappresenta la ShapeTool
     * @return l'oggetto ShapeTool
     */
    public ShapeTool getObjectTool(String tool) {
        if (tool.equalsIgnoreCase("MOVE")) {
            return this.moveTool;
        } else if (tool.equalsIgnoreCase("STRETCH") || tool.equalsIgnoreCase("ADD")) {
            return new StretchTool();
        }
        return null;
    }

    public SegmentTool getLineSegmentTool() {
        return lineSegmentTool;
    }

    public EllipseTool getEllipseTool() {
        return ellipseTool;
    }

    public RectangleTool getRectangleTool() {
        return rectangleTool;
    }

    public MoveTool getMoveTool() {
        return moveTool;
    }

    public StretchTool getStretchTool() {
        return stretchTool;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setList(ArrayList<Double> list) {
        this.list.addAll(list);
    }
}
