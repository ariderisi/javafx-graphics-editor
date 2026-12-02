package command;

import javafx.scene.Node;

import java.util.List;

/**
 * Comando per ruotare un gruppo di nodi di JavaFX.
 * <ul>
 *     <li>Alla chiamata di {@code execute()}, applica ad ogni nodo un angolo di rotazione finale.</li>
 *     <li>Alla chiamata di {@code undo()}, ripristina l’angolo di rotazione originale.</li>
 * </ul>
 * 
 * Questo comando è utile per l'implementazione delle funzionalità di undo/redo
 * nelle operazioni di trasformazione grafica.
 * 
 * Ogni nodo mantiene il proprio angolo di rotazione, permettendo rotazioni indipendenti.
 * 
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */

public class RotateGroupCommand implements Command {
   
    private final List<Node> nodesToRotate;  // Lista dei nodi da ruotare
    private final List<Double> origAngles; // Angoli originali di ciascun nodo
    private final List<Double> finalAngles; // Angoli finali da applicare

    /**
     * Crea una nuova istanza di RotateGroupCommand
     *
     * @param nodesToRotate lista dei nodi da ruotare
     * @param origAngles    lista degli angoli originali dei nodi
     * @param finalAngles   lista degli angoli finali da applicare ai nodi
     */
    public RotateGroupCommand(
            List<Node> nodesToRotate,
            List<Double> origAngles,
            List<Double> finalAngles
    ) {
        this.nodesToRotate = nodesToRotate;
        this.origAngles = origAngles;
        this.finalAngles = finalAngles;
    }

    /**
     * Esegue la rotazione di tutti i nodi ai rispettivi angoli finali.
     */
    @Override
    public void execute() {
        // Imposta a ciascun nodo l'angolo di rotazione finale
        for (int i = 0; i < nodesToRotate.size(); i++) {
            Node n = nodesToRotate.get(i);
            Double angleF = finalAngles.get(i);
            n.setRotate(angleF);
        }
    }

    /**
     * Annulla la rotazione, ripristinando gli angoli originali dei nodi.
     */
    @Override
    public void undo() {
        // Ripristina l'angolo di rotazione originale
        for (int i = 0; i < nodesToRotate.size(); i++) {
            Node n = nodesToRotate.get(i);
            Double angleO = origAngles.get(i);
            n.setRotate(angleO);
        }
    }
}