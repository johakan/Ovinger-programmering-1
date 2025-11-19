package Oving3;//Lag et program som skriver ut en del av multiplikasjonstabellen, for eksempel fra 13-15.

import java.util.Scanner;
public class lllSporsmol1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int start, slutt;

        do{
            System.out.println("Skriv inn start-tabellen: ");
            start = sc.nextInt();

            System.out.println("Skriv inn slutt-tabellen: ");
            slutt = sc.nextInt();

            if(start >= slutt){
                System.out.println("Slutt-tabellen må være større eller lik start");
            }
        } while (start >= slutt);

        for (int tall = start; tall <= slutt; tall++) {
            System.out.println(tall + " -gangen ");

            for (int i = 1; i <= 10; i++) {
                int produkt = tall * i;
                System.out.println(tall + " * " + i + " = " + produkt);
            }
        }
        sc.close();
    }
}
