/** Tabellone generico su cui stanno le pedine. */
public interface Tabellone {

    /** True se la coordinata esiste su questo tabellone. */
    boolean dentro(Coordinata c);

    /** Pedina presente in quella coordinata, oppure null se e' libera. */
    Pedina pedinaIn(Coordinata c);

    /** Sposta davvero la pedina, se la mossa e' valida. Ritorna true se e' riuscita. */
    boolean sposta(Coordinata da, Coordinata a);
}
