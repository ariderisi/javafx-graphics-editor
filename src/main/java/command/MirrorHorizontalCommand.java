package command;

import newShape.NewShape;

/**
 * La classe MirrorHorizontalCommand supporta l'operazione di mirroring di una
 * forma orizzontalmente.
 *
 * @author: Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class MirrorHorizontalCommand implements Command {

    private final NewShape forma;

    /**
     * Crea una nuova istanza di MirrorHorizontalCommand
     *
     * @param forma la forma da specchiare
     */
    public MirrorHorizontalCommand(NewShape forma) {
        this.forma = forma;
    }

    @Override
    public void execute() {
        forma.mirrorHorizontal();
    }

    @Override
    public void undo() {
        forma.mirrorHorizontal();
    }

}
