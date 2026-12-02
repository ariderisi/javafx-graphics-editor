package functionality;

import javafx.stage.FileChooser;
import javafx.stage.Window;
import newShape.NewShape;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Classe che gestisce l'importazione e l'esportazione
 * di una singola forma personalizzata ({@link NewShape}) tramite file con estensione .lib.
 *
 * <p>
 * Ogni file .lib può contenere una sola forma, salvata nel formato restituito da {@code toCustomString()}.
 * </p>
 *
 * Autori: Arianna De Risi, Annachiara Coccia,  
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class LibraryOptions {

    /**
     * Importa una forma da un file .lib selezionato dall'utente.
     * <p>
     * Il file deve contenere una singola riga in formato {@code toCustomString()}.
     * </p>
     *
     * @param parentWindow la finestra principale dell'applicazione
     * @return la forma importata, oppure {@code null} se non è stato selezionato nessun file o se il file è vuoto
     */
    public static List<NewShape> importaLibreria(Window parentWindow) {
        List<NewShape> shapes = new ArrayList<>();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Importa Libreria");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("File Libreria", "*.lib")
        );

        File file = fileChooser.showOpenDialog(parentWindow);
        if (file == null) {
            System.out.println("Nessun file selezionato");
            return shapes;
        }

        try (Scanner scanner = new Scanner(new BufferedReader(new FileReader(file)))) {
            scanner.useLocale(Locale.US);
            scanner.useDelimiter("\n");


            while (scanner.hasNext()) {
                String line = scanner.next().trim();
                if (!line.isEmpty()) {
                    NewShape shape = NewShape.fromCustomString(line);
                    shapes.add(shape);
                    System.out.println("Forma importata: " + line);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return shapes;
    }

    /**
     * Esporta una singola forma in un file .lib selezionato dall'utente.
     * <p>
     * Mostra una finestra di dialogo per la selezione del file di destinazione.
     * Il contenuto del file viene sovrascritto con la stringa restituita da {@code shape.toCustomString()}.
     * </p>
     *
     * @param shapes        la forma da esportare
     * @param parentWindow la finestra principale dell'applicazione
     */
    public static void esportaLibreria(List<NewShape> shapes, Window parentWindow) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Esporta Libreria");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("File Libreria", "*.lib")
        );

        File file = fileChooser.showSaveDialog(parentWindow);
        if (file == null) {
            System.out.println("Nessun file selezionato per l’esportazione");
            return;
        }

        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(file)))) {
            for (NewShape shape : shapes) {
                writer.write(shape.toCustomString() + "\n");
                System.out.println("Salvata: " + shape.toCustomString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
