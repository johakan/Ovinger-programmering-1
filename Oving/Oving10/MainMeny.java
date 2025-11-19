package Oving10;

import java.util.ArrayList;
import java.util.Scanner;


public class MainMeny {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    MenyRegister registrer = new MenyRegister();

    registrer.registrerRett(new Rett("smørbrød", "brød og smør", "forrett", 89));
    registrer.registrerRett(new Rett("Biff med potet", "biff og potet", "hovedrett", 289));
    registrer.registrerRett(new Rett("tiramisu", "tira og misu", "dessert", 99));

    Meny meny1 = new Meny("Lunsjmeny");
    Rett rett1 = registrer.finnRett("smørbrød");
    Rett rett2 = registrer.finnRett("Biff med potet");
    Rett rett3 = registrer.finnRett("tiramisu");

    meny1.registrerRett(registrer.finnRett("smørbrød"));
    meny1.registrerRett(registrer.finnRett("Biff med potet"));
    meny1.registrerRett(registrer.finnRett("tiramisu"));

    registrer.registrerMeny(meny1);

    boolean kjører = true;
    while (kjører) {
      System.out.println("\n\t\t=== MENYREGISTER ===");
      System.out.println("1. Registrer ny rett.");
      System.out.println("2. Søk etter rett.");
      System.out.println("3. Søk etter forrett, hovedrett eller dessert.");
      System.out.println("4. Registrer ny meny.");
      System.out.println("5. Vis menyer mellom to summer. ");
      System.out.println("6. Avslutt.");

      int valg = sc.nextInt();
      sc.nextLine();

      switch (valg) {
        case 1:
          System.out.println("1. Registrer ny rett.");
          System.out.println("Navn på rett: ");
          String navn = sc.nextLine();

          System.out.println("Oppskrift: ");
          String oppskrift = sc.nextLine();

          System.out.println("Type rett (forrett, hovedrett, dessert): ");
          String type = sc.nextLine();

          System.out.println("Pris: ");
          double pris = sc.nextInt();

          registrer.registrerRett(new Rett(navn, oppskrift, type, pris));
          System.out.println("Ny rett er registrert! ");
          break;

        case 2:
          System.out.println("Skriv inn navn på rett: ");
          navn = sc.nextLine();
          Rett funnet = registrer.finnRett(navn);
          if (funnet != null) System.out.println(funnet);
          else {
            System.out.println("Ingen retter med dette navnet.");
          }
          break;

        case 3:
          System.out.println("Ønsker du forrett, hovedrett eller dessert?");
          type = sc.nextLine();
          ArrayList<Rett> funn = registrer.finnRetterAvType(type);
          if (funn != null) {
            for (Rett r : funn) {
              System.out.println(r);
            }
          }
          break;

        case 4:
          System.out.println("Skriv inn ønsket navn på menyen: ");
          String menyNavn = sc.nextLine();
          Meny meny = new Meny(menyNavn);

          boolean leggTil = true;
          while (leggTil) {
            System.out.println("Skriv inn navn på rett til den nye menyen.");
            navn = sc.nextLine();
            Rett r = registrer.finnRett(navn);

            if (r != null) {
              meny.registrerRett(r);
              System.out.println("Rett lagt til: " + r.getNavn());
            } else {
              System.out.println("Ingen retter med dette navnet.");
            }
            System.out.println("Legge til flere retter? ja/nei");
            String svar = sc.nextLine();
            if (svar.equalsIgnoreCase("nei")) {
              leggTil = false;
            }
          }
          registrer.registrerMeny(meny);
          System.out.println("Ny meny registrert!");
          break;

        case 5:
          System.out.println("skriv inn laveste sum:");
          Double min = sc.nextDouble();
          System.out.println("skriv inn høyeste sum:");
          Double max = sc.nextDouble();
          sc.nextLine();

          ArrayList<Meny> treff = registrer.finnMenyerPris(min, max);
          if (treff.isEmpty()) {
            System.out.println("Ingen menyer i dette prisintervallet.");
          } else {
            for (Meny m : treff) {
              System.out.println(m);
            }
          }
          break;

        case 6:
          kjører = false;
          System.out.println("Avslutter...");
          break;
        default:
          System.out.println("Ugyldig input.");
      }
    }
  }
}
