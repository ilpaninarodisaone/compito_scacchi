public class Pedone extends PezzoScacchi {

    public Pedone(String colore, Coordinata posizione) {
        super(colore, posizione);
    }

    @Override
    public String nome() {
        return "Pedone";
    }

    @Override
    public boolean puoMuovere(Coordinata destinazione, Tabellone tabellone) {
        if (!tabellone.dentro(destinazione) || destinazione.equals(posizione())) {
            return false;
        }
        CoordinataScacchiera da = (CoordinataScacchiera) posizione();
        CoordinataScacchiera a = (CoordinataScacchiera) destinazione;
        int avanti = colore().equals("bianco") ? 1 : -1;
        int dr = a.getRiga() - da.getRiga();
        int dc = a.getColonna() - da.getColonna();
        Pedina sulArrivo = tabellone.pedinaIn(destinazione);

        // avanti di una casella: solo se e' libera
        if (dc == 0 && dr == avanti) {
            return sulArrivo == null;
        }
        // mangia in diagonale: solo se c'e' un avversario
        if (Math.abs(dc) == 1 && dr == avanti) {
            return sulArrivo != null && !sulArrivo.colore().equals(colore());
        }
        return false;
    }
}
