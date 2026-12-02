package command;

import functionality.GridManager;

/**
 * Classe che rappresenta un comando concreto che attiva o
 * disattiva lo stato della griglia in GridManager.
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class GridSwitchCommand implements Command {

    private final GridManager gridManager;

    /**
     * Crea un'istanza di GridManager.
     *
     * @param gridManager oggetto su cui viene eseguito lo switch della griglia
     */
    public GridSwitchCommand(GridManager gridManager) {
        this.gridManager = gridManager;
    }

    /**
     * Esegue il comando, cambiando lo stato della griglia (es. visibile ↔
     * invisibile).
     */
    @Override
    public void execute() {
        this.gridManager.gridSwitch();
    }

    /**
     * Annulla il comando ripetendo la stessa operazione di switch, poiché si
     * presume che gridSwitch() sia una funzione **toggle** (alternanza).
     */
    @Override
    public void undo() {
        this.gridManager.gridSwitch();
    }
}
