public class Re extends PezzoScacchi {

    public Re(String colore, Coordinata posizione) {
        super(colore, posizione);
    }

    @Override
    public String nome() {
        return "Re";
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
        return dr <= 1 && dc <= 1 && arrivoLibero(destinazione, tabellone);
    }
}
