package Oving4;

import java.util.Scanner;

/*public class klient {
    public static void main(Tekstanalyse[] args) {

        Oving4.valuta Euro = new Oving4.valuta("Euro", 11.61);
        Oving4.valuta Dollar = new Oving4.valuta("Dollar", 9.83);
        Oving4.valuta SvenskeKroner = new Oving4.valuta("Svenske kroner", 0.95);

        double kursEUR = Euro.TilNok();
        double kursUSD = Dollar.TilNok();
        double kursSVK = SvenskeKroner.TilNok();

        Oving4.valuta[] valutaer = {Euro, Dollar, SvenskeKroner};

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Skriv inn ditt valg av Oving4.valuta (1-3), trykk 4 for å avslutte. ");
            for (int i = 0; i < valutaer.length; i++) {
                System.out.println((i + 1) + ": " + valutaer[i].getNavn() + " ");
            }
            int velg = sc.nextInt();
            if (velg == 4) {
                break;
            }
            if (velg >= 1 && velg <= 3) {
                Oving4.valuta valgtValuta = valutaer[velg - 1];

                System.out.print("Skriv inn ønsket beløp i " + valgtValuta.getNavn() + ": ");
                double belop = sc.nextDouble();

                double nokBelop = valgtValuta.TilNok(belop);
                System.out.println(belop + " " + valgtValuta.getNavn() + " = " + nokBelop + "NOK");
            } else {
                System.out.println("Ugylig verdi, prøv igjen");
            }
        }
        sc.close();
    }
}

 */