package functionality;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.shape.Shape;
import javafx.stage.FileChooser;
import newShape.NewShape;

import java.io.*;
import java.util.Locale;
import java.util.Scanner;

/**
 * La classe FileOptions gestice il caricamento/salvataggio delle forme da/in
 * file di testo 
 *
 * @author: Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class FileOptions {

    /**
     * Metodo che permette di caricare un foglio di disegno salvato all'interno
     * di un file. Cliccando sul pulsante 'Load' si apre una finestra di
     * selezione in cui l'utente può scegliere un file (.txt) in cui è stato
     * salvato un foglio di disegno. Una volta scelto il file, il contenuto (le
     * forme) viene caricato nel disegno.
     *
     * @param group Group su cui aggiungere le forme
     */
    public static void caricaFile(Group group) {
        FileChooser fileChooser = new FileChooser();
        try (Scanner i = new Scanner(new BufferedReader
                (new FileReader(fileChooser.showOpenDialog(null).getPath())))) {
            group.getChildren().clear();
            i.useLocale(Locale.US);
            i.useDelimiter("\n");
            while (i.hasNext()) {
                String shapeString = i.next();
                Shape s = NewShape.stringToShape(shapeString);
                group.getChildren().add(s);
            }
        } catch (Exception ignored) {}
    }

    /**
     * Metodo che consente di salvare il foglio di disegno all'interno di un
     * file. Cliccando sul pulsante 'Save', si apre una finestra di selezione
     * in cui l'utente può scegliere un file (.txt) da usare come destinazione
     * per il salvataggio.
     *
     * @param group Il Group che contiene le forme da salvare
     */
    public static void salvaFile(Group group) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("File Text", "*.txt")
        );
        try (PrintWriter o = new PrintWriter(new BufferedWriter
                (new FileWriter(fileChooser.showSaveDialog(null).getPath())))) {
            for (Node i : group.getChildren()) {
                Shape s = (Shape) i;
                o.write(s.toString() + "\n");
            }
        } catch (Exception ignored) {}
    }

}
