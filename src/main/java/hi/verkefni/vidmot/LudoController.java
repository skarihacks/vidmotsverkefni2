package hi.verkefni.vidmot;

import hi.verkefni.vinnsla.Leikmadur;
import hi.verkefni.vinnsla.Leikstada;
import hi.verkefni.vinnsla.Ludo;
import hi.verkefni.vinnsla.Reitur;
import java.util.HashMap;
import java.util.Map;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

/** Controller for the Ludo view. */
public class LudoController {
    /** Visual size for one board cell. */
    private static final double CELL_SIZE = 82;

    /** Grid that renders the board. */
    @FXML
    private GridPane boardGrid;

    /** Button for rolling the die. */
    @FXML
    private Button rollButton;

    /** Button for starting a new game. */
    @FXML
    private Button newGameButton;

    /** Label showing current turn. */
    @FXML
    private Label turnLabel;

    /** Label showing current die value. */
    @FXML
    private Label diceValueLabel;

    /** Label showing status messages. */
    @FXML
    private Label statusLabel;

    /** Mapping from model cells to UI cells. */
    private final Map<Reitur, StackPane> reiturTilPane = new HashMap<>();

    /** Game model instance. */
    private Ludo ludo;
    /** Matrix of all board cells. */
    private StackPane[][] frumur;

    /** Initializes model, board and bindings. */
    @FXML
    public void initialize() {
        ludo = new Ludo();
        frumur = new StackPane[ludo.getBoardSize()][ludo.getBoardSize()];

        frumstillaBord();
        frumstillaBindingsOgListeners();
        uppfaeraLeikmennABordi();
    }

    /** Handles roll-button click. */
    @FXML
    private void onKastaTeningi() {
        ludo.leikaLeik();
    }

    /** Handles new-game click. */
    @FXML
    private void onNyrLeikur() {
        ludo.nyrLeikur();
        uppfaeraLeikmennABordi();
    }

    /** Builds the visual board and path mapping. */
    private void frumstillaBord() {
        boardGrid.getChildren().clear();

        for (int rod = 0; rod < ludo.getBoardSize(); rod++) {
            for (int dalkur = 0; dalkur < ludo.getBoardSize(); dalkur++) {
                StackPane reiturPane = buaTilReit();
                frumur[rod][dalkur] = reiturPane;
                boardGrid.add(reiturPane, dalkur, rod);
            }
        }

        for (Reitur reitur : ludo.getLeid()) {
            StackPane pane = frumur[reitur.getRod()][reitur.getDalkur()];
            pane.getStyleClass().add("path-cell");
            stillaReitMedRegionAdferdum(pane, reitur);
            reiturTilPane.put(reitur, pane);
        }
    }

    /** Wires all UI bindings and listeners. */
    private void frumstillaBindingsOgListeners() {
        turnLabel.textProperty().bind(Bindings.createStringBinding(
                () -> ludo.isLeikLokid() ? "Turn: game finished"
                        : "Turn: " + ludo.getVirkurLeikmadur().getNafn(),
                ludo.virkurLeikmadurProperty(),
                ludo.leikstadaProperty()
        ));

        diceValueLabel.textProperty().bind(ludo.getTeningur().talaProperty().asString("Die: %d"));
        statusLabel.textProperty().bind(ludo.stoduskilabodProperty());

        rollButton.disableProperty().bind(Bindings.createBooleanBinding(
                () -> ludo.getLeikstada() != Leikstada.I_GANGI,
                ludo.leikstadaProperty()
        ));
        newGameButton.disableProperty().bind(Bindings.createBooleanBinding(
                () -> ludo.getLeikstada() != Leikstada.LOKID,
                ludo.leikstadaProperty()
        ));

        ludo.getLeikmadurEinn().indexProperty().addListener((obs, oldValue, newValue) -> uppfaeraLeikmennABordi());
        ludo.getLeikmadurTveir().indexProperty().addListener((obs, oldValue, newValue) -> uppfaeraLeikmennABordi());
        ludo.virkurLeikmadurProperty().addListener((obs, oldValue, newValue) -> uppfaeraLeikmennABordi());
        ludo.leikstadaProperty().addListener((obs, oldValue, newValue) -> uppfaeraLeikmennABordi());
    }

    /** Creates one empty board cell. */
    private StackPane buaTilReit() {
        StackPane pane = new StackPane();
        pane.getStyleClass().add("board-cell");
        pane.setMinSize(CELL_SIZE, CELL_SIZE);
        pane.setPrefSize(CELL_SIZE, CELL_SIZE);
        pane.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        return pane;
    }

    /** Applies shape/background/border settings for a path cell. */
    private void stillaReitMedRegionAdferdum(StackPane pane, Reitur reitur) {
        pane.setShape(new Rectangle(CELL_SIZE - 8, CELL_SIZE - 8));
        pane.setScaleShape(false);
        pane.setCenterShape(true);

        Color bakgrunnur = Color.web("#eef8f5");
        Color bord = Color.web("#8ab6aa");

        if (reitur.isByrjun()) {
            bakgrunnur = Color.web("#ffe2e2");
            bord = Color.web("#ce3e3e");
            pane.getStyleClass().add("start-cell");
        } else if (reitur.isMark()) {
            bakgrunnur = Color.web("#e4f6d8");
            bord = Color.web("#3f8f2d");
            pane.getStyleClass().add("goal-cell");
            pane.setShape(new Circle((CELL_SIZE - 10) / 2));
        }

        pane.setBackground(new Background(new BackgroundFill(bakgrunnur, new CornerRadii(12), Insets.EMPTY)));
        pane.setBorder(new Border(new BorderStroke(bord,
                BorderStrokeStyle.SOLID,
                new CornerRadii(12),
                new BorderWidths(2))));
    }

    /** Redraws player tokens and active-cell highlight. */
    private void uppfaeraLeikmennABordi() {
        for (StackPane pane : reiturTilPane.values()) {
            pane.getChildren().clear();
            pane.getStyleClass().remove("active-cell");
        }

        Leikmadur einn = ludo.getLeikmadurEinn();
        Leikmadur tveir = ludo.getLeikmadurTveir();

        StackPane reiturEins = reiturTilPane.get(ludo.reiturFyrirStodu(einn.getIndex()));
        StackPane reiturTveggja = reiturTilPane.get(ludo.reiturFyrirStodu(tveir.getIndex()));

        if (reiturEins == reiturTveggja) {
            HBox sameiginlegt = new HBox(8,
                    buaTilPed(einn.getStyleClass()),
                    buaTilPed(tveir.getStyleClass()));
            sameiginlegt.setAlignment(Pos.CENTER);
            reiturEins.getChildren().add(sameiginlegt);
        } else {
            reiturEins.getChildren().add(buaTilPed(einn.getStyleClass()));
            reiturTveggja.getChildren().add(buaTilPed(tveir.getStyleClass()));
        }

        if (!ludo.isLeikLokid()) {
            StackPane virkurReitur = reiturTilPane.get(ludo.reiturFyrirStodu(ludo.getVirkurLeikmadur().getIndex()));
            virkurReitur.getStyleClass().add("active-cell");
        }
    }

    /** Creates one visual token circle. */
    private Circle buaTilPed(String styleClass) {
        Circle ped = new Circle(11);
        ped.getStyleClass().add("player-token");
        ped.getStyleClass().add(styleClass);
        return ped;
    }
}
