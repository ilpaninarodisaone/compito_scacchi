/**
 * Pedina del gioco dell'oca: usa la stessa interfaccia Pedina degli scacchi,
 * ma si muove su un tabellone a una sola dimensione.
 */
public class PedinaOca implements Pedina {

    private final String colore;
    private Coordinata posizione;

    public PedinaOca(String colore, Coordinata posizione) {
        this.colore = colore;
        this.posizione = posizione;
    }

    @Override
    public String nome() {
        return "Pedina";
    }

    @Override
    public String colore() {
        return colore;
    }

    @Override
    public Coordinata posizione() {
        return posizione;
    }

    @Override
    public void setPosizione(Coordinata posizione) {
        this.posizione = posizione;
    }

    @Override
    public boolean puoMuovere(Coordinata destinazione, Tabellone tabellone) {
        if (!tabellone.dentro(destinazione)) {
            return false;   // fuori dal tabellone
        }
        CoordinataLineare da = (CoordinataLineare) posizione;
        CoordinataLineare a = (CoordinataLineare) destinazione;
        if (a.getCasella() <= da.getCasella()) {
            return false;   // si va solo in avanti
        }
        // regola del gioco: non si puo' arrivare su una casella gia' occupata
        return tabellone.pedinaIn(destinazione) == null;
    }

    @Override
    public String toString() {
        return nome() + " " + colore + " in " + posizione.descrizione();
    }
}
