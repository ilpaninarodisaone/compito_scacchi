public class Torre extends PezzoScacchi {

    public Torre(String colore, Coordinata posizione) {
        super(colore, posizione);
    }

    @Override
    public String nome() {
        return "Torre";
    }

    @Override
    public boolean puoMuovere(Coordinata destinazione, Tabellone tabellone) {
        if (!tabellone.dentro(destinazione) || destinazione.equals(posizione())) {
            return false;
        }
        CoordinataScacchiera da = (CoordinataScacchiera) posizione();
        CoordinataScacchiera a = (CoordinataScacchiera) destinazione;
        boolean inLinea = da.getRiga() == a.getRiga() || da.getColonna() == a.getColonna();
        return inLinea && percorsoLibero(da, a, tabellone) && arrivoLibero(destinazione, tabellone);
    }
}
