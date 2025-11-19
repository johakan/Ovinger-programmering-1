package Oving7;

import java.util.Scanner;
public class TestNyString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("skriv inn ønsket tekst: ");
        String tekst = sc.nextLine();

        NyString plukk = new NyString(tekst);
        System.out.println("printer ut kun første bokstav i ordene:");
        System.out.println(plukk.plukkUtForsteBokstav());

        System.out.println("Hviklen bokstav ønsker du å fjerne?");
        char bokstav = sc.next().charAt(0);
        String nyTekst;

        System.out.println("Teksten uten din valgte bokstav");
        System.out.println(plukk.plukkBokstav(bokstav));
    }
}
