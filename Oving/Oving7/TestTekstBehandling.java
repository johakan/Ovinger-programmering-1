package Oving7;

import java.util.Scanner;
public class TestTekstBehandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Skriv inn ønsket tekst:");
        String tekst = sc.nextLine();

        Tekstbehandling behandler = new Tekstbehandling(tekst);

        System.out.println("Antall ord:");
        System.out.println(behandler.antallOrd());

        System.out.println("Gjennomsnittslengde av ordene: ");
        System.out.println(String.format("%.2f", behandler.gjennomsnittLengde()));

        System.out.println("Snittlenge av ord i periode: ");
        System.out.println(behandler.snittPeriode());

        System.out.println("Skifte ut ordet:");
        String gammeltOrd = sc.nextLine();

        System.out.println("Nytt ord:");
        String nyttOrd = sc.nextLine();

        String nyTekst = behandler.bytteUtOrd(gammeltOrd, nyttOrd);
        System.out.println("Ny test: " + nyTekst);

        System.out.println("Original tekst:");
        System.out.println(behandler.getTekst());

        System.out.println("Teksten i capslock:");
        System.out.println(behandler.getTekst().toUpperCase());
    }
}
