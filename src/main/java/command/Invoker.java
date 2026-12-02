package command;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Classe Invoker che gestisce l'esecuzione e l'annullamento dei comandi.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class Invoker {

    // Istanza Singleton dell'Invoker
    private static Invoker instance;
    // Stack delle operazioni eseguite
    private final Deque<Command> operazioni;

    /**
     * Crea un'istanza di Invoker.
     */
    private Invoker() {
        operazioni = new ArrayDeque<>();
    }

    /**
     * Restituisce l'istanza singleton di Invoker.
     *
     * @return l'istanza di Invoker
     */
    public static Invoker getInstance() {
        if (instance == null) {
            instance = new Invoker();
        }
        return instance;
    }

    /**
     * Esegue un comando e lo aggiunge allo stack delle operazioni.
     *
     * @param command il comando da eseguire
     */
    public void execute(Command command) {
        operazioni.addLast(command);
        command.execute();
    }

    /**
     * Annulla l'ultimo comando eseguito, se presente.
     */
    public void undo() {
        if (!this.operazioni.isEmpty()) {
            Command last = this.operazioni.removeLast();
            last.undo();
        }
    }
}