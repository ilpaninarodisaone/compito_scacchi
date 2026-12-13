/** Scacchiera 8x8: un tabellone a due dimensioni. */
public class Scacchiera implements Tabellone {

    public static final int LATO = 8;
    private final Pedina[][] caselle = new Pedina[LATO][LATO];

    /** Mette una pedina sulla scacchiera. */
    public void aggiungi(Pedina pedina) {
        CoordinataScacchiera c = (CoordinataScacchiera) pedina.posizione();
        caselle[c.getRiga()][c.getColonna()] = pedina;
    }

    @Override
    public boolean dentro(Coordinata c) {
        if (!(c instanceof CoordinataScacchiera)) {
            return false;
        }
        CoordinataScacchiera cs = (CoordinataScacchiera) c;
        return cs.getRiga() >= 0 && cs.getRiga() < LATO
                && cs.getColonna() >= 0 && cs.getColonna() < LATO;
    }

    @Override
    public Pedina pedinaIn(Coordinata c) {
        if (!dentro(c)) {
            return null;
        }
        CoordinataScacchiera cs = (CoordinataScacchiera) c;
        return caselle[cs.getRiga()][cs.getColonna()];
    }

    @Override
    public boolean sposta(Coordinata da, Coordinata a) {
        Pedina pedina = pedinaIn(da);
        if (pedina == null || !pedina.puoMuovere(a, this)) {
            return false;
        }
        CoordinataScacchiera partenza = (CoordinataScacchiera) da;
        CoordinataScacchiera arrivo = (CoordinataScacchiera) a;
        caselle[partenza.getRiga()][partenza.getColonna()] = null;
        caselle[arrivo.getRiga()][arrivo.getColonna()] = pedina;   // mangia chi c'era
        pedina.setPosizione(arrivo);
        return true;
    }

    /** Stampa la scacchiera in modo semplice. */
    public void stampa() {
        for (int riga = LATO - 1; riga >= 0; riga--) {
            System.out.print((riga + 1) + " ");
            for (int colonna = 0; colonna < LATO; colonna++) {
                Pedina p = caselle[riga][colonna];
                System.out.print((p == null ? "." : iniziale(p)) + " ");
            }
            System.out.println();
        }
        System.out.println("  a b c d e f g h");
    }

    private String iniziale(Pedina p) {
        String lettera = p.nome().substring(0, 1);
        return p.colore().equals("bianco") ? lettera.toUpperCase() : lettera.toLowerCase();
    }
}
