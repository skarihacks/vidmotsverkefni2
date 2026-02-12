package hi.verkefni.vinnsla;

import java.util.Random;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/** Die model. */
public class Teningur {
    /** Current die value. */
    private final IntegerProperty tala = new SimpleIntegerProperty(1);
    /** Random generator. */
    private final Random random = new Random();

    /** Rolls the die and stores the value. */
    public int kasta() {
        int nyttGildi = random.nextInt(6) + 1;
        tala.set(nyttGildi);
        return nyttGildi;
    }

    /** Resets die value to 1. */
    public void endurstilla() {
        tala.set(1);
    }

    /** @return current die value */
    public int getTala() {
        return tala.get();
    }

    /** @return die-value property */
    public IntegerProperty talaProperty() {
        return tala;
    }
}
