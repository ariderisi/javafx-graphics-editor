package newShape;

import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import org.junit.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe di test per la classe EllipseAdapter.
 * Verifica la corretta creazione e serializzazione di oggetti ellisse personalizzati.
 *
 * @author Arianna De Risi, Annachiara Coccia, Vittorio Carpentieri, Michele
 * Apuzzo
 */
public class EllipseAdapterTest {

    public EllipseAdapterTest() {
    }

    @BeforeClass
    public static void setUpClass() {
        // Inizializzazione eseguita una sola volta prima di tutti i test
    }

    @AfterClass
    public static void tearDownClass() {
        // Pulizia eseguita una sola volta dopo tutti i test
    }

    @Before
    public void setUp() {
        // Inizializzazione prima di ogni singolo test
    }

    @After
    public void tearDown() {
        // Pulizia dopo ogni singolo test
    }

    @Test
    public void testBasicConstructor() {
        // Test del costruttore base con centro e raggi specifici
        EllipseAdapter ellipse = new EllipseAdapter(100, 150, 50, 30);

        // Verifica che il centro e i raggi siano assegnati correttamente
        assertEquals(100, ellipse.getCenterX(), 0.001);
        assertEquals(150, ellipse.getCenterY(), 0.001);
        assertEquals(50, ellipse.getRadiusX(), 0.001);
        assertEquals(30, ellipse.getRadiusY(), 0.001);
    }

    @Test
    public void testToStringAndStringToEllipse() {
        // Crea un'ellisse completa di colori, bordo e rotazione
        EllipseAdapter original = new EllipseAdapter(100, 200, 60, 40, Color.BLUE, Color.RED, 2.5);
        original.setRotate(45);

        // Serializza in stringa
        String serialized = original.toString();

        // Rimuove il prefisso "Ellipse;" per isolare i dati
        String cleaned = serialized.substring(serialized.indexOf(";") + 1);

        // Converte da stringa a oggetto Ellipse
        Ellipse deserialized = EllipseAdapter.stringToEllipse(cleaned);

        // Verifica tipo corretto dell'oggetto
        assertTrue(deserialized instanceof EllipseAdapter);

        EllipseAdapter parsed = (EllipseAdapter) deserialized;

        // Verifica che tutti i dati siano equivalenti all'originale
        assertEquals(original.getCenterX(), parsed.getCenterX(), 0.001);
        assertEquals(original.getCenterY(), parsed.getCenterY(), 0.001);
        assertEquals(original.getRadiusX(), parsed.getRadiusX(), 0.001);
        assertEquals(original.getRadiusY(), parsed.getRadiusY(), 0.001);
        assertEquals(original.getFill(), parsed.getFill());
        assertEquals(original.getStroke(), parsed.getStroke());
        assertEquals(original.getStrokeWidth(), parsed.getStrokeWidth(), 0.001);
        assertEquals(original.getRotate(), parsed.getRotate(), 0.001);
    }

    @Test
    public void testMove() {
        // Verifica lo spostamento dell'ellisse in una nuova posizione assoluta
        EllipseAdapter ellipse = new EllipseAdapter(10, 20, 30, 40);
        ellipse.move(100, 200);

        // Nuove coordinate del centro
        assertEquals(100, ellipse.getCenterX(), 0.001);
        assertEquals(200, ellipse.getCenterY(), 0.001);
    }

    @Test
    public void testStretch() {
        // Verifica l'allungamento dell'ellisse rispetto al centro
        EllipseAdapter ellipse = new EllipseAdapter(50, 60, 10, 20);

        // Nuova distanza (dal centro): 70-50=20, 90-60=30
        ellipse.stretch(70, 90);

        assertEquals(20, ellipse.getRadiusX(), 0.001);
        assertEquals(30, ellipse.getRadiusY(), 0.001);
    }

    @Test
    public void testNewResize() {
        // Verifica il ridimensionamento tramite fattore di scala
        EllipseAdapter ellipse = new EllipseAdapter(0, 0, 10, 20);

        ellipse.newResize(2.0); // Doppio dei raggi

        assertEquals(20, ellipse.getRadiusX(), 0.001);
        assertEquals(40, ellipse.getRadiusY(), 0.001);
    }

    @Test
    public void testMirrorVertical() {
        // Verifica riflessione verticale: angolo diventa -angolo
        EllipseAdapter ellipse = new EllipseAdapter(0, 0, 10, 20);
        ellipse.setRotate(30);

        ellipse.mirrorVertical();

        assertEquals(-30, ellipse.getRotate(), 0.001);
    }

    @Test
    public void testMirrorHorizontal() {
        // Verifica riflessione orizzontale: angolo diventa 180 - angolo
        EllipseAdapter ellipse = new EllipseAdapter(0, 0, 10, 20);
        ellipse.setRotate(45);

        ellipse.mirrorHorizontal();

        assertEquals(135, ellipse.getRotate(), 0.001); // 180 - 45
    }

    @Test
    public void testMoveOffset() {
        // Verifica spostamento relativo tramite offset (somma fissa)
        EllipseAdapter ellipse = new EllipseAdapter(10, 20, 5, 5);

        ellipse.moveOffset(15); // +15 a x e y

        assertEquals(25, ellipse.getCenterX(), 0.001);
        assertEquals(35, ellipse.getCenterY(), 0.001);
    }
}
