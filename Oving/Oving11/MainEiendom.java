package Oving11;

import java.util.ArrayList;
import java.util.Scanner;


public class MainEiendom {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Eiendomsregister register = new Eiendomsregister();
/**
 * forhåndsregistrerte eiendommer
 */
    register.leggTilEiendom(new Eiendom(1445, "Gloppen", 77, 631, "", 1017.6, "Jens Olsen"));
    register.leggTilEiendom(new Eiendom(1445, "Gloppen", 77, 131, "Syningom", 661.3, "Nicolay Madsen"));
    register.leggTilEiendom(new Eiendom(1445, "Gloppen", 75, 19, "Fugletun", 650.6, "Evilyn Jensen"));
    register.leggTilEiendom(new Eiendom(1445, "Gloppen", 74, 188, "", 1457.2, "Karl Ove Bråten"));
    register.leggTilEiendom(new Eiendom(1445, "Gloppen", 69, 47, "Høiberg", 1339.4, "Elsa Indregård"));

    boolean running = true;
    while (running) {
      System.out.println("\n***** MENY *****\n");
      System.out.println("1. Legg til eiendom");
      System.out.println("2. Slett eiendom");
      System.out.println("3. Vis antall eiendommer");
      System.out.println("4. Søk etter eiendom (kommunenummer, gnr, bnr)");
      System.out.println("5. Finn gjennomsnittsareal for alle eiendommer");
      System.out.println("6. Finn alle eiendommer med gitt gårdsnummer");
      System.out.println("7. Avslutt");
      System.out.println("\nVelg et a alternativene over (1-7): \n");

      int valg = sc.nextInt();
      sc.nextLine();

      switch (valg){
        case 1:
          System.out.println("Legg til eiendom");

          System.out.println("Kommunenavn:");
          String kommunenavn = sc.nextLine();

          System.out.println("Kommunenummer:");
          int kommunenummer = sc.nextInt();

          System.out.println("Bruksnummer:");
          int bnr = sc.nextInt();

          System.out.println("Gårdsnummer:");
          int gnr = sc.nextInt();
          sc.nextLine();

          System.out.println("Bruksnavn:");
          String bruksnavn = sc.nextLine();

          System.out.println("Areal:");
          double areal = sc.nextDouble();
          sc.nextLine();

          System.out.println("Navn på eier:");
          String navnEier = sc.nextLine();

          Eiendom nyEiendom = new Eiendom(kommunenummer, kommunenavn, bnr, gnr,
              bruksnavn, areal, navnEier);
          register.leggTilEiendom(nyEiendom);

          System.out.println("Eiendomen er registrert!");
          break;
        case 2:
          System.out.println("Slett eiendom");

          System.out.println("Kommunenummer:");
          int kNr = sc.nextInt();

          System.out.println("Gårdsnummer:");
          int gNr = sc.nextInt();

          System.out.println("Bruksnummer:");
          int bNr = sc.nextInt();
          sc.nextLine();

          boolean slettet = register.slettEiendom(kNr, gNr, bNr);
          if (slettet) {
            System.out.println("Eiendomen er slettet!");
          }else{
            System.out.println("Eiendomen er ikke i registeret");
          }
          break;

        case 3:
          System.out.println("Antall eiendommer i registeret: " + register.getAntallEiendommer());
          break;

        case 4:
          System.out.println("Kommunenummer:");
          int komNr = sc.nextInt();

          System.out.println("Gårdsnummer:");
          int grNr = sc.nextInt();

          System.out.println("Bruksnummer:");
          int brNr = sc.nextInt();
          sc.nextLine();

           Eiendom funn = register.finnEiendom(komNr, grNr, brNr);
          if (funn == null) {
            System.out.println("Eiendomen er ikke i registeret");
          } else{
            System.out.println(funn);
          }

          break;
        case 5:
          double gjennomsnitt = register.beregnGjennomsnittsAreal();
          System.out.println("Gjennomsnitt: " + gjennomsnitt + "m^2");
          break;

        case 6:
          System.out.println("Gårdsnummer for å finne eiendommer:");
          int finnGnr = sc.nextInt();
          sc.nextLine();

          ArrayList<Eiendom> treff = register.getAlleEiendommerMedGnr(finnGnr);
          if(treff.isEmpty()){
            System.out.println("Ingen eiendommer registrert med dette gårdsnummeret.");
          } else{
            System.out.println("Fant følgende eiendommer:");
            for(Eiendom eiendom : treff){
              System.out.println(eiendom);
              System.out.println("------------------");
            }
          }
          break;

        case 7:
          System.out.println("Takk for ditt besøk i Eiendomsregisteret!\n");
          running = false;
          break;

          default:
            System.out.println("ukjent input.. ");
      }
    }
    sc.close();
  }
}
