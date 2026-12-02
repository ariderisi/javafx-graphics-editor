package progetto.software.gruppo8;

import command.*;
import functionality.*;
import functionality.Box;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import newShape.NewShape;
import tools.ShapeTool;
import tools.Tool;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

/**
 * Questa classe rappresenta il controller dell'applicazione
 *
 * @author Arianna De Risi, Annachiara Coccia,
 * Vittorio Carpentieri, Michele Apuzzo
 */
public class FXMLDocumentController implements Initializable {


    private final Invoker invoker = Invoker.getInstance();
    private Box clipboard;
    private Shape newShape;
    private ShapeTool currentTool;
    private final ToolBox toolBox = new ToolBox();
    private int numberSide = 0;
    private final ArrayList<Double> sides = new ArrayList<>();
    private Polyline polyline;
    private Shape selectedShape = null;
    private final List<Shape> selectedShapes = new ArrayList<>();
    private double xPressed = 0;
    private double yPressed = 0;
    private final double width = Screen.getPrimary().getBounds().getWidth();
    private final double height = Screen.getPrimary().getBounds().getHeight();
    private String shapeToInsert = "";
    private String actionToDo = "";
    private GridManager gridManager;
    private double rotationAngle;
    private final List<Node> selectedNodes = new ArrayList<>();
    private boolean isDraggingGroup = false;
    private final List<Node> dragGroupNodes = new ArrayList<>();
    private final List<Double> dragGroupStartX = new ArrayList<>();
    private final List<Double> dragGroupStartY = new ArrayList<>();
    private boolean isStretchingGroup = false;
    private final List<Node> stretchGroupNodes = new ArrayList<>();
    private final List<Double> originalScaleX = new ArrayList<>();
    private final List<Double> originalScaleY = new ArrayList<>();
    private final List<Double> originalLayoutX = new ArrayList<>();
    private final List<Double> originalLayoutY = new ArrayList<>();
    private boolean isRotatingGroup = false;
    private final List<Node> rotateGroupNodes = new ArrayList<>();
    private final List<Double> originalRotateAngles = new ArrayList<>();


    @FXML
    private Group group;
    @FXML
    ColorPicker borderColorPicker;
    @FXML
    ColorPicker insideColorPicker;
    @FXML
    private TextField shapeSize;
    @FXML
    Line lineIntoButton;
    @FXML
    Rectangle rectangleIntoButton;
    @FXML
    private Ellipse ellipseIntoButton;
    @FXML
    private Text arrowIntoUndoButton;
    @FXML
    private Text applyTextIntoButton;
    @FXML
    private AnchorPane anchorPaneGroup;
    @FXML
    private Slider sliderRotate;
    @FXML
    private TextField nSidesPolygonTextField;
    @FXML
    private TextField addTextTextField;
    @FXML
    private Group contentGroup;
    @FXML
    private Group zoomGroup;
    @FXML
    private ScrollPane scrollPane;
    @FXML
    private GridPane grid3;
    @FXML
    private GridPane grid2;
    @FXML
    private GridPane grid1;
    @FXML
    private GridPane grid0;
    @FXML
    private GridPane grid4;
    @FXML
    private Button selectButton;

    /**
     * Inizializza il controller e l'interfaccia grafica all'avvio dell'applicazione.
     * Imposta le dimensioni massime dell'area di disegno, applica uno stile di sfondo e bordo,
     * aggiunge un clipping per evitare che le forme escano dai limiti dell'area,
     * inizializza la clipboard, imposta il contenuto dello ScrollPane,
     * configura le proprietà di adattamento dello ScrollPane,
     * inizializza la gestione delle griglie e imposta le azioni e la forma predefinite.
     *
     * @param url URL per il file FXML (non utilizzato direttamente)
     * @param rb  ResourceBundle per le risorse localizzate (non utilizzato direttamente)
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.anchorPaneGroup.setMaxSize(width, height);
        this.anchorPaneGroup.setStyle("-fx-background-color: #ffffff; -fx-border-color: #000000");

        // applica clipping per evitare sbordamenti
        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(anchorPaneGroup.widthProperty());
        clip.heightProperty().bind(anchorPaneGroup.heightProperty());
        anchorPaneGroup.setClip(clip);

        this.clipboard = new Box(group);
        this.scrollPane.setContent(contentGroup);

        // fit-to per lo ScrollPane
        this.scrollPane.setFitToWidth(false);
        this.scrollPane.setFitToHeight(false);

        GridPane[] gridArray = new GridPane[5];
        gridArray[0] = grid0;
        gridArray[1] = grid1;
        gridArray[2] = grid2;
        gridArray[3] = grid3;
        gridArray[4] = grid4;
        this.gridManager = new GridManager(gridArray);
        this.actionToDo = "ADD";
        this.shapeToInsert = "Line";
    }

    /**
     * Salva il foglio da disegno corrente in un file.
     * Rimuove eventuali polilinee temporanee prima del salvataggio
     * e richiama il metodo per salvare tutte le forme presenti nel gruppo.
     *
     * @param event Evento generato dal clic sul pulsante "Salva".
     */
    @FXML
    void saveOnAction(ActionEvent event) {
        this.removePolyline();
        FileOptions.salvaFile(group);
    }

    /**
     * Carica un foglio da disegno da un file di testo selezionato dall'utente.
     * Prima del caricamento, imposta le dimensioni massime e minime dell'area di disegno.
     * Utilizza il metodo caricaFile di FileOptions per leggere e aggiungere le forme al gruppo principale.
     *
     * @param event Evento generato dal clic sul pulsante "Carica".
     */
    @FXML
    void loadOnAction(ActionEvent event) {
        this.anchorPaneGroup.setMaxSize(width, height);
        this.anchorPaneGroup.setMinSize(width, height);
        FileOptions.caricaFile(group);
    }

    /**
     * Metodo chiamato quando viene selezionato il pulsante per aggiungere un'ellisse.
     * Deseleziona tutte le forme attualmente selezionate, azzera la forma selezionata,
     * imposta la variabile shapeToInsert su "Ellipse" e l'azione corrente su "ADD".
     *
     * @param event l'evento generato dal clic sul pulsante per aggiungere un'ellisse
     */
    @FXML
    void addEllipse(ActionEvent event) {
        clearSelection();        // 1) deseleziono tutto
        selectedShape = null;    // 2) azzero l’eventuale singola forma

        shapeToInsert = "Ellipse";
        this.actionToDo = "ADD";
    }

    /**
     * Metodo chiamato quando viene selezionato il pulsante per aggiungere un rettangolo.
     * Deseleziona tutte le forme attualmente selezionate, azzera la forma selezionata,
     * imposta la variabile shapeToInsert su "Rectangle" e l'azione corrente su "ADD".
     * Aggiorna inoltre i colori del rettangolo di anteprima nel pulsante.
     *
     * @param event l'evento generato dal clic sul pulsante per aggiungere un rettangolo
     */
    @FXML
    void addRectangle(ActionEvent event) {
        clearSelection();
        selectedShape = null;

        shapeToInsert = "Rectangle";
        this.actionToDo = "ADD";
        rectangleIntoButton.setFill(insideColorPicker.getValue());
        rectangleIntoButton.setStroke(borderColorPicker.getValue());
    }

    /**
     * Metodo chiamato quando viene selezionato il pulsante per aggiungere una linea.
     * Deseleziona tutte le forme attualmente selezionate, azzera la forma selezionata,
     * imposta la variabile shapeToInsert su "Line" e l'azione corrente su "ADD".
     * Aggiorna inoltre il colore del bordo della linea di anteprima nel pulsante.
     *
     * @param event l'evento generato dal clic sul pulsante per aggiungere una linea
     */
    @FXML
    void addLine(ActionEvent event) {
        clearSelection();        // <— AGGIUNTO
        selectedShape = null;    // <— AGGIUNTO

        shapeToInsert = "Line";
        this.actionToDo = "ADD";
        lineIntoButton.setStroke(borderColorPicker.getValue());
    }

    /**
     * Metodo chiamato quando viene premuto il pulsante per aggiungere una nuova forma di testo.
     * Deseleziona tutte le forme attualmente selezionate, azzera la forma selezionata,
     * imposta la variabile shapeToInsert su "Text" e l'azione corrente su "ADD".
     *
     * @param event l'evento generato dal clic sul pulsante per aggiungere testo
     */
    @FXML
    private void addTextOnAction(ActionEvent event) {
        clearSelection();        // <— AGGIUNTO
        selectedShape = null;    // <— AGGIUNTO

        shapeToInsert = "Text";
        this.actionToDo = "ADD";
    }

    /**
     * Metodo chiamato quando viene selezionato il pulsante per creare un poligono.
     * Legge il numero di lati dal campo di testo, imposta lo stato per la
     * creazione del poligono e aggiunge una Polyline temporanea al gruppo per
     * mostrare i lati.
     *
     * @param event Evento generato dal clic sul pulsante per creare un poligono.
     */
    @FXML
    private void createPolygonOnAction(ActionEvent event) {
        clearSelection();        // <— AGGIUNTO
        selectedShape = null;    // <— AGGIUNTO

        try {
            int sides = Integer.parseInt(this.nSidesPolygonTextField.getText());
            if (sides <= 0) {
                nSidesPolygonTextField.setText("0");
            } else {
                this.shapeToInsert = "POLYGON";
                this.actionToDo = "CREATEPOLYGON";
                // (già eseguiva la rimozione dell’effetto su selectedShape,
                //  ma ora hai già fatto clearSelection() su tutto)
                this.numberSide = sides;
                polyline = new Polyline();
                group.getChildren().add(polyline);
            }
        } catch (Exception e) {
            // In caso di errore, non fa nulla
        }
    }

    /**
     * Gestisce il rilascio del mouse sul gruppo di disegno.
     * In base all'azione corrente (`actionToDo`), esegue una delle seguenti operazioni:
     * <ul>
     *   <li>Conferma lo stretch di gruppo, calcolando e applicando i fattori di scala finali a ciascun nodo selezionato.</li>
     *   <li>Conferma lo spostamento (drag) di gruppo, applicando lo spostamento a tutti i nodi selezionati.</li>
     *   <li>Aggiunge una nuova forma al gruppo, tramite il comando {@code AddCommand}.</li>
     *   <li>Sposta una singola forma selezionata tramite il comando {@code ObjectToolCommand} con lo strumento MOVE.</li>
     *   <li>Applica altri strumenti (stretch, resize, rotate, ecc.) a tutte le forme selezionate tramite {@code ObjectToolCommand}.</li>
     *   <li>Gestisce la fine della creazione di un poligono, aggiornando lo stato dell'azione.</li>
     * </ul>
     *
     * @param event l'evento MouseEvent generato dal rilascio del mouse
     */
    @FXML
    private void groupOnMouseReleased(MouseEvent event) {
        // 1) Solo col tasto sinistro
        if (event.getButton() != MouseButton.PRIMARY) {
            return;
        }

        String action = actionToDo.toUpperCase();

        // ——— 1) SE ERO IN “STRETCH DI GRUPPO” ———
        if (isStretchingGroup && action.equals("STRETCH")) {
            double finalX = event.getX();
            double finalY = event.getY();
            double dx = finalX - xPressed;
            double dy = finalY - yPressed;

            // Calcolo i fattori di scala finali per ogni nodo, usando la stessa
            // logica applicata in groupOnMouseDragged (preview). Sostituisci la
            // formula di esempio qui sotto con la tua reale logica di STRETCH.
            List<Double> finalScaleX = new ArrayList<>();
            List<Double> finalScaleY = new ArrayList<>();
            for (int i = 0; i < stretchGroupNodes.size(); i++) {
                double baseScaleX = originalScaleX.get(i);
                double baseScaleY = originalScaleY.get(i);

                // ESEMPIO di calcolo fattori di scala:
                double fX = baseScaleX + dx * 0.01;
                double fY = baseScaleY + dy * 0.01;
                if (fX < 0.1) fX = 0.1;
                if (fY < 0.1) fY = 0.1;

                finalScaleX.add(fX);
                finalScaleY.add(fY);
            }

            // Lancio un unico comando di gruppo che assegna a ciascun nodo
            // la scala (finalScaleX[i], finalScaleY[i]) partendo da (origScaleX, origScaleY).
            invoker.execute(new StretchGroupCommand(
                    new ArrayList<>(stretchGroupNodes),
                    new ArrayList<>(originalScaleX),
                    new ArrayList<>(originalScaleY),
                    finalScaleX,
                    finalScaleY
            ));

            // Ripristino stato “stretch di gruppo”
            isStretchingGroup = false;
            stretchGroupNodes.clear();
            originalScaleX.clear();
            originalScaleY.clear();
            originalLayoutX.clear();
            originalLayoutY.clear();
            return;
        }

        // ——— 2) SE ERO IN “DRAG DI GRUPPO” (MOVE) ———
        if (isDraggingGroup && action.equals("MOVE")) {
            double finalX = event.getX();
            double finalY = event.getY();
            double dx = finalX - xPressed;
            double dy = finalY - yPressed;

            // Passo la lista di nodi, le loro posizioni iniziali (startX/Y) e dx/dy
            invoker.execute(new MoveGroupCommand(
                    new ArrayList<>(dragGroupNodes),   // nodi da spostare
                    new ArrayList<>(dragGroupStartX),  // layoutX originali
                    new ArrayList<>(dragGroupStartY),  // layoutY originali
                    dx,
                    dy
            ));

            // Ripristino stato “drag di gruppo”
            isDraggingGroup = false;
            dragGroupNodes.clear();
            dragGroupStartX.clear();
            dragGroupStartY.clear();
            return;
        }

        // ——— 3) ADD ———
        if (action.equals("ADD")) {
            invoker.execute(new AddCommand(
                    group,
                    borderColorPicker.getValue(),
                    insideColorPicker.getValue(),
                    newShape
            ));
            newShape = null;
            selectedShape = null;
            if (shapeToInsert.equalsIgnoreCase("TEXT")) {
                toolBox.setText(addTextTextField.getText());
            }
            if (shapeToInsert.equalsIgnoreCase("POLYGON")) {
                shapeToInsert = "";
                actionToDo = "";
                nSidesPolygonTextField.setText("0");
            }
            return;
        }

        // ——— 4) MOVE DI UNA SOLA SHAPE ———
        if (action.equals("MOVE")) {
            if (selectedShape != null) {
                ShapeTool moveTool = (ShapeTool) toolBox.getObjectTool("MOVE");
                if (moveTool != null) {
                    invoker.execute(new ObjectToolCommand(
                            xPressed, yPressed,
                            event.getX(), event.getY(),
                            moveTool,
                            selectedShape
                    ));
                }
            }
            return;
        }

        // ——— 5) STRETCH E ALTRI TOOL (RESIZE, ROTATE, STRETCH singolo, ecc.) ———
        if (!action.equals("SELECT") && !action.equals("CREATEPOLYGON")) {
            ShapeTool tool = (ShapeTool) toolBox.getObjectTool(action);
            if (tool != null) {
                List<Shape> targets = new ArrayList<>();
                for (Node n : selectedNodes) {
                    if (n instanceof Shape) {
                        targets.add((Shape) n);
                    } else if (n instanceof Group) {
                        for (Node child : ((Group) n).getChildren()) {
                            if (child instanceof Shape) {
                                targets.add((Shape) child);
                            }
                        }
                    }
                }
                for (Shape s : targets) {
                    invoker.execute(new ObjectToolCommand(
                            xPressed, yPressed,
                            event.getX(), event.getY(),
                            tool,
                            s
                    ));
                }
            }
            return;
        }

        // ——— 6) CREATEPOLYGON (fine creazione) ———
        if (action.equals("CREATEPOLYGON")) {
            selectedShape = null;
            shapeToInsert = "POLYGON";
            if (numberSide <= sides.size() / 2 + 1) {
                actionToDo = "ADD";
            }
            return;
        }
    }

    /**
     * Gestisce il trascinamento del mouse sul gruppo di disegno.
     * In base allo stato corrente e all'azione selezionata, aggiorna in tempo reale la posizione o la trasformazione delle forme selezionate:
     * <ul>
     *   <li>Se è attivo lo stretch di gruppo, aggiorna la scala di ciascun
     *   nodo selezionato in base allo spostamento del mouse.</li>
     *   <li>Se è attivo il drag di gruppo (spostamento), aggiorna la
     *   posizione di ciascun nodo selezionato.</li>
     *   <li>Se è selezionata una singola forma e l'azione è MOVE,
     *   aggiorna la posizione della forma mantenendola all'interno dei limiti dell'area di disegno.</li>
     *   <li>Se è selezionata una singola forma e l'azione è STRETCH
     *   o altro tool, applica la trasformazione corrispondente in anteprima.</li>
     * </ul>
     * Questo metodo fornisce un feedback visivo immediato durante il
     * trascinamento, senza ancora applicare in modo definitivo le trasformazioni
     * (che verranno confermate al rilascio del mouse).
     *
     * @param event MouseEvent generato dal trascinamento del mouse
     */
    @FXML
    private void groupOnMouseDragged(MouseEvent event) {
        if (!event.isPrimaryButtonDown()) {
            return;
        }

        double currentX = event.getX();
        double currentY = event.getY();
        double dx = currentX - xPressed;
        double dy = currentY - yPressed;

        // ——— 1) Preview STRETCH di gruppo ———
        if (isStretchingGroup && actionToDo.equalsIgnoreCase("STRETCH")) {
            for (int i = 0; i < stretchGroupNodes.size(); i++) {
                Node n = stretchGroupNodes.get(i);
                double baseScaleX = originalScaleX.get(i);
                double baseScaleY = originalScaleY.get(i);

                // Esempio di formula per la preview (sostituisci con la tua logica):
                double factorX = baseScaleX + dx * 0.01;
                double factorY = baseScaleY + dy * 0.01;
                if (factorX < 0.1) factorX = 0.1;
                if (factorY < 0.1) factorY = 0.1;

                n.setScaleX(factorX);
                n.setScaleY(factorY);

                // Se il tuo STRETCH cambia anche posizione, potresti fare qualcosa come:
                // double origLX = originalLayoutX.get(i);
                // double origLY = originalLayoutY.get(i);
                // n.setLayoutX(origLX + …);
                // n.setLayoutY(origLY + …);
            }
            return;
        }

        // ——— 2) Preview MOVE di gruppo ———
        if (isDraggingGroup && actionToDo.equalsIgnoreCase("MOVE")) {
            for (int i = 0; i < dragGroupNodes.size(); i++) {
                Node n = dragGroupNodes.get(i);
                double startX = dragGroupStartX.get(i);
                double startY = dragGroupStartY.get(i);
                n.setLayoutX(startX + dx);
                n.setLayoutY(startY + dy);
            }
            return;
        }

        // ——— 3) Preview MOVE singolo ———
        if (this.selectedShape != null && actionToDo.equalsIgnoreCase("MOVE")) {
            double newX = Math.max(0, currentX);
            double newY = Math.max(0, currentY);
            ShapeTool moveTool = (ShapeTool) toolBox.getObjectTool("MOVE");
            if (moveTool != null) {
                moveTool.setShape(selectedShape);
                selectedShape = moveTool.setEndPoint(newX, newY);
            }
            return;
        }

        // ——— 4) Preview STRETCH (o altri tool) per singola shape ———
        if (this.selectedShape != null
                && !actionToDo.equalsIgnoreCase("SELECT")
                && !actionToDo.equalsIgnoreCase("CREATEPOLYGON")) {
            double newX = Math.max(0, currentX);
            double newY = Math.max(0, currentY);
            ShapeTool tool = (ShapeTool) toolBox.getObjectTool(actionToDo);
            if (tool != null) {
                tool.setShape(selectedShape);
                selectedShape = tool.setEndPoint(newX, newY);
            }
        }
    }

    /**
     * Gestisce la pressione del mouse sul gruppo di disegno.
     * In base all'azione corrente (`actionToDo`), esegue una delle seguenti operazioni:
     * <ul>
     *   <li>Aggiunge una nuova forma al gruppo (ADD).</li>
     *   <li>Seleziona una o più forme esistenti (SELECT).</li>
     *   <li>Gestisce l'inserimento di punti per la creazione di un poligono (CREATEPOLYGON).</li>
     *   <li>Avvia lo stretch di gruppo se sono selezionati più nodi (STRETCH).</li>
     *   <li>Avvia il drag di gruppo se sono selezionati più nodi (MOVE).</li>
     *   <li>Pulisce eventuali polilinee residue.</li>
     * </ul>
     *
     * @param event evento MouseEvent generato dalla pressione del mouse
     */
    @FXML
    private void groupOnMousePressed(MouseEvent event) {
        xPressed = event.getX();
        yPressed = event.getY();

        if (!event.isPrimaryButtonDown()) {
            return;
        }

        // ——— 1) ADD ———
        if (actionToDo.equalsIgnoreCase("ADD")) {
            if (shapeToInsert.equalsIgnoreCase("TEXT")) {
                toolBox.setText(addTextTextField.getText());
            }
            if (selectedShape != null) {
                selectedShape.setEffect(null);
            }
            if (shapeToInsert.equalsIgnoreCase("POLYGON")) {
                toolBox.setList(sides);
                numberSide = 0;
                nSidesPolygonTextField.setText("0");
            }

            Tool shapeTool = toolBox.getShapeTool(shapeToInsert);
            shapeTool.setStartPoint(xPressed, yPressed);
            Shape shape = shapeTool.setEndPoint(event.getX(), event.getY());

            group.getChildren().add(shape);
            if (!shapeToInsert.equalsIgnoreCase("POLYGON")) {
                shape.getStrokeDashArray().add(10d);
            }
            shape.setStroke(Color.BLACK);
            shape.setFill(Color.WHITE);

            newShape = shape;
            selectedShape = shape;

            if (polyline != null) {
                group.getChildren().remove(polyline);
                polyline = null;
                sides.clear();
                actionToDo = "";
            }
            return;
        }

        // ——— 2) SELECT ———
        if (actionToDo.equalsIgnoreCase("SELECT")) {
            Node target = (Node) event.getTarget();
            if (!(target instanceof Shape)) {
                clearSelection();
                selectedShape = null;
                return;
            }
            Shape s = (Shape) target;
            if (event.isShiftDown() || event.isControlDown()) {
                if (selectedNodes.remove(s)) {
                    s.setEffect(null);
                } else {
                    selectedNodes.add(s);
                    s.setEffect(new DropShadow(20, Color.BLUE));
                }
            } else {
                clearSelection();
                selectedNodes.add(s);
                s.setEffect(new DropShadow(20, Color.BLUE));
            }
            selectedShape = (selectedNodes.size() == 1)
                    ? (Shape) selectedNodes.get(0)
                    : null;
            return;
        }

        // ——— 3) CREATEPOLYGON ———
        if (actionToDo.equalsIgnoreCase("CREATEPOLYGON")) {
            if (selectedShape != null) {
                selectedShape.setEffect(null);
            }
            sides.add(xPressed);
            sides.add(yPressed);
            if (polyline != null) {
                polyline.getPoints().addAll(xPressed, yPressed);
            }
            return;
        }

        // ——— 4) STRETCH ———
        if (actionToDo.equalsIgnoreCase("STRETCH")) {
            // Se ho più nodi selezionati, avvio “stretch di gruppo”
            if (selectedNodes.size() > 1) {
                isStretchingGroup = true;

                stretchGroupNodes.clear();
                originalScaleX.clear();
                originalScaleY.clear();
                originalLayoutX.clear();
                originalLayoutY.clear();

                for (Node n : selectedNodes) {
                    stretchGroupNodes.add(n);
                    originalScaleX.add(n.getScaleX());
                    originalScaleY.add(n.getScaleY());
                    // Se lo stretch sposta anche, memorizzo la posizione originale:
                    originalLayoutX.add(n.getLayoutX());
                    originalLayoutY.add(n.getLayoutY());
                }
                return;
            }
            // Se c’è solo una shape selezionata, il “stretch singolo” verrà gestito
            // in groupOnMouseDragged.
            return;
        }

        // ——— 5) MOVE ———
        if (actionToDo.equalsIgnoreCase("MOVE")) {
            // Se ho più nodi selezionati, avvio “drag di gruppo”
            if (selectedNodes.size() > 1) {
                isDraggingGroup = true;

                dragGroupNodes.clear();
                dragGroupStartX.clear();
                dragGroupStartY.clear();
                for (Node n : selectedNodes) {
                    dragGroupNodes.add(n);
                    dragGroupStartX.add(n.getLayoutX());
                    dragGroupStartY.add(n.getLayoutY());
                }
                return;
            }
            // Altrimenti, lascio che il singolo selezionato venga gestito
            // in groupOnMouseDragged tramite il tool “MOVE”.
            return;
        }

        // ——— 6) Pulisco eventuale polilinea residua ———
        if (polyline != null) {
            group.getChildren().remove(polyline);
            polyline = null;
            sides.clear();
            actionToDo = "";
        }
    }


    /**
     * Deseleziona tutte le forme attualmente selezionate.
     * Rimuove l'effetto visivo di selezione da ogni nodo presente nella lista `selectedNodes`
     * e svuota la lista stessa.
     */
    private void clearSelection() {
        for (Node n : selectedNodes) {
            n.setEffect(null);
        }
        selectedNodes.clear();
    }

    /**
     * Gestisce l'azione di copia della forma selezionata.
     * Se una forma è attualmente selezionata, esegue il comando CopyCommand
     * per copiarla nella clipboard, rendendola disponibile per un successivo incolla.
     *
     * @param event Evento generato dal clic sul pulsante "Copia".
     */
    @FXML
    private void copyOnAction(ActionEvent event) {
        if (selectedShape != null) {
            invoker.execute(new CopyCommand(clipboard, selectedShape));
        }

    }

    /**
     * Gestisce l'azione di incolla della forma precedentemente copiata o tagliata.
     * Rimuove eventuali polilinee temporanee e incolla la forma dalla clipboard nel gruppo di disegno,
     * utilizzando il comando PasteCommand per supportare undo/redo.
     *
     * @param event Evento generato dal clic sul pulsante "Incolla".
     */
    @FXML
    private void pasteOnAction(ActionEvent event) {
        removePolyline();
        invoker.execute(new PasteCommand(group, clipboard));
    }

    /**
     * Applica i colori selezionati nei ColorPicker alla/e forma/e selezionata/e.
     * Per ogni nodo selezionato che sia una Shape, esegue i comandi per cambiare
     * sia il colore del bordo che il colore interno, permettendo l'undo/redo.
     *
     * @param event Evento generato dal clic sul pulsante per applicare i colori selezionati.
     */
    @FXML
    void changeColorShape(ActionEvent event) {
        Color border = borderColorPicker.getValue();
        Color fill = insideColorPicker.getValue();

        // Applico il comando a ogni Shape selezionato
        for (Node n : selectedNodes) {
            if (n instanceof Shape) {
                Shape s = (Shape) n;
                invoker.execute(new ChangeBorderColorCommand(s, border));
                invoker.execute(new ChangeInteriorColorCommand(s, fill));
            }
        }
    }

    /**
     * Gestisce l'azione di eliminazione delle forme selezionate.
     * Per ogni nodo selezionato che sia una Shape, esegue il comando DeleteCommand
     * per rimuoverlo dal gruppo di disegno e lo rimuove dalla lista di selezione.
     * Al termine, azzera la variabile selectedShape.
     *
     * @param event Evento generato dal clic sul pulsante "Elimina".
     */
    @FXML
    void deleteOnAction(ActionEvent event) {
        // Uso un copy-on-write per non sbagliare con l’iterator
        List<Node> toDelete = new ArrayList<>(selectedNodes);
        for (Node n : toDelete) {
            if (n instanceof Shape) {
                invoker.execute(new DeleteCommand(group, (Shape) n));
                selectedNodes.remove(n);
            }
        }
        selectedShape = null;
    }

    /**
     * Gestisce l'azione di taglia delle forme selezionate.
     * Per ogni nodo selezionato che sia una Shape, esegue il comando CutCommand
     * per rimuoverlo dal gruppo di disegno e lo memorizza nella clipboard.
     * Rimuove il nodo dalla lista di selezione e azzera la variabile selectedShape.
     *
     * @param event Evento generato dal clic sul pulsante "Taglia".
     */
    @FXML
    void cutOnAction(ActionEvent event) {
        List<Node> toCut = new ArrayList<>(selectedNodes);
        for (Node n : toCut) {
            if (n instanceof Shape) {
                invoker.execute(new CutCommand(clipboard, (Shape) n));
                selectedNodes.remove(n);
            }
        }
        selectedShape = null;
    }

    /**
     * Applica la scala (dimensione) specificata a tutte le forme selezionate.
     * Legge il valore dal campo di testo `shapeSize`, verifica che sia un numero valido e positivo,
     * quindi esegue un comando di scala per ogni shape selezionata.
     *
     * @param event Evento generato dal clic sul pulsante 'Applica'.
     */
    @FXML
    private void applyScaleOnAction(ActionEvent event) {
        double size;
        try {
            size = Double.parseDouble(shapeSize.getText());
            // Controlla che il valore sia valido e positivo
            if (Double.isNaN(size) || Double.isInfinite(size) || size <= 0) {
                // Ignora la richiesta se il valore non è valido
                return;
            }
        } catch (NumberFormatException e) {
            // Ignora la richiesta se l'ingresso non è un numero
            return;
        }
        // Applica la scala a tutte le forme selezionate
        for (Node n : selectedNodes) {
            if (n instanceof Shape) {
                invoker.execute(new ScaleCommand(size, (Shape) n));
            }
        }
    }

    /**
     * Imposta l'azione corrente su "MOVE" per abilitare lo spostamento delle forme selezionate.
     *
     * @param event Oggetto ActionEvent generato dal clic sul pulsante 'Sposta'.
     */
    @FXML
    void moveOnAction(ActionEvent event) {
        actionToDo = "MOVE";
    }


    /**
     * Imposta la modalità di selezione delle forme.
     * Quando viene premuto il pulsante "Seleziona", deseleziona tutte le forme attualmente selezionate,
     * azzera la forma selezionata e imposta l'azione corrente su "SELECT".
     *
     * @param event evento ActionEvent generato dal clic sul pulsante "Seleziona"
     */
    @FXML
    void selectOnAction(ActionEvent event) {
        clearSelection();        // <— AGGIUNTO (se vuoi che, appena clicchi “Seleziona”, la selezione precedente cada)
        selectedShape = null;    // <— AGGIUNTO (idem)

        this.actionToDo = "SELECT";
    }

    /**
     * Imposta l'azione corrente su "STRETCH" per abilitare la modalità di stretching delle forme selezionate.
     *
     * @param event oggetto ActionEvent generato dal clic sul pulsante 'Stretch'
     */
    @FXML
    void stretchOnAction(ActionEvent event) {
        actionToDo = "STRETCH";
    }

    /**
     * Gestisce la selezione di un nuovo colore per il bordo delle forme nei pulsanti di anteprima.
     * Aggiorna il colore del bordo di ellisse, rettangolo e linea di anteprima in base al valore selezionato nel ColorPicker.
     *
     * @param event evento ActionEvent generato dalla selezione di un nuovo colore per il bordo
     */
    @FXML
    private void borderColorSelected(ActionEvent event) {
        ellipseIntoButton.setStroke(borderColorPicker.getValue());
        rectangleIntoButton.setStroke(borderColorPicker.getValue());
        lineIntoButton.setStroke(borderColorPicker.getValue());
    }

    /**
     * Gestisce la selezione di un nuovo colore interno per le forme nei pulsanti di anteprima.
     * Aggiorna il colore di riempimento dell'ellisse e del rettangolo di anteprima
     * in base al valore selezionato nel ColorPicker insideColorPicker.
     *
     * @param event evento ActionEvent generato dalla selezione di un nuovo colore interno
     */
    @FXML
    private void insideColorSelected(ActionEvent event) {
        ellipseIntoButton.setFill(insideColorPicker.getValue());
        rectangleIntoButton.setFill(insideColorPicker.getValue());
    }


    @FXML
    private void undoColorOnMouseReleased(MouseEvent event) {
        this.arrowIntoUndoButton.setFill(Color.BLACK);
    }

    @FXML
    private void undoColorOnMousePressed(MouseEvent event) {
        this.arrowIntoUndoButton.setFill(Color.DODGERBLUE);
    }

    @FXML
    private void undoOnAction(ActionEvent event) {
        this.removePolyline();
        this.invoker.undo();

    }

    /**
     * Porta in primo piano tutte le forme selezionate.
     * Per ogni nodo selezionato che sia una Shape, esegue il comando GoFrontCommand
     * per spostarlo sopra gli altri nel gruppo di disegno.
     *
     * @param event Evento generato dal clic sul pulsante "Porta in primo piano".
     */
    @FXML
    private void BringToFrontOnAction(ActionEvent event) {
        for (Node n : selectedNodes) {
            invoker.execute(new GoFrontCommand(group, (Shape) n));
        }
    }

    /**
     * Porta in secondo piano tutte le forme selezionate.
     * Per ogni nodo selezionato che sia una Shape, esegue il comando GoBackgroundCommand
     * per spostarlo sotto gli altri nel gruppo di disegno.
     *
     * @param event Evento generato dal clic sul pulsante "Porta in secondo piano".
     */
    @FXML
    private void BringToBackOnAction(ActionEvent event) {
        for (Node n : selectedNodes) {
            invoker.execute(new GoBackgroundCommand(group, (Shape) n));
        }
    }


    @FXML
    private void sizeColorOnMouseReleased(MouseEvent event) {
        applyTextIntoButton.setFill(Color.BLACK);
    }

    @FXML
    private void sizeColorOnMousePressed(MouseEvent event) {
        applyTextIntoButton.setFill(Color.DODGERBLUE);
    }

    @FXML
    private void zoomOutOnAction(ActionEvent event) {
        clearSelection();
        selectedShape = null;

        this.invoker.execute(new ZoomOutCommand(this.zoomGroup));
    }


    @FXML
    private void zoomInOnAction(ActionEvent event) {
        clearSelection();
        selectedShape = null;

        this.invoker.execute(new ZoomInCommand(this.zoomGroup));
    }


    /**
     * Metodo che permette di incollare una forma copiata o tagliata dal disegno
     *
     * @param event ActionEvent object generato quando è premuto il bottone
     *              "Incolla" dal contextMenu
     */
    @FXML
    void pasteOnActionContextMenu(ActionEvent event) {
        removePolyline();
        invoker.execute(new PasteInPositionCommand(group, clipboard, xPressed, yPressed));
    }

    @FXML
    private void gridButtonOnAction(ActionEvent event) {
        this.invoker.execute(new GridSwitchCommand(this.gridManager));

    }

    /**
     * Gestisce il trascinamento dello slider di rotazione.
     * Durante il trascinamento, aggiorna in tempo reale la rotazione delle forme selezionate:
     * <ul>
     *   <li>Se sono selezionati più nodi, applica una rotazione di anteprima a ciascun nodo,
     *       salvando l'angolo di rotazione originale al primo ingresso.</li>
     *   <li>Se è selezionata una sola forma, applica la rotazione di anteprima
     *       tramite il metodo {@code rotate} di {@code NewShape}.</li>
     * </ul>
     * Non viene ancora registrato alcun comando per l'undo/redo: questa è solo una preview visiva.
     *
     * @param event evento MouseEvent generato dal trascinamento dello slider di rotazione
     */
    @FXML
    private void rotateSliderOnMouseDragged(MouseEvent event) {
        double angle = sliderRotate.getValue();

        // ——— 1) Preview ROTATE di gruppo ———
        if (selectedNodes.size() > 1) {
            if (!isRotatingGroup) {
                // Primo ingresso: salvo lo stato di rotazione originale di ciascun nodo
                isRotatingGroup = true;
                rotateGroupNodes.clear();
                originalRotateAngles.clear();

                for (Node n : selectedNodes) {
                    rotateGroupNodes.add(n);
                    originalRotateAngles.add(n.getRotate());
                }
            }
            // Applico la rotazione di anteprima a ciascun nodo
            for (int i = 0; i < rotateGroupNodes.size(); i++) {
                Node n = rotateGroupNodes.get(i);
                double baseAngle = originalRotateAngles.get(i);
                n.setRotate(baseAngle + angle);
            }
            return;
        }

        // ——— 2) Preview ROTATE singolo (come prima) ———
        if (selectedShape != null) {
            ((NewShape) selectedShape).rotate(angle);
        }
    }


    /**
     * Gestisce il rilascio del mouse dallo slider di rotazione.
     * Al termine del trascinamento, registra l'operazione di rotazione come comando eseguibile
     * tramite l'invoker, permettendo così di supportare funzionalità di undo/redo.
     * <ul>
     *   <li>Se sono selezionati più nodi, applica la rotazione definitiva a ciascun nodo
     *       tramite il comando {@code RotateGroupCommand} e ripristina lo stato.</li>
     *   <li>Se sono selezionati uno o più nodi singoli, applica la rotazione definitiva
     *       tramite il comando {@code RotateCommand} per ciascun nodo.</li>
     * </ul>
     *
     * @param event evento MouseEvent generato dal rilascio dello slider di rotazione
     */
    @FXML
    private void rotateSliderOnMouseReleased(MouseEvent event) {
        double angle = sliderRotate.getValue();

        // ——— 1) Commit ROTATE di gruppo ———
        if (isRotatingGroup && rotateGroupNodes.size() > 1) {
            // Calcolo gli angoli finali per ciascun nodo
            List<Double> finalAngles = new ArrayList<>();
            for (Node n : rotateGroupNodes) {
                finalAngles.add(n.getRotate());
            }
            // Esecuzione del comando di gruppo
            invoker.execute(new RotateGroupCommand(
                    new ArrayList<>(rotateGroupNodes),
                    new ArrayList<>(originalRotateAngles),
                    finalAngles
            ));

            // Ripristino stato
            isRotatingGroup = false;
            rotateGroupNodes.clear();
            originalRotateAngles.clear();
            return;
        }

        // ——— 2) Commit ROTATE singolo ———
        for (Node n : selectedNodes) {
            invoker.execute(new RotateCommand((NewShape) n, angle));
        }
    }

    /**
     * Metodo per specchiare una forma verticalmente
     *
     * @param event ActionEvent object generato quando il bottone MirrorVertical
     *              viene cliccato
     */
    @FXML
    private void mirrorVerticalOnAction(ActionEvent event) {
        for (Node n : selectedNodes) {
            invoker.execute(new MirrorVerticalCommand((NewShape) n));
        }
    }


    /**
     * Metodo per specchiare una forma orizzontalmente
     *
     * @param event ActionEvent object generato quando il bottone
     *              MirrorHorizontal viene cliccato
     */
    @FXML
    private void mirrorHorizontalOnAction(ActionEvent event) {
        for (Node n : selectedNodes) {
            invoker.execute(new MirrorHorizontalCommand((NewShape) n));
        }
    }


    @FXML
    private void getBiggerGridOnAction(ActionEvent event) {
        clearSelection();
        selectedShape = null;

        this.invoker.execute(new BiggerGridCommand(this.gridManager));
    }


    @FXML
    private void getSmallerGridOnAction(ActionEvent event) {
        clearSelection();
        selectedShape = null;

        this.invoker.execute(new SmallerGridCommand(this.gridManager));
    }

    /**
     * Metodo che aiuta a rimuovere la polilinea
     */
    private void removePolyline() {
        if (polyline != null) {
            this.group.getChildren().remove(polyline);
            polyline = null;
            sides.clear();
            this.actionToDo = "";
        }
    }

    /**
     * Gestisce l'azione di importazione delle forme da una libreria esterna.
     * Apre una finestra di dialogo per selezionare il file da cui importare,
     * utilizza il metodo {@code LibraryOptions.importaLibreria} per ottenere la lista delle forme
     * e aggiunge ciascuna forma importata al gruppo di disegno principale.
     *
     * @param event evento ActionEvent generato dal clic sul pulsante "Importa"
     */
    @FXML
    private void importOnAction(ActionEvent event) {
        System.out.println("Import On Action chiamato");
        List<NewShape> imported = LibraryOptions.importaLibreria(group.getScene().getWindow());

        for (NewShape shape : imported) {
            group.getChildren().add((Shape) shape);
        }
    }

    /**
     * Gestisce l'azione di esportazione delle forme selezionate in una libreria esterna.
     * Raccoglie tutte le forme selezionate che sono istanze di {@code NewShape} e,
     * se almeno una forma è selezionata, richiama il metodo di esportazione della libreria.
     * Se nessuna forma è selezionata, stampa un messaggio informativo sulla console.
     *
     * @param event evento {@code ActionEvent} generato dal clic sul pulsante "Esporta"
     */
    @FXML
    private void exportOnAction(ActionEvent event) {
        List<NewShape> shapesToExport = new ArrayList<>();
        for (Node node : selectedNodes) {
            if (node instanceof NewShape) {
                shapesToExport.add((NewShape) node);
            }
        }

        if (shapesToExport.isEmpty()) {
            System.out.println("Nessuna forma selezionata da esportare.");
            return;
        }

        LibraryOptions.esportaLibreria(shapesToExport, group.getScene().getWindow());
    }
}