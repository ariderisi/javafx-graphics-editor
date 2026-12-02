package tools;

import javafx.scene.shape.Shape;
import newShape.PolygonAdapter;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Classe di test per lo strumento PolygonTool.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class PolygonToolTest {
    private PolygonTool tool;

    @Before
    public void setUp() throws Exception {
        tool = new PolygonTool();
    }

    @After
    public void tearDown() throws Exception {
    }

    /**
     * Testa il metodo setEndPoint() che genera un poligono
     * a partire da una serie di punti.
     * Verifica che i punti vengano aggiunti correttamente alla lista interna.
     *
     * @throws NoSuchFieldException
     */
    @Test
    public void setEndPoint() throws NoSuchFieldException, IllegalAccessException {
        // Aggiunge un punto
        Shape shape1 = tool.setEndPoint(10.0, 20.0);
        assertTrue(shape1 instanceof PolygonAdapter);

        // Aggiunge un altro punto
        Shape shape2 = tool.setEndPoint(30.0, 40.0);
        assertTrue(shape2 instanceof PolygonAdapter);

        // Verifica che la lista interna abbia i punti aggiunti
        Field listField = PolygonTool.class.getDeclaredField("list");
        listField.setAccessible(true);
        ArrayList<Double> list = (ArrayList<Double>) listField.get(tool);
        assertEquals(Arrays.asList(10.0, 20.0, 30.0, 40.0), list);
    }

    /**
     * Testa il metodo setList() che permette di impostare una nuova lista di punti.
     * Verifica che la lista interna venga aggiornata correttamente.
     *
     * @throws NoSuchFieldException
     */
    @Test
    public void setList() throws NoSuchFieldException, IllegalAccessException {
        // Prepara una lista di punti
        ArrayList<Double> newList = new ArrayList<>(Arrays.asList(1.0, 2.0, 3.0, 4.0));
        tool.setList(newList);

        // Verifica che la lista interna sia stata aggiornata
        Field listField = PolygonTool.class.getDeclaredField("list");
        listField.setAccessible(true);
        ArrayList<Double> list = (ArrayList<Double>) listField.get(tool);
        assertEquals(newList, list);

        // Cambia la lista e verifica di nuovo
        ArrayList<Double> anotherList = new ArrayList<>(Arrays.asList(5.0, 6.0));
        tool.setList(anotherList);
        assertEquals(anotherList, list);
    }
}