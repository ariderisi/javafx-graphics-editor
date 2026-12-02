package command;

import functionality.GridManager;

/**
 * Classe che permette di ingrandire una griglia gestita da
 * GridManager.
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class BiggerGridCommand implements Command {

    private GridManager gridManager;

    /**
     * Crea una nuova istanza di BiggerGridCommand
     *
     * @param gridManager l'istanza di GridManager su cui eseguire le operazioni
     */
    public BiggerGridCommand(GridManager gridManager) {
        this.gridManager = gridManager;
    }

    /**
     * Esegue il comando per ingrandire la griglia.
     */
    @Override
    public void execute() {
        this.gridManager.getBigger();
    }

    /**
     * Annulla il comando eseguito precedentemente, riducendo la griglia.
     */
    @Override
    public void undo() {
        this.gridManager.getSmaller();
    }
}
