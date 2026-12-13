/** Coordinata a una dimensione: il numero della casella (gioco dell'oca, Monopoly...). */
public class CoordinataLineare implements Coordinata {

    private final int casella;

    public CoordinataLineare(int casella) {
        this.casella = casella;
    }

    public int getCasella() {
        return casella;
    }

    @Override
    public String descrizione() {
        return "casella " + casella;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CoordinataLineare)) {
            return false;
        }
        return casella == ((CoordinataLineare) o).casella;
    }

    @Override
    public int hashCode() {
        return casella;
    }

    @Override
    public String toString() {
        return descrizione();
    }
}
