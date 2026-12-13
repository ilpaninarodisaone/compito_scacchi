/** Tabellone del gioco dell'oca: una fila di caselle da 1 a numeroCaselle. */
public class Percorso implements Tabellone {

    private final int numeroCaselle;
    private final Pedina[] caselle;

    public Percorso(int numeroCaselle) {
        this.numeroCaselle = numeroCaselle;
        this.caselle = new Pedina[numeroCaselle + 1];   // indice 0 non usato
    }

    public void aggiungi(Pedina pedina) {
        CoordinataLineare c = (CoordinataLineare) pedina.posizione();
        caselle[c.getCasella()] = pedina;
    }

    @Override
    public boolean dentro(Coordinata c) {
        if (!(c instanceof CoordinataLineare)) {
            return false;
        }
        int casella = ((CoordinataLineare) c).getCasella();
        return casella >= 1 && casella <= numeroCaselle;
    }

    @Override
    public Pedina pedinaIn(Coordinata c) {
        if (!dentro(c)) {
            return null;
        }
        return caselle[((CoordinataLineare) c).getCasella()];
    }

    @Override
    public boolean sposta(Coordinata da, Coordinata a) {
        Pedina pedina = pedinaIn(da);
        if (pedina == null || !pedina.puoMuovere(a, this)) {
            return false;
        }
        caselle[((CoordinataLineare) da).getCasella()] = null;
        caselle[((CoordinataLineare) a).getCasella()] = pedina;
        pedina.setPosizione(a);
        return true;
    }

    /** Muove la pedina in avanti di tanti passi quanti ne dice il dado. */
    public boolean tiraIlDado(Pedina pedina, int dado) {
        CoordinataLineare da = (CoordinataLineare) pedina.posizione();
        Coordinata a = new CoordinataLineare(da.getCasella() + dado);
        return sposta(da, a);
    }

    public void stampa() {
        for (int i = 1; i <= numeroCaselle; i++) {
            Pedina p = caselle[i];
            System.out.print("[" + i + (p == null ? "" : ":" + p.colore()) + "] ");
        }
        System.out.println();
    }
}
