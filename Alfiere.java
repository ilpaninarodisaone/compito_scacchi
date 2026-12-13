public class Alfiere extends PezzoScacchi {

    public Alfiere(String colore, Coordinata posizione) {
        super(colore, posizione);
    }

    @Override
    public String nome() {
        return "Alfiere";
    }

    @Override
    public boolean puoMuovere(Coordinata destinazione, Tabellone tabellone) {
        if (!tabellone.dentro(destinazione) || destinazione.equals(posizione())) {
            return false;
        }
        CoordinataScacchiera da = (CoordinataScacchiera) posizione();
        CoordinataScacchiera a = (CoordinataScacchiera) destinazione;
        int dr = Math.abs(a.getRiga() - da.getRiga());
        int dc = Math.abs(a.getColonna() - da.getColonna());
        return dr == dc && percorsoLibero(da, a, tabellone) && arrivoLibero(destinazione, tabellone);
    }
}
