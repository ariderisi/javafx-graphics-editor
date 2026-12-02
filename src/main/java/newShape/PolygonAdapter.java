package newShape;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Polygon;

import java.util.ArrayList;

/**
 * Classe che crea e gestisce un poligono.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo.
 */
public class PolygonAdapter extends Polygon implements NewShape {

    // Coordinate minime del poligono (angolo in alto a sinistra)
    private double xMin;
    private double yMin;

    // Coordinate del punto fisso usato per alcune trasformazioni (es. stretch)
    private double fixedPointX;
    private double fixedPointY;

    // Coordinate del punto medio del poligono (centroide approssimato)
    private double xMidPoint = 0;
    private double yMidPoint = 0;

    // Angolo di rotazione corrente del poligono
    private double rotationAngle = 0;

    /**
     * Crea una nuova istanza di `PolygonAdapter` date le coordinate dei vertici.
     * <p>
     * Funzionamento:
     * <ol>
     *   <li>Chiama il costruttore della superclasse `Polygon`.</li>
     *   <li>Aggiunge tutte le coordinate passate alla lista dei punti del poligono.</li>
     *   <li>Inizializza xMin e yMin con le prime coordinate (coordinate minime iniziali).</li>
     *   <li>Inizializza xMax e yMax con i valori delle prime coordinate.</li>
     *   <li>Scorre tutte le coordinate per trovare i valori minimi e massimi di x e y.</li>
     *   <li>Calcola il centroide approssimato come punto medio tra minimo e massimo per x e y.</li>
     *   <li>Imposta fixedPointX e fixedPointY alle coordinate minime (angolo in alto a sinistra del bounding box).</li>
     * </ol>
     * </p>
     *
     * @param points lista di double contenente le coordinate dei vertici del poligono (x0, y0, x1, y1, ...).
     * @throws IllegalArgumentException se il numero di coordinate non è pari o è insufficiente.
     */
    public PolygonAdapter(ArrayList<Double> points) {
        super();
        this.getPoints().addAll(points);

        if (points.size() < 2 || points.size() % 2 != 0) {
            throw new IllegalArgumentException("Deve esserci un"
                    + "numero pari di coordinate (x, y)!!");
        }

        // Inizializzazione con il primo punto
        xMin = points.get(0);
        yMin = points.get(1);
        double xMax = xMin;
        double yMax = yMin;

        // Scansiona i punti due alla volta: (x, y)
        for (int i = 0; i < points.size(); i += 2) {
            double x = points.get(i);
            double y = points.get(i + 1);

            if (x < xMin) {
                xMin = x;
            }
            if (x > xMax) {
                xMax = x;
            }
            if (y < yMin) {
                yMin = y;
            }
            if (y > yMax) {
                yMax = y;
            }
        }

        // Calcolo centro del poligono
        xMidPoint = (xMin + xMax) / 2.0;
        yMidPoint = (yMin + yMax) / 2.0;

        // Punto fisso impostato all'angolo in basso a sinistra
        fixedPointX = xMin;
        fixedPointY = yMin;
    }

    /**
     * Crea un nuova istanza di Polygon dato un array di coordinate.
     *
     * @param collection lista di double contenente le coordinate
     * @param fill       il colore di riempimento del poligono.
     * @param stroke     il colore del bordo del poligono.
     */
    public PolygonAdapter(ArrayList<Double> collection, Paint fill, Paint stroke) {
        this(collection);
        this.setFill(fill);
        this.setStroke(stroke);
    }

    /**
     * Crea un nuova istanza di Polygon dato un array di coordinate, un colore
     * di riempimento, un colore di bordo e una larghezza del bordo.
     *
     * @param collection  lista di double contenente le coordinate
     * @param fill        il colore di riempimento del poligono.
     * @param stroke      il colore del bordo del poligono.
     * @param strokeWidth la larghezza del bordo del poligono.
     */
    public PolygonAdapter(ArrayList<Double> collection,
                          Paint fill, Paint stroke, double strokeWidth) {
        this(collection, fill, stroke);
        this.setStrokeWidth(strokeWidth);
    }

    /**
     * Metodo che ritorna una stringa che rappresenta l'oggetto Polygon.
     *
     * @return {@code String} che rappresenta l'oggetto Polygon.
     */
    @Override
    public String toString() {
        String points = "";
        for (double k : this.getPoints()) {
            points = points + k + ";";
        }
        return "Polygon;"
                + this.getPoints().size() + ";"
                + points
                + this.getFill() + ";"
                + this.getStroke() + ";"
                + this.getStrokeWidth() + ";"
                + this.getRotate();

    }

    /**
     * Metodo che ritorna un Polygon da una stringa.
     *
     * @param string Stringa che rappresenta l'oggetto.
     * @return un oggetto Polygon.
     */
    public static Polygon stringToPolygon(String string) {
        String[] values = string.split(";");
        int size = Integer.parseInt(values[0]);
        ArrayList<Double> l = new ArrayList<>();
        int i;
        for (i = 1; i <= size; i++) {
            l.add(Double.parseDouble(values[i]));
        }
        Polygon p = new PolygonAdapter(
                l,
                Paint.valueOf(values[i]),
                Paint.valueOf(values[i + 1]),
                Double.parseDouble(values[i + 2]));
        p.setRotate(Double.parseDouble(values[i + 3]));
        return p;
    }

    /**
     * Sposta il poligono in modo che il suo centroide si trovi nelle coordinate specificate.
     * <p>
     * Il metodo calcola lo spostamento necessario per portare il centroide del poligono
     * nelle coordinate \((x, y)\). Se lo spostamento porterebbe il poligono fuori dal
     * primo quadrante (coordinate negative), corregge lo spostamento per mantenere il
     * bounding box all'interno dell'area positiva.
     * Aggiorna tutte le coordinate dei vertici, il punto minimo (xMin, yMin) e il centroide.
     * </p>
     *
     * @param x nuova coordinata x del centroide desiderato
     * @param y nuova coordinata y del centroide desiderato
     */
    @Override
    public void move(double x, double y) {
        // 1) Conserviamo i valori “prima del move” di:
        //    - xMin, yMin (angolo in alto a sinistra del bounding box esistente)
        //    - xMidPoint, yMidPoint (centroide corrente)
        double oldMinX = this.xMin;
        double oldMinY = this.yMin;
        double oldMidX = this.xMidPoint;
        double oldMidY = this.yMidPoint;

        // 2) Calcoliamo dx/dy “desiderati” affinché il centroide finisca in (x, y)
        double dx = x - oldMidX;
        double dy = y - oldMidY;

        // 3) Calcoliamo quale sarebbe il bounding box minore (X, Y) se applicassimo dx/dy in toto
        double proposedMinX = oldMinX + dx;
        double proposedMinY = oldMinY + dy;

        // 4) Se uno di questi nuovi min < 0, correggiamo dx/dy in modo che
        //    proposedMinX >= 0 e proposedMinY >= 0
        if (proposedMinX < 0) {
            // Se proposedMinX < 0, spostiamo orizzontalmente di -oldMinX:
            dx = -oldMinX;
        }
        if (proposedMinY < 0) {
            // Se proposedMinY < 0, spostiamo verticalmente di -oldMinY:
            dy = -oldMinY;
        }

        // 5) A questo punto dx/dy sono “vincolati” in modo che
        //    l’angolo superiore-sinistro (oldMinX+dx, oldMinY+dy) sia >= (0,0).
        //    Passiamo subito a traslare tutti i vertici di (dx, dy).
        java.util.List<Double> pts = this.getPoints();
        for (int i = 0; i < pts.size(); i += 2) {
            // i = indice di x_i
            // i+1 = indice di y_i
            double oldX = pts.get(i);
            double oldY = pts.get(i + 1);
            pts.set(i, oldX + dx);
            pts.set(i + 1, oldY + dy);
        }

        // 6) Aggiorniamo le coordinate di xMin, yMin, xMidPoint, yMidPoint:
        //    – Il nuovo xMin è oldMinX + dx (e deve già essere >= 0)
        //    – Il nuovo yMin è oldMinY + dy (>= 0)
        this.xMin = oldMinX + dx;
        this.yMin = oldMinY + dy;
        //    – Il nuovo punto medio (centroide) è oldMidPoint + (dx, dy)
        this.xMidPoint = oldMidX + dx;
        this.yMidPoint = oldMidY + dy;
    }


    /**
     * Metodo che permette di stretchare il poligono.
     *
     * @param x coordinate orizzontali dell'estremità.
     * @param y coordinate verticali dell'estremità.
     */
    @Override
    public void stretch(double x, double y) {
        // Calcola i valori massimi delle coordinate x e y rispetto al punto fisso e al centroide
        double xMax = this.fixedPointX + (this.xMidPoint - this.fixedPointX) * 2;
        double yMax = this.fixedPointY + (this.yMidPoint - this.fixedPointY) * 2;

        // Calcola i fattori di incremento per x e y per lo stretch
        double xIncrement = (x - this.fixedPointY) / (xMax - this.fixedPointY);
        double yIncrement = (y - this.fixedPointY) / (yMax - this.fixedPointY);

        // Applica lo stretch solo se i fattori di stretch sono diversi da zero
        if (xIncrement != 0 && yIncrement != 0) {
            int i = 0;
            // Aggiorna ogni punto del poligono in base ai nuovi fattori di scala
            for (double k : this.getPoints()) {
                if (i % 2 == 0) { // Coordinate x
                    this.getPoints().set(i, this.fixedPointX + (k - this.fixedPointX) * xIncrement);
                } else { // Coordinate y
                    this.getPoints().set(i, this.fixedPointY + (k - this.fixedPointY) * yIncrement);
                }
                i++;
            }

            // Aggiorna il centroide dopo lo stretch
            this.xMidPoint = this.fixedPointX + (x - this.fixedPointX) / 2;
            this.yMidPoint = this.fixedPointY + (y - this.fixedPointY) / 2;

            // Aggiorna le coordinate minime
            xMin = Math.min(fixedPointX, x);
            yMin = Math.min(fixedPointY, y);
        }
    }

    /**
     * Metodo che permette di ridimensionare il poligono.
     *
     * @param r fattore di ridimensionamento.
     */
    @Override
    public void newResize(double r) {
        // Indice per scorrere le coordinate
        int i = 0;
        double t;

        // Scorre tutti i punti del poligono
        for (double k : this.getPoints()) {
            if (i % 2 == 0) { // Coordinate x
                // Calcola la nuova coordinata x rispetto al centroide e al fattore di scala r
                t = xMidPoint + (k - this.xMidPoint) * r;
                // Viene sostituita la coordinata x del punto corrente
                this.getPoints().set(i, t);
                // Aggiorna xMin se necessario
                if (t < xMin) {
                    xMin = t;
                }
            } else { // Coordinate y
                // Calcola la nuova coordinata y rispetto al centroide e al fattore di scala r
                t = yMidPoint + (k - this.yMidPoint) * r;
                // Viene sostituita la coordinata y del punto corrente
                this.getPoints().set(i, t);
                // Aggiorna yMin se necessario
                if (t < yMin) {
                    yMin = t;
                }
            }
            i++;
        }
        // Aggiorna il punto fisso alle nuove coordinate minime
        this.fixedPointX = xMin;
        this.fixedPointY = yMin;
    }

    @Override
    public void rotate(double r) {
        this.setRotate(r);
    }

    @Override
    public double getRotationAngle() {
        return this.rotationAngle;
    }

    @Override
    public void setRotationAngle(double rotationAngle) {
        this.rotationAngle = rotationAngle;
        this.rotate(rotationAngle);
    }

    @Override
    public void mirrorVertical() {
        this.setRotate(-this.getRotate());
    }

    @Override
    public void mirrorHorizontal() {
        this.setRotate(180 - this.getRotate());
    }

    @Override
    public void moveOffset(double r) {
        this.move(this.xMidPoint + r, this.yMidPoint + r);
    }

    @Override
    public String toCustomString() {
        StringBuilder sb = new StringBuilder("polygon");
        for (Double d : getPoints()) {
            sb.append(";").append(d);
        }
        sb.append(";").append(getFill().toString());
        sb.append(";").append(getStroke() != null ? getStroke().toString() : "null");
        sb.append(";").append(getStrokeWidth());
        return sb.toString();
    }


    public static PolygonAdapter fromCustomString(String s) {
        String[] p = s.split(";");
        java.util.ArrayList<Double> points = new java.util.ArrayList<>();
        for (int i = 1; i < p.length - 1; i++) {
            try {
                points.add(Double.parseDouble(p[i].replace(",", ".")));
            } catch (NumberFormatException ex) {
                break;
            }
        }

        PolygonAdapter poly = new PolygonAdapter(points);
        poly.setFill(javafx.scene.paint.Color.web(p[points.size() + 1].replace("0x", "#")));

        if (p.length > points.size() + 2) {
            poly.setStroke(javafx.scene.paint.Color.web(p[points.size() + 2].replace("0x", "#")));
        }
        if (p.length > points.size() + 3) {
            poly.setStrokeWidth(Double.parseDouble(p[points.size() + 3].replace(",", ".")));
        }

        return poly;
    }
}
