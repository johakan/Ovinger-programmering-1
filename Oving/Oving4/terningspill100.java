package Oving4;

/* Du skal programmere terningspillet 100 med to spillere, A og B. Reglene er som følger:
A og B kaster terningen annenhver gang. Antall øyne på terningen er antall poeng oppnådd i
denne runden. Poengene summeres fortløpende. Dersom en spiller kaster 1, settes summen
tilbake til 0. Den som først passerer 100 poeng, har vunnet spillet*/
public class terningspill100 {
    public static void main(String[] args) {
        java.util.Random rand = new java.util.Random();
        Spiller spillerA = new Spiller();
        Spiller spillerB = new Spiller();

        int runde = 1;

        while (!spillerA.erFerdig() && !spillerB.erFerdig()) {
            System.out.println("kast: " + runde);

            spillerA.kastTerningen();
            System.out.println("Oving4.Spiller A: ");
            System.out.println("Poengsum spiller A: " + spillerA.getSumPoeng());

            spillerB.kastTerningen();
            System.out.println("Oving4.Spiller B: " );
            System.out.println("Poengsum spiller B: " + spillerB.getSumPoeng());

            runde++;
            if (spillerA.erFerdig()) {
                System.out.println("Oving4.Spiller A vant!");
            }else{
                System.out.println("Oving4.Spiller B vant!");
            }


        }
    }
}

