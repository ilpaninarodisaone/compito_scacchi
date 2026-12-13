/** Classe base dei pezzi degli scacchi: implementa la parte comune di Pedina. */
public abstract class PezzoScacchi implements Pedina {

    private final String colore;
    private Coordinata posizione;

    public PezzoScacchi(String colore, Coordinata posizione) {
        this.colore = colore;
        this.posizione = posizione;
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

    /** La casella di arrivo deve essere libera oppure occupata da un avversario. */
    protected boolean arrivoLibero(Coordinata destinazione, Tabellone tabellone) {
        Pedina p = tabellone.pedinaIn(destinazione);
        return p == null || !p.colore().equals(colore);
    }

    /** Controlla che tra partenza e arrivo non ci siano altre pedine (mosse in linea). */
    protected boolean percorsoLibero(CoordinataScacchiera da, CoordinataScacchiera a, Tabellone tabellone) {
        int passoRiga = Integer.signum(a.getRiga() - da.getRiga());
        int passoColonna = Integer.signum(a.getColonna() - da.getColonna());
        int riga = da.getRiga() + passoRiga;
        int colonna = da.getColonna() + passoColonna;
        while (riga != a.getRiga() || colonna != a.getColonna()) {
            if (tabellone.pedinaIn(new CoordinataScacchiera(riga, colonna)) != null) {
                return false;
            }
            riga += passoRiga;
            colonna += passoColonna;
        }
        return true;
    }

    @Override
    public String toString() {
        return nome() + " " + colore() + " in " + posizione.descrizione();
    }
}
