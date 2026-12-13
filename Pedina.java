/**
 * Pedina di un gioco qualsiasi (scacchi, oca, dama...).
 * E' l'interfaccia richiesta dal compito: la usano sia gli scacchi sia il nuovo gioco.
 */
public interface Pedina {

    /** Nome della pedina (es. "Torre", "Pedina rossa"). */
    String nome();

    /** Colore / giocatore proprietario. */
    String colore();

    /** Dove si trova adesso. */
    Coordinata posizione();

    /** Cambia la posizione (la chiama il tabellone quando la pedina viene mossa). */
    void setPosizione(Coordinata posizione);

    /**
     * Dice se la pedina puo' muoversi nella destinazione,
     * tenendo conto delle regole del gioco e delle altre pedine sul tabellone.
     */
    boolean puoMuovere(Coordinata destinazione, Tabellone tabellone);
}
