package command;

import newShape.NewShape;

/**
 * Classe che implementa il comando di rotazione per un oggetto di tipo NewShape.
 * Segue il pattern Command, permettendo di eseguire e annullare la rotazione.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class RotateCommand implements Command {
    
    private final NewShape shape; // Oggetto da ruotare
    private final double rotationAngle;  // Angolo di rotazione da applicare
    private double oldAngle;  // Angolo originale della forma prima della rotazione, per l'annullamento

    /**
     * Crea una nuova istanza di RotateCommand
     *
     * @param shape         L'oggetto da ruotare
     * @param rotationAngle L'angolo in gradi di cui ruotare la forma
     */
    public RotateCommand(NewShape shape, double rotationAngle) {
        this.shape = shape;
        this.rotationAngle = rotationAngle;
    }

    /**
     * Esegue il comando: salva l'angolo attuale della forma e imposta quello nuovo.
     */
    public void execute() {
        this.oldAngle = this.shape.getRotationAngle(); // Salva l'angolo attuale per il possibile undo
        this.shape.setRotationAngle(this.rotationAngle); // Imposta il nuovo angolo
    }

    /**
     * Annulla il comando: ripristina l'angolo precedente della forma.
     */
    public void undo() {
        this.shape.setRotationAngle(this.oldAngle);
    }
}
