package newShape;

import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe di test per la classe LineAdapter.
 * Verifica la corretta creazione e serializzazione di oggetti linea personalizzati.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class LineAdapterTest {
    /**
     * Testa il costruttore base di LineAdapter.
     * Verifica che le coordinate iniziali e finali siano memorizzate correttamente.
     */
    @Test
    public void testConstructorSetsCoordinates() {
        LineAdapter line = new LineAdapter(10, 20, 30, 40);

        // Controllo delle coordinate di partenza e di arrivo
        assertEquals(10.0, line.getStartX(), 0.001);
        assertEquals(20.0, line.getStartY(), 0.001);
        assertEquals(30.0, line.getEndX(), 0.001);
        assertEquals(40.0, line.getEndY(), 0.001);
    }

    /**
     * Verifica la coerenza tra serializzazione e deserializzazione.
     * Crea una LineAdapter, la converte in stringa, poi la riconverte in oggetto.
     */
    @Test
    public void testToStringAndStringToLine() {
        // Crea una linea con colore e spessore
        LineAdapter original = new LineAdapter(15, 25, 35, 45, Color.GREEN, 1.5);
        original.setRotate(30);

        // Serializzazione in stringa
        String serialized = original.toString();

        // Rimuove il prefisso "Line;" per estrarre i dati grezzi
        String cleaned = serialized.substring(serialized.indexOf(";") + 1);

        // Parsing stringa → oggetto
        Line deserialized = LineAdapter.stringToLine(cleaned);

        // Verifica che il tipo sia corretto
        assertTrue(deserialized instanceof LineAdapter);
        LineAdapter parsed = (LineAdapter) deserialized;

        // Verifica equivalenza dei valori dopo la ricostruzione
        assertEquals(original.getStartX(), parsed.getStartX(), 0.001);
        assertEquals(original.getStartY(), parsed.getStartY(), 0.001);
        assertEquals(original.getEndX(), parsed.getEndX(), 0.001);
        assertEquals(original.getEndY(), parsed.getEndY(), 0.001);
        assertEquals(original.getStroke(), parsed.getStroke());
        assertEquals(original.getStrokeWidth(), parsed.getStrokeWidth(), 0.001);
        assertEquals(original.getRotate(), parsed.getRotate(), 0.001);
    }

    /**
     * Verifica il corretto comportamento del metodo move().
     * La nuova posizione iniziale è quella passata come parametro.
     * La lunghezza della linea resta invariata.
     */
    @Test
    public void testMove() {
        LineAdapter line = new LineAdapter(10, 20, 30, 40);
        line.move(100, 200);

        // Nuove coordinate iniziali
        assertEquals(100, line.getStartX(), 0.001);
        assertEquals(200, line.getStartY(), 0.001);

        // Coordinate finali spostate mantenendo la lunghezza (20, 20)
        assertEquals(120, line.getEndX(), 0.001);
        assertEquals(220, line.getEndY(), 0.001);
    }

    /**
     * Verifica lo stretching: modifica le coordinate finali,
     * la linea parte dal centro originale ma termina nel nuovo punto passato.
     */
    @Test
    public void testStretch() {
        LineAdapter line = new LineAdapter(0, 0, 10, 10);
        line.stretch(20, 30);

        // Nuove coordinate finali impostate manualmente
        assertEquals(20, line.getEndX(), 0.001);
        assertEquals(30, line.getEndY(), 0.001);

        // Verifica le lunghezze sugli assi
        assertEquals(20, line.getLengthX(), 0.001);
        assertEquals(30, line.getLengthY(), 0.001);
    }

    /**
     * Verifica ridimensionamento tramite fattore di scala.
     * La lunghezza si moltiplica mantenendo direzione e centro iniziale.
     */
    @Test
    public void testNewResize() {
        LineAdapter line = new LineAdapter(0, 0, 10, 10);
        line.newResize(2.0);

        // Doppia lunghezza su entrambi gli assi
        assertEquals(20, line.getEndX(), 0.001);
        assertEquals(20, line.getEndY(), 0.001);
        assertEquals(20, line.getLengthX(), 0.001);
        assertEquals(20, line.getLengthY(), 0.001);
    }

    /**
     * Verifica mirroring verticale: le coordinate X vengono invertite.
     * Anche l’angolo viene invertito (opposto).
     */
    @Test
    public void testMirrorVertical() {
        LineAdapter line = new LineAdapter(1, 2, 3, 4);
        line.setRotationAngle(45);

        double oldStartX = line.getStartX();
        double oldEndX = line.getEndX();

        line.mirrorVertical();

        // Coordinate X scambiate
        assertEquals(oldStartX, line.getEndX(), 0.001);
        assertEquals(oldEndX, line.getStartX(), 0.001);

        // Rotazione invertita
        assertEquals(-45, line.getRotationAngle(), 0.001);
    }

    /**
     * Verifica mirroring orizzontale: coordinate Y scambiate.
     * Angolo modificato secondo la formula: 360 - angolo
     */
    @Test
    public void testMirrorHorizontal() {
        LineAdapter line = new LineAdapter(1, 2, 3, 4);
        line.setRotationAngle(60);

        double oldStartY = line.getStartY();
        double oldEndY = line.getEndY();

        line.mirrorHorizontal();

        // Coordinate Y scambiate
        assertEquals(oldStartY, line.getEndY(), 0.001);
        assertEquals(oldEndY, line.getStartY(), 0.001);

        // Angolo riflesso rispetto all'asse X
        assertEquals(300, line.getRotationAngle(), 0.001); // 360 - 60
    }

    /**
     * Verifica spostamento tramite offset: aggiunge un valore costante a tutti i punti.
     */
    @Test
    public void testMoveOffset() {
        LineAdapter line = new LineAdapter(5, 10, 15, 20);
        line.moveOffset(7);

        // Coordinate iniziali aggiornate
        assertEquals(12, line.getStartX(), 0.001);
        assertEquals(17, line.getStartY(), 0.001);

        // Coordinate finali aggiornate (lunghezza invariata: 10x10)
        assertEquals(22, line.getEndX(), 0.001);
        assertEquals(27, line.getEndY(), 0.001);
    }
}
