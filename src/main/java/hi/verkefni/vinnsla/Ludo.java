package hi.verkefni.vinnsla;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/** Game model for Ludo. */
public class Ludo {
    /** Board width and height. */
    private static final int BOARD_SIZE = 6;

    /** Ordered playable path. */
    private final List<Reitur> leid;
    /** First player. */
    private final Leikmadur leikmadurEinn;
    /** Second player. */
    private final Leikmadur leikmadurTveir;
    /** Shared die. */
    private final Teningur teningur;
    /** Player whose turn it is. */
    private final ObjectProperty<Leikmadur> virkurLeikmadur = new SimpleObjectProperty<>();
    /** Current game state. */
    private final ObjectProperty<Leikstada> leikstada = new SimpleObjectProperty<>();
    /** Status message for the UI. */
    private final StringProperty stoduskilabod = new SimpleStringProperty();

    /** Creates a new game model. */
    public Ludo() {
        this.leid = buaTilLeid();
        this.leikmadurEinn = new Leikmadur("Blue player", "player-one-token");
        this.leikmadurTveir = new Leikmadur("Gold player", "player-two-token");
        this.teningur = new Teningur();
        nyrLeikur();
    }

    /** Plays one turn. */
    public void leikaLeik() {
        if (getLeikstada() != Leikstada.I_GANGI) {
            return;
        }

        Leikmadur virkur = getVirkurLeikmadur();
        Leikmadur andstaedingur = virkur == leikmadurEinn ? leikmadurTveir : leikmadurEinn;

        int kast = teningur.kasta();
        int nyttIndex = Math.min(virkur.getIndex() + kast, sidastiVisir());
        virkur.setIndex(nyttIndex);

        boolean rakstA = virkur.getIndex() == andstaedingur.getIndex();
        if (rakstA) {
            andstaedingur.setIndex(0);
        }

        if (virkur.getIndex() >= sidastiVisir()) {
            leikstada.set(Leikstada.LOKID);
            stoduskilabod.set(virkur.getNafn() + " wins. Game over.");
            return;
        }

        virkurLeikmadur.set(andstaedingur);
        if (rakstA) {
            stoduskilabod.set(virkur.getNafn() + " rolled " + kast + " and sent "
                    + andstaedingur.getNafn() + " back to start.");
        } else {
            stoduskilabod.set(virkur.getNafn() + " rolled " + kast + ".");
        }
    }

    /** Resets to start state. */
    public void nyrLeikur() {
        leikmadurEinn.setIndex(0);
        leikmadurTveir.setIndex(0);
        teningur.endurstilla();
        leikstada.set(Leikstada.I_GANGI);
        virkurLeikmadur.set(leikmadurEinn);
        stoduskilabod.set("New game started. Blue player rolls first.");
    }

    /** Returns the path cell for a position index. */
    public Reitur reiturFyrirStodu(int index) {
        int tryggdurVisir = Math.max(0, Math.min(index, sidastiVisir()));
        return leid.get(tryggdurVisir);
    }

    /** @return board size */
    public int getBoardSize() {
        return BOARD_SIZE;
    }

    /** @return immutable path list */
    public List<Reitur> getLeid() {
        return Collections.unmodifiableList(leid);
    }

    /** @return first player */
    public Leikmadur getLeikmadurEinn() {
        return leikmadurEinn;
    }

    /** @return second player */
    public Leikmadur getLeikmadurTveir() {
        return leikmadurTveir;
    }

    /** @return die model */
    public Teningur getTeningur() {
        return teningur;
    }

    /** @return active player */
    public Leikmadur getVirkurLeikmadur() {
        return virkurLeikmadur.get();
    }

    /** @return active-player property */
    public ObjectProperty<Leikmadur> virkurLeikmadurProperty() {
        return virkurLeikmadur;
    }

    /** @return game state */
    public Leikstada getLeikstada() {
        return leikstada.get();
    }

    /** @return game-state property */
    public ObjectProperty<Leikstada> leikstadaProperty() {
        return leikstada;
    }

    /** @return true when game is finished */
    public boolean isLeikLokid() {
        return getLeikstada() == Leikstada.LOKID;
    }

    /** @return status message */
    public String getStoduskilabod() {
        return stoduskilabod.get();
    }

    /** @return status-message property */
    public StringProperty stoduskilabodProperty() {
        return stoduskilabod;
    }

    /** @return last valid index in path */
    private int sidastiVisir() {
        return leid.size() - 1;
    }

    /** @return generated perimeter path */
    private List<Reitur> buaTilLeid() {
        List<Reitur> nyLeid = new ArrayList<>();

        for (int rod = BOARD_SIZE - 1; rod >= 0; rod--) {
            nyLeid.add(new Reitur(rod, 0, ReitaTegund.LEID));
        }

        for (int dalkur = 1; dalkur < BOARD_SIZE; dalkur++) {
            nyLeid.add(new Reitur(0, dalkur, ReitaTegund.LEID));
        }

        for (int rod = 1; rod < BOARD_SIZE; rod++) {
            nyLeid.add(new Reitur(rod, BOARD_SIZE - 1, ReitaTegund.LEID));
        }

        for (int dalkur = BOARD_SIZE - 2; dalkur >= 1; dalkur--) {
            nyLeid.add(new Reitur(BOARD_SIZE - 1, dalkur, ReitaTegund.LEID));
        }

        nyLeid.set(0, new Reitur(BOARD_SIZE - 1, 0, ReitaTegund.BYRJUN));
        Reitur markReitur = nyLeid.get(nyLeid.size() - 1);
        nyLeid.set(nyLeid.size() - 1, new Reitur(markReitur.getRod(), markReitur.getDalkur(), ReitaTegund.MARK));
        return nyLeid;
    }
}
