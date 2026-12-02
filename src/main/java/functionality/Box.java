package functionality;

import javafx.scene.Group;
import javafx.scene.shape.Shape;
import newShape.NewShape;

import java.util.List;

/**
 * Classe che aiuta a copiare, incollare e tagliare una forma
 *
 * @author: Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class Box {

    private final Group group;
    private Shape formaCopiata;  // riferimento alla forma attualmente copiata
    private boolean incollata;  // true se la forma copiata è già stata incollata

    /**
     * Crea una nuova istanza di Box
     *
     * @param group Object che contiene le forme
     */
    public Box(Group group) {
        this.group = group;
    }

    /**
     * Metodo che restituisce true se una forma è stata copiata in precedenza,
     * altrimenti false
     *
     * @return true se una forma è stata copiata in precedenza, altrimenti false
     */
    public boolean isEmpty() {
        return formaCopiata == null;
    }

    /**
     * Metodo che permette di copiare una forma
     *
     * @param shape la forma copiata
     */
    public void copy(Shape shape) {
        this.formaCopiata = duplicate(shape);
        this.incollata = false;
    }

    /**
     * Metodo che permette di duplicare una forma
     *
     * @param shape la forma da duplicare
     * @return la forma duplicata
     */
    private Shape duplicate(Shape shape) {
        String shapeString = shape.toString();
        return NewShape.stringToShape(shapeString);
    }

    /**
     * Incolla la forma copiata nel gruppo, applicando uno
     * spostamento di offset. Se la forma è già stata incollata
     * almeno una volta, viene duplicata prima di incollarla nuovamente.
     *
     * @return la forma incollata, oppure null se non esiste una forma copiata
     */
    public Shape paste() {
        if (!this.isEmpty()) {
            // Se la forma è già stata incollata una volta, crea una nuova copia da incollare
            if (incollata) {this.formaCopiata = duplicate(formaCopiata);}

            // Applica uno spostamento di offset alla nuova forma incollata
            ((NewShape) this.formaCopiata).moveOffset(5.0);
            // Aggiunge la forma al gruppo
            group.getChildren().add(formaCopiata);
            // Segnala che la forma è stata incollata almeno una volta
            incollata = true;
            return formaCopiata;
        } else {return null;}
    }

    /**
     * Metodo che permette di incollare una forma in una posizione specifica.
     *
     * @param x coordinata orizzontale in cui incollare la forma
     * @param y coordinata verticale in cui incollare la forma
     * @return la forma copiata incollata nella posizione specificata, oppure null se non esiste una forma copiata
     */
    public Shape paste(double x, double y) {
        // Verifica se esiste una forma copiata
        if (!this.isEmpty()) {
            // Se la forma è già stata incollata almeno una volta, crea una nuova copia da incollare
            if (incollata) {this.formaCopiata = duplicate(formaCopiata);}

            // Se la forma copiata è un'istanza di NewShape, la sposta nella posizione desiderata
            if (formaCopiata instanceof NewShape) {((NewShape) formaCopiata).move(x, y);}
            // Aggiunge la forma al gruppo di nodi
            group.getChildren().add(formaCopiata);
            // Segnala che la forma è stata incollata almeno una volta
            incollata = true;
            return formaCopiata;
        } else {return null;}
    }

    /**
     * Metodo che restituisce la figura copiata
     *
     * @return la figura copiata
     */
    public Shape getCopiedShape() {
        return this.formaCopiata;
    }

    /**
     * Metodo che permette di tagliare una figura
     *
     * @param shape la forma tagliata
     */
    public void cut(Shape shape) {
        if (shape != null) {
            this.copy(shape);
            group.getChildren().remove(shape);
        }
    }

    /**
     * Inserisce una figura in una posizione specifica all'interno del gruppo.
     * Questo metodo è utile, ad esempio, per ripristinare una figura nella sua
     * posizione originale durante un'operazione di undo.
     *
     * @param shape la figura da inserire
     * @param index la posizione (indice) all'interno del gruppo in cui inserire
     *              la figura
     */
    public void insertShapeAt(Shape shape, int index) {
        group.getChildren().add(index, shape);
    }

    /**
     * Restituisce la lista delle figure attualmente presenti nel gruppo. Può
     * essere utilizzato per accedere direttamente alle forme sulla scena o per
     * conoscere la loro posizione nell'ordine di rendering.
     *
     * @return la lista di nodi (figure) presenti nel gruppo
     */
    public List<javafx.scene.Node> getShapes() {
        return group.getChildren();
    }

    /**
     * Pulisce la clipboard interna rimuovendo qualsiasi riferimento alla forma
     * precedentemente copiata o tagliata. Questo metodo viene utilizzato, ad
     * esempio, durante un'operazione di undo di una copia/taglio quando non
     * esisteva alcuna forma precedentemente salvata.
     */
    public void clearClipboard() {
        this.formaCopiata = null;
        this.incollata = false;
    }

}
