package Oving9;

import java.util.Scanner;
public class KlientOppgaveoversikt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Oppgaveoversikt oversikt = new Oppgaveoversikt(99);

        boolean kjører = true;

        while (kjører) {
            System.out.println("1. Registrer ny student.");
            System.out.println("2. Søk etter student");
            System.out.println("3. Besøk student");
            System.out.println("4. Antall registrerte studenter.");
            System.out.println("5. Avslutt");

            int oppgave = sc.nextInt();
            sc.nextLine();

            switch (oppgave) {
                case 1:
                    System.out.println("Studentens navn: ");
                    String nyttNavn = sc.nextLine();
                    oversikt.nyStudent(nyttNavn);
                    System.out.println("Oving9.Student registrert.");
                    break;
                case 2:
                    System.out.println("Studentens navn: ");
                    String navn = sc.nextLine();
                    if (oversikt.finnStudent(navn) != -1) {
                        System.out.println("Oving9.Student er registrert!");
                    } else {
                        System.out.println(navn + " finnes ikke i systemet.");
                    }
                    break;
                case 3:
                    System.out.println("Studentens navn: ");
                    String Navn = sc.nextLine();
                    int index = oversikt.finnStudent(Navn);
                    if (index != -1){
                        boolean regStudent = true;
                        while (regStudent) {
                            System.out.println("\n Oving9.Student: " + Navn);
                            System.out.println("1. Legg til godkjente oppgaver");
                            System.out.println("2. Se godkjente oppgaver");
                            System.out.println("3. Gå tilbake");
                            int regOppgave = sc.nextInt();
                            sc.nextLine();

                            switch (regOppgave) {
                                case 1:
                                    System.out.println("Hvor mange godkjente oppgaver vil du legge til?");
                                    int økning = sc.nextInt();
                                    oversikt.økAntOppg(Navn, økning);
                                    System.out.println("Oppgaver lagt til.");
                                    break;
                                case 2:
                                    int antall = oversikt.finnAntalOppg(Navn);
                                    System.out.println(Navn + " har " + antall + " godkjente oppgaver");
                                    break;
                                case 3:
                                    regStudent = false;
                                default:
                                    System.out.println("Ugyldig valg.");
                                    break;
                            }
                        }
                    }else{
                        System.out.println("Studenten er ikke registrert");
                    }
                case 4:
                    System.out.println("Antall studenter registrert \n" + oversikt.getAntStud());
                    break;
                case 5:
                    kjører = false;
                    System.out.println("Avslutter programmet..");
                    break;
                default:
                    System.out.println("Ugyldig input, prøv igjen.");
            }
        }
        sc.close();
    }
}