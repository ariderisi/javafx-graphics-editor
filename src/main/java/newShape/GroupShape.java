package newShape;

import javafx.scene.Group;
import javafx.scene.Node;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe che raggruppa più forme in un unico oggetto.
 * Composite di NewShape.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class GroupShape extends Group implements NewShape {
    private final List<NewShape> childrenShapes;

    /**
     * Costruisce un nuovo gruppo di forme a partire da una lista di oggetti `NewShape`.
     * Ogni forma viene aggiunta sia alla lista interna che ai nodi figli del gruppo JavaFX.
     *
     * @param shapes lista di oggetti `NewShape` da raggruppare in questo gruppo
     */
    public GroupShape(List<NewShape> shapes) {
        this.childrenShapes = new ArrayList<>(shapes);
        for (NewShape shape : shapes) {
            // ogni NewShape è anche un Node (adapter o GroupShape)
            this.getChildren().add((Node) shape);
        }
    }

    /**
     * Aggiunge una forma figlia al gruppo.
     * La forma viene aggiunta sia alla lista interna che ai nodi figli del gruppo JavaFX.
     *
     * @param child la forma `NewShape` da aggiungere al gruppo
     */
    public void addChild(NewShape child) {
        childrenShapes.add(child);
        this.getChildren().add((Node) child);
    }

    /**
     * Rimuove una forma figlia dal gruppo.
     * La forma viene rimossa sia dalla lista interna che dai nodi figli del gruppo JavaFX.
     *
     * @param child la forma `NewShape` da rimuovere dal gruppo
     */
    public void removeChild(NewShape child) {
        childrenShapes.remove(child);
        this.getChildren().remove((Node) child);
    }

    /**
     * Restituisce una copia della lista delle forme figlie di questo gruppo.
     * La lista restituita è una nuova istanza e modifiche su di essa non influenzano il gruppo.
     *
     * @return una lista di oggetti `NewShape` che rappresentano le forme figlie del gruppo
     */
    public List<NewShape> getChildrenShapes() {
        return new ArrayList<>(childrenShapes);
    }

    /**
     * Sposta il gruppo di forme di una certa quantità lungo gli assi X e Y.
     *
     * @param x valore di traslazione sull'asse X
     * @param y valore di traslazione sull'asse Y
     */
    @Override
    public void move(double x, double y) {
        // Sposta il gruppo
        this.setTranslateX(this.getTranslateX() + x);
        this.setTranslateY(this.getTranslateY() + y);
    }

    /**
     * Applica una trasformazione di stretch (allungamento o riduzione) a tutte le forme figlie del gruppo,
     * utilizzando le coordinate specificate come riferimento per la trasformazione.
     *
     * @param x coordinata orizzontale di riferimento per lo stretch
     * @param y coordinata verticale di riferimento per lo stretch
     */
    @Override
    public void stretch(double x, double y) {
        for (NewShape s : childrenShapes) {
            s.stretch(x, y);
        }
    }

    /**
     * Ridimensiona proporzionalmente tutte le forme figlie del gruppo,
     * applicando il fattore di ridimensionamento specificato.
     *
     * @param r fattore di ridimensionamento da applicare alle forme figlie
     */
    @Override
    public void newResize(double r) {
        for (NewShape s : childrenShapes) {
            s.newResize(r);
        }
    }

    /**
     * Ruota il gruppo di forme di un certo angolo rispetto alla posizione attuale.
     *
     * @param r angolo in gradi da aggiungere alla rotazione corrente del gruppo
     */
    @Override
    public void rotate(double r) {
        this.setRotate(this.getRotate() + r);
    }

    /**
     * Restituisce l'angolo di rotazione corrente del gruppo.
     *
     * @return angolo di rotazione in gradi
     */
    @Override
    public double getRotationAngle() {
        return this.getRotate();
    }

    /**
     * Imposta l'angolo di rotazione del gruppo e aggiorna la rotazione visiva.
     *
     * @param rotationAngle angolo di rotazione in gradi da impostare per il gruppo
     */
    @Override
    public void setRotationAngle(double rotationAngle) {
        this.setRotate(rotationAngle);
    }

    /**
     * Esegue una riflessione verticale (specchiatura lungo l'asse Y) su tutte le forme figlie del gruppo.
     * Ogni forma figlia applicherà la propria trasformazione di mirror verticale.
     */
    @Override
    public void mirrorVertical() {
        for (NewShape s : childrenShapes) {
            s.mirrorVertical();
        }
    }

    /**
     * Esegue una riflessione orizzontale (specchiatura lungo l'asse Y) su tutte le forme figlie del gruppo.
     * Ogni forma figlia applicherà la propria trasformazione di mirror orizzontale.
     */
    @Override
    public void mirrorHorizontal() {
        for (NewShape s : childrenShapes) {
            s.mirrorHorizontal();
        }
    }

    /**
     * Applica uno spostamento di offset a tutte le forme figlie del gruppo,
     * utile ad esempio dopo un'operazione di incolla per evitare sovrapposizioni.
     *
     * @param r distanza di offset da applicare alle forme figlie dopo il paste
     */
    @Override
    public void moveOffset(double r) {
        for (NewShape s : childrenShapes) {
            s.moveOffset(r);
        }
    }

    /**
     * Restituisce una rappresentazione testuale del gruppo e delle sue forme figlie.
     *
     * @return una stringa che rappresenta il gruppo e tutte le forme figlie serializzate
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("GROUP;");
        for (NewShape s : childrenShapes) {
            sb.append(s.toString()).append("|");
        }
        return sb.toString();
    }

    /**
     * Restituisce una rappresentazione personalizzata del gruppo e delle sue forme figlie.
     * Questo metodo non è ancora supportato per GroupShape.
     *
     * @return una stringa che rappresenta il gruppo in formato personalizzato
     * @throws UnsupportedOperationException sempre, perché il metodo non è implementato
     */
    @Override
    public String toCustomString() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}