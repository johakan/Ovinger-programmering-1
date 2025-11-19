package Oving6;

import java.util.Scanner;
public class TestTekstAnalyse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Skriv inn ønsket tekst(done om du vil avslutte programmet):");
            String tekst = sc.nextLine();
            if (tekst.equalsIgnoreCase("done")) break;

            Tekstanalyse analyse = new Tekstanalyse(tekst);

            for (char c = 'a'; c <= 'z'; c++) {
                int boks = analyse.sammeBokstaver(c);
                if (boks > 0) {
                    System.out.println(c + ": " + boks);
                }
            }
                if (analyse.sammeBokstaver('æ') > 0) System.out.println("æ: " + analyse.sammeBokstaver('æ'));
                if (analyse.sammeBokstaver('ø') > 0) System.out.println("ø: " + analyse.sammeBokstaver('ø'));
                if (analyse.sammeBokstaver('å') > 0) System.out.println("å: " + analyse.sammeBokstaver('å'));

                int[] antall = analyse.getAntallTegn();
                System.out.println("Andre tegn: " + antall[29]);

                System.out.println("Totalt antall bokstaver: " + analyse.totaltAntallBokstaver());
                System.out.println("Antall forskjellige bokstaver: " + analyse.antallForskjelligeBokstaver());
                System.out.println("Prosentandel som ikke er bokstaver: " + analyse.prosentSomIkkeErBokstaver());

                String[] mestBurkte = analyse.mestBrukteBokstav();
                System.out.println("Mest brukte bokstav: ");
                for (String b : mestBurkte) {
                    int antallBokstav = analyse.sammeBokstaver(b.charAt(0));
                    System.out.println(b + ": " + antallBokstav);
                }
                System.out.println();
            }
            sc.close();
        }
    }
