package hi.verkefni.vinnsla;

import java.util.Objects;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

/** Path cell model. */
public final class Reitur {
    /** Row index. */
    private final int rod;
    /** Column index. */
    private final int dalkur;
    /** Cell type. */
    private final ObjectProperty<ReitaTegund> tegund = new SimpleObjectProperty<>();

    /** Creates a path cell. */
    public Reitur(int rod, int dalkur, ReitaTegund tegund) {
        this.rod = rod;
        this.dalkur = dalkur;
        this.tegund.set(tegund);
    }

    /** @return row */
    public int getRod() {
        return rod;
    }

    /** @return column */
    public int getDalkur() {
        return dalkur;
    }

    /** @return true if start cell */
    public boolean isByrjun() {
        return getTegund() == ReitaTegund.BYRJUN;
    }

    /** @return true if goal cell */
    public boolean isMark() {
        return getTegund() == ReitaTegund.MARK;
    }

    /** @return cell type */
    public ReitaTegund getTegund() {
        return tegund.get();
    }

    /** @return cell-type property */
    public ObjectProperty<ReitaTegund> tegundProperty() {
        return tegund;
    }

    /** Compares by row and column. */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Reitur reitur)) {
            return false;
        }
        return rod == reitur.rod && dalkur == reitur.dalkur;
    }

    /** @return hash code */
    @Override
    public int hashCode() {
        return Objects.hash(rod, dalkur);
    }
}
