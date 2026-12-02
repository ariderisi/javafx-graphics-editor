package newShape;

import javafx.scene.Group;
import javafx.scene.Node;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe implementata per testare il corretto
 * funzionamento della classe GroupShape.
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class GroupShapeTest {

    private GroupShape group;
    private TestShape child1;
    private TestShape child2;

    /**
     * Dummy implementation of NewShape for testing.
     * Extende Group (subclasse concreta di Node) e implementa NewShape.
     * Registra le chiamate ai metodi per consentire le asserzioni nei test.
     */
    private static class TestShape extends Group implements NewShape {
        double movedX = 0, movedY = 0;
        double stretchX = 0, stretchY = 0;
        boolean stretchCalled = false;
        boolean resizeCalled = false;
        double resizeValue = 0;
        boolean mirrorVCalled = false;
        boolean mirrorHCalled = false;
        boolean moveOffsetCalled = false;
        double offsetValue = 0;
        double rotationAngle = 0;

        @Override
        public void move(double x, double y) {
            this.movedX += x;
            this.movedY += y;
        }

        @Override
        public void stretch(double x, double y) {
            this.stretchCalled = true;
            this.stretchX = x;
            this.stretchY = y;
        }

        @Override
        public void newResize(double r) {
            this.resizeCalled = true;
            this.resizeValue = r;
        }

        @Override
        public void rotate(double r) {
            this.rotationAngle += r;
        }

        @Override
        public double getRotationAngle() {
            return this.rotationAngle;
        }

        @Override
        public void setRotationAngle(double rotationAngle) {
            this.rotationAngle = rotationAngle;
        }

        @Override
        public void mirrorVertical() {
            this.mirrorVCalled = true;
        }

        @Override
        public void mirrorHorizontal() {
            this.mirrorHCalled = true;
        }

        @Override
        public void moveOffset(double r) {
            this.moveOffsetCalled = true;
            this.offsetValue = r;
        }

        @Override
        public String toString() {
            return "TEST";
        }

        @Override
        public String toCustomString() {
            return "CUSTOM";
        }
    }

    /**
     * Metodo di setup eseguito prima di ogni test:
     * - Crea due TestShape come figli di prova.
     * - Inizializza un GroupShape con i due figli.
     */
    @Before
    public void setUp() {
        child1 = new TestShape();
        child2 = new TestShape();

        List<NewShape> initialChildren = new ArrayList<>();
        initialChildren.add(child1);
        initialChildren.add(child2);

        group = new GroupShape(initialChildren);
    }

    /**
     * Verifica che getChildrenShapes() restituisca la lista corrente di figli:
     * - La lista restituita deve contenere child1 e child2.
     * - Modificare la lista restituita non deve influenzare la lista interna di GroupShape.
     */
    @Test
    public void testGetChildrenShapes_returnsCopy() {
        List<NewShape> returned = group.getChildrenShapes();
        Assert.assertEquals("Dovrebbe contenere 2 figli iniziali", 2, returned.size());
        Assert.assertTrue("La lista restituita deve contenere child1", returned.contains(child1));
        Assert.assertTrue("La lista restituita deve contenere child2", returned.contains(child2));

        // Modifico la lista restituita e controllo che la lista interna di group non cambi
        returned.clear();
        List<NewShape> afterClear = group.getChildrenShapes();
        Assert.assertEquals("La lista interna non deve essere influenzata", 2, afterClear.size());
    }

    /**
     * Verifica che addChild() aggiunga correttamente un nuovo figlio:
     * - La lista interna dei figli deve incrementare di 1.
     * - Il nuovo figlio deve comparire sia in childrenShapes sia in getChildren() (Node list di Group).
     */
    @Test
    public void testAddChild_addsToChildren() {
        TestShape newChild = new TestShape();
        group.addChild(newChild);

        List<NewShape> shapes = group.getChildrenShapes();
        Assert.assertEquals("Dovrebbe ora avere 3 figli", 3, shapes.size());
        Assert.assertTrue("La lista di shapes deve contenere newChild", shapes.contains(newChild));

        boolean foundInNodeList = false;
        for (Node n : group.getChildren()) {
            if (n == newChild) {
                foundInNodeList = true;
                break;
            }
        }
        Assert.assertTrue("Il nuovo figlio deve essere presente anche come Node nel gruppo", foundInNodeList);
    }

    /**
     * Verifica che removeChild() rimuova correttamente un figlio esistente:
     * - La lista interna dei figli deve decrementare di 1.
     * - Il figlio rimosso non deve più apparire né in childrenShapes né in getChildren().
     */
    @Test
    public void testRemoveChild_removesFromChildren() {
        group.removeChild(child1);

        List<NewShape> shapes = group.getChildrenShapes();
        Assert.assertEquals("Dovrebbe ora avere 1 solo figlio", 1, shapes.size());
        Assert.assertFalse("La lista di shapes non deve contenere child1", shapes.contains(child1));

        boolean stillInNodeList = false;
        for (Node n : group.getChildren()) {
            if (n == child1) {
                stillInNodeList = true;
                break;
            }
        }
        Assert.assertFalse("Il figlio rimosso non deve più essere presente come Node", stillInNodeList);
    }

    /**
     * Verifica che move(x, y) sposti il GroupShape stesso:
     * - translateX e translateY devono aumentare di (x, y).
     * - Chiamata successiva a move deve accumulare lo spostamento.
     */
    @Test
    public void testMove_updatesTranslate() {
        Assert.assertEquals("translateX iniziale deve essere 0", 0.0, group.getTranslateX(), 0.0001);
        Assert.assertEquals("translateY iniziale deve essere 0", 0.0, group.getTranslateY(), 0.0001);

        group.move(5.0, 7.0);
        Assert.assertEquals("translateX dopo move(5,7) deve essere 5", 5.0, group.getTranslateX(), 0.0001);
        Assert.assertEquals("translateY dopo move(5,7) deve essere 7", 7.0, group.getTranslateY(), 0.0001);

        group.move(3.0, -2.0);
        Assert.assertEquals("translateX cumulativo dopo secondo move deve essere 8", 8.0, group.getTranslateX(), 0.0001);
        Assert.assertEquals("translateY cumulativo dopo secondo move deve essere 5", 5.0, group.getTranslateY(), 0.0001);
    }

    /**
     * Verifica che rotate(r) modifichi il valore di rotazione del GroupShape:
     * - rotate() somma l’angolo r all’angolo corrente.
     * - Chiamata successiva a rotate accumula l’angolo.
     */
    @Test
    public void testRotate_accumulatesRotation() {
        Assert.assertEquals("rotate iniziale deve essere 0", 0.0, group.getRotate(), 0.0001);

        group.rotate(30.0);
        Assert.assertEquals("rotate dopo primo rotate(30) deve essere 30", 30.0, group.getRotate(), 0.0001);

        group.rotate(15.0);
        Assert.assertEquals("rotate cumulativo dopo secondo rotate deve essere 45", 45.0, group.getRotate(), 0.0001);
    }

    /**
     * Verifica che getRotationAngle() e setRotationAngle() funzionino correttamente:
     * - setRotationAngle imposta l’angolo assoluto.
     * - getRotationAngle restituisce l’angolo corrente settato.
     */
    @Test
    public void testGetSetRotationAngle() {
        group.setRotationAngle(50.0);
        Assert.assertEquals("getRotationAngle dopo setRotationAngle(50) deve restituire 50", 50.0, group.getRotationAngle(), 0.0001);

        group.setRotationAngle(120.0);
        Assert.assertEquals("getRotationAngle dopo setRotationAngle(120) deve restituire 120", 120.0, group.getRotationAngle(), 0.0001);
    }

    /**
     * Verifica che stretch(x, y) propaghi la chiamata a tutti i figli:
     * - Ogni TestShape deve ricevere lo stesso x e y.
     * - Il flag stretchCalled su ciascun figlio deve essere true.
     */
    @Test
    public void testStretch_forwardsToChildren() {
        group.stretch(2.5, 4.5);
        Assert.assertTrue("child1 deve aver ricevuto stretch", child1.stretchCalled);
        Assert.assertEquals("child1 stretchX deve essere 2.5", 2.5, child1.stretchX, 0.0001);
        Assert.assertEquals("child1 stretchY deve essere 4.5", 4.5, child1.stretchY, 0.0001);

        Assert.assertTrue("child2 deve aver ricevuto stretch", child2.stretchCalled);
        Assert.assertEquals("child2 stretchX deve essere 2.5", 2.5, child2.stretchX, 0.0001);
        Assert.assertEquals("child2 stretchY deve essere 4.5", 4.5, child2.stretchY, 0.0001);
    }

    /**
     * Verifica che newResize(r) propaghi la chiamata a tutti i figli:
     * - Ogni TestShape deve ricevere il valore r e impostare resizeCalled = true.
     */
    @Test
    public void testNewResize_forwardsToChildren() {
        group.newResize(7.7);
        Assert.assertTrue("child1 deve aver ricevuto newResize", child1.resizeCalled);
        Assert.assertEquals("child1 resizeValue deve essere 7.7", 7.7, child1.resizeValue, 0.0001);

        Assert.assertTrue("child2 deve aver ricevuto newResize", child2.resizeCalled);
        Assert.assertEquals("child2 resizeValue deve essere 7.7", 7.7, child2.resizeValue, 0.0001);
    }

    /**
     * Verifica che mirrorVertical() propaghi la chiamata a tutti i figli:
     * - Ogni TestShape deve impostare mirrorVCalled = true.
     */
    @Test
    public void testMirrorVertical_forwardsToChildren() {
        group.mirrorVertical();
        Assert.assertTrue("child1 deve aver ricevuto mirrorVertical", child1.mirrorVCalled);
        Assert.assertTrue("child2 deve aver ricevuto mirrorVertical", child2.mirrorVCalled);
    }

    /**
     * Verifica che mirrorHorizontal() propaghi la chiamata a tutti i figli:
     * - Ogni TestShape deve impostare mirrorHCalled = true.
     */
    @Test
    public void testMirrorHorizontal_forwardsToChildren() {
        group.mirrorHorizontal();
        Assert.assertTrue("child1 deve aver ricevuto mirrorHorizontal", child1.mirrorHCalled);
        Assert.assertTrue("child2 deve aver ricevuto mirrorHorizontal", child2.mirrorHCalled);
    }

    /**
     * Verifica che moveOffset(r) propaghi la chiamata a tutti i figli:
     * - Ogni TestShape deve impostare moveOffsetCalled = true e offsetValue = r.
     */
    @Test
    public void testMoveOffset_forwardsToChildren() {
        group.moveOffset(9.9);
        Assert.assertTrue("child1 deve aver ricevuto moveOffset", child1.moveOffsetCalled);
        Assert.assertEquals("child1 offsetValue deve essere 9.9", 9.9, child1.offsetValue, 0.0001);

        Assert.assertTrue("child2 deve aver ricevuto moveOffset", child2.moveOffsetCalled);
        Assert.assertEquals("child2 offsetValue deve essere 9.9", 9.9, child2.offsetValue, 0.0001);
    }

    /**
     * Verifica che toString() restituisca una stringa nel formato:
     * "GROUP;[toString(child1)]|[toString(child2)]|"
     * - Dato che TestShape.toString() restituisce "TEST", l’output atteso per due figli è "GROUP;TEST|TEST|".
     */
    @Test
    public void testToString_formatsCorrectly() {
        String expected = "GROUP;TEST|TEST|";
        Assert.assertEquals("toString del gruppo non corrisponde al formato atteso", expected, group.toString());
    }
}
