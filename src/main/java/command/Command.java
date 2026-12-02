package command;

/**
 * Interfaccia che rappresenta un comando
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele Apuzzo
 */

public interface Command {

    // Metodo che supporta l'esecuzione di un comando
    void execute();

    // Metodo che supporta l'operazione di undo di un comando
    void undo();

}
