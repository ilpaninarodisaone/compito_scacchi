/** Coordinata a due dimensioni: riga e colonna (scacchi, dama...). */
public class CoordinataScacchiera implements Coordinata {

    private final int riga;
    private final int colonna;

    public CoordinataScacchiera(int riga, int colonna) {
        this.riga = riga;
        this.colonna = colonna;
    }

    public int getRiga() {
        return riga;
    }

    public int getColonna() {
        return colonna;
    }

    @Override
    public String descrizione() {
        return "" + (char) ('a' + colonna) + (riga + 1);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CoordinataScacchiera)) {
            return false;
        }
        CoordinataScacchiera altra = (CoordinataScacchiera) o;
        return riga == altra.riga && colonna == altra.colonna;
    }

    @Override
    public int hashCode() {
        return riga * 31 + colonna;
    }

    @Override
    public String toString() {
        return descrizione();
    }
}
