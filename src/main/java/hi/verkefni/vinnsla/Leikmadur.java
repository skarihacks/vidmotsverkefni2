package hi.verkefni.vinnsla;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/** Player model. */
public class Leikmadur {
    /** Player display name. */
    private final StringProperty nafn = new SimpleStringProperty();
    /** CSS token class. */
    private final StringProperty styleClass = new SimpleStringProperty();
    /** Position in path. */
    private final IntegerProperty index = new SimpleIntegerProperty();

    /** Creates a player at start index 0. */
    public Leikmadur(String nafn, String styleClass) {
        this.nafn.set(nafn);
        this.styleClass.set(styleClass);
        this.index.set(0);
    }

    /** @return player name */
    public String getNafn() {
        return nafn.get();
    }

    /** @return name property */
    public StringProperty nafnProperty() {
        return nafn;
    }

    /** @return CSS class */
    public String getStyleClass() {
        return styleClass.get();
    }

    /** @return style-class property */
    public StringProperty styleClassProperty() {
        return styleClass;
    }

    /** @return path index */
    public int getIndex() {
        return index.get();
    }

    /** Sets path index. */
    public void setIndex(int nyttIndex) {
        index.set(nyttIndex);
    }

    /** @return index property */
    public IntegerProperty indexProperty() {
        return index;
    }
}
