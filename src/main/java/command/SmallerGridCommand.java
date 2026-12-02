package command;

import functionality.GridManager;

/**
 * Classe che rappresenta un comando concreto per ridurre la
 * dimensione della griglia gestita da GridManager.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class SmallerGridCommand implements Command {
    private final GridManager gridManager;

    /**
     * Crea una nuova istanza di SmallerGridCommand
     *
     * @param gridManager oggetto su cui verranno eseguite le operazioni
     */
    public SmallerGridCommand(GridManager gridManager) {
        this.gridManager = gridManager;
    }

    /**
     * Esegue il comando per ridurre la dimensione della griglia.
     */
    @Override
    public void execute() {
        this.gridManager.getSmaller();
    }

    /**
     * Annulla il comando precedentemente eseguito, cioè ripristina la
     * dimensione precedente della griglia aumentandola.
     */
    @Override
    public void undo() {
        this.gridManager.getBigger();
    }
}
