package command;

import newShape.NewShape;

/**
 * La classe MirrorVerticalCommand supporta l'operazione di mirroring di una
 * forma verticalmente.
 *
 * @author: Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class MirrorVerticalCommand implements Command {

    private final NewShape forma;

    /**
     * Crea una nuova istanza di MirrorVerticalCommand
     *
     * @param forma la forma da specchiare
     */
    public MirrorVerticalCommand(NewShape forma) {
        this.forma = forma;
    }

    @Override
    public void execute() {
        forma.mirrorVertical();
    }

    @Override
    public void undo() {
        forma.mirrorVertical();
    }

}
