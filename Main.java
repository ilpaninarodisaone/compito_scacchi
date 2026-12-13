/**
 * Prova dei due giochi: usano la stessa interfaccia Pedina
 * ma coordinate e tabelloni diversi.
 */
public class Main {

    public static void main(String[] args) {
        provaScacchi();
        System.out.println();
        provaOca();
    }

    private static void provaScacchi() {
        System.out.println("=== SCACCHI (tabellone a 2 dimensioni) ===");
        Scacchiera scacchiera = new Scacchiera();
        Pedina torre = new Torre("bianco", new CoordinataScacchiera(0, 0));     // a1
        scacchiera.aggiungi(torre);
        scacchiera.aggiungi(new Pedone("bianco", new CoordinataScacchiera(1, 4)));   // e2
        scacchiera.aggiungi(new Pedone("nero", new CoordinataScacchiera(2, 5)));     // f3
        scacchiera.aggiungi(new Alfiere("bianco", new CoordinataScacchiera(0, 2)));  // c1
        scacchiera.aggiungi(new Re("nero", new CoordinataScacchiera(7, 4)));         // e8
        scacchiera.stampa();

        // la torre non puo' passare oltre l'alfiere in c1
        System.out.println("Torre a1 -> e1 (bloccata dall'alfiere): "
                + torre.puoMuovere(new CoordinataScacchiera(0, 4), scacchiera));
        System.out.println("Torre a1 -> a5 (strada libera): "
                + torre.puoMuovere(new CoordinataScacchiera(4, 0), scacchiera));

        System.out.println("Sposto la torre a1 -> a5: "
                + scacchiera.sposta(new CoordinataScacchiera(0, 0), new CoordinataScacchiera(4, 0)));

        // il pedone bianco in e2 mangia in diagonale il pedone nero in f3
        System.out.println("Pedone e2 mangia f3: "
                + scacchiera.sposta(new CoordinataScacchiera(1, 4), new CoordinataScacchiera(2, 5)));
        scacchiera.stampa();
    }

    private static void provaOca() {
        System.out.println("=== GIOCO DELL'OCA (tabellone a 1 dimensione) ===");
        Percorso percorso = new Percorso(20);
        Pedina rossa = new PedinaOca("rosso", new CoordinataLineare(1));
        Pedina verde = new PedinaOca("verde", new CoordinataLineare(4));
        percorso.aggiungi(rossa);
        percorso.aggiungi(verde);
        percorso.stampa();

        System.out.println("Rossa tira 3 (finirebbe sulla casella 4 occupata): "
                + percorso.tiraIlDado(rossa, 3));
        System.out.println("Rossa tira 5: " + percorso.tiraIlDado(rossa, 5));
        System.out.println("Verde tira 6: " + percorso.tiraIlDado(verde, 6));
        System.out.println("Verde tira 30 (fuori dal tabellone): " + percorso.tiraIlDado(verde, 30));
        percorso.stampa();
        System.out.println(rossa);
        System.out.println(verde);
    }
}
