/**
 * Coordinata generica: va bene per una scacchiera (riga/colonna),
 * per un tabellone lineare (una sola casella) o per altro.
 */
public interface Coordinata {
    // ogni coordinata deve sapersi descrivere e confrontare (equals)
    String descrizione();
}
