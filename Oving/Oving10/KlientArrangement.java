package Oving10;
import java.util.ArrayList;
import java.util.Scanner;

public class KlientArrangement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrangementRegister registrer = new ArrangementRegister();

        boolean kjorer = true;
        while (kjorer) {
            System.out.println("1. Registrer nytt arrangement.");
            System.out.println("2. Søk etter arrangement på sted.");
            System.out.println("3. Søk etter arrangement på dato.");
            System.out.println("4. Søk etter arrangement mellom to datoer.");
            System.out.println("5. Vis hvor arrangementer er. ");
            System.out.println("6. Vis når arrangementer er.");
            System.out.println("7. Vis hvikle arrangementer som er.");
            System.out.println("8. Avslutt.");

            int valg = sc.nextInt();
            sc.nextLine();

            switch (valg) {
                case 1:
                    System.out.println("ID nummer: ");
                    int ID = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Navn: ");
                    String navn = sc.nextLine();

                    System.out.println("Sted: ");
                    String sted = sc.nextLine();

                    System.out.println("Arrangør: ");
                    String arrangor = sc.nextLine();

                    System.out.println("Type arrangement: ");
                    String type = sc.nextLine();

                    System.out.println("Tidspunkt (YYYYMMDDHHMM): ");
                    long tid = Long.parseLong(sc.nextLine());

                    Arrangement a = new Arrangement(ID, navn, sted, arrangor, type, tid);
                    registrer.registrerArrengement(a);
                    System.out.println("Arrangement registrert! ");
                    break;

                case 2:
                    System.out.println("Hvor vil du finne arrangement? ");

                    sted = sc.nextLine();

                    ArrayList<Arrangement> treff = registrer.finnArrangementSted(sted);

                    if (treff.isEmpty()) {
                        System.out.println("Ingen arrangement funnet på denne plassen.");
                    } else {
                        System.out.println("Arrangementer på " + sted + ":");
                        for (Arrangement arr : treff) {
                            System.out.println(arr);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Hvilken dato ønsker du finne arrangement? (YYYYMMDD) ");
                    long tid1 = Long.parseLong(sc.nextLine());

                    ArrayList<Arrangement> funn = registrer.finnArrangementDato(tid1);

                    if (funn.isEmpty()) {
                        System.out.println("Ingen arrangement på denne tiden.");
                    } else {
                        for (Arrangement arr : funn) {
                            System.out.println(arr);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Legg inn startdato (YYYYMMDD):");
                    long startdato = Long.parseLong(sc.nextLine()) * 10000;

                    System.out.println("Legg inn sluttdato (YYYYMMDD):");
                    long sluttdato = Long.parseLong(sc.nextLine()) * 10000 + 2359;

                    ArrayList<Arrangement> liste = registrer.finnArrangementMellomDato(startdato, sluttdato);

                    if (liste.isEmpty()) {
                        System.out.println("Ingen arrangement i denne perioden.");
                    } else {
                        System.out.println("Arrangementer i denne perioden:");
                        for (Arrangement arr : liste) {
                            System.out.println(arr);
                        }
                    }
                    break;

                case 5:
                    ArrayList<Arrangement> alle = registrer.sorterEtterSted();
                    if (alle.isEmpty()) {
                        System.out.println("Ingen arrangement.");
                    } else {
                        System.out.println("Steder med arrangement:");
                        ArrayList<String> steder = new ArrayList<>();

                        for (Arrangement arr : alle) {
                            if (!steder.contains(arr.getSted())) {
                                steder.add(arr.getSted());
                                System.out.println("-" + arr.getSted());
                            }
                        }
                    }
                    break;

                case 6:
                    ArrayList<Arrangement> alt = registrer.sorterEtterDato();
                    if (alt.isEmpty()) {
                        System.out.println("Ingen arrangement.");
                    } else {
                        System.out.println("Tidspunkt for alt arrangementer:");

                        for (Arrangement arr : alt) {
                            System.out.println(arr.formatertTid() + " - " +  arr.getNavn());
                        }
                    }
                    break;

                case 7:
                    ArrayList<Arrangement> typer = registrer.sorterEtterType();
                    if (typer.isEmpty()) {
                        System.out.println("Ingen arrangement.");
                    } else {
                        System.out.println("Type arrangementer:");
                        ArrayList<String> typ = new ArrayList<>();

                        for (Arrangement arr : typer) {
                            String typeNavn = arr.getType();
                            if (!typ.contains(typeNavn)) {
                                typ.add(typeNavn);
                                System.out.println("-" + typeNavn);
                            }
                        }
                    }
                    break;

                case 8:
                    kjorer = false;
                    System.out.println("Avslutter...");
                    break;
                    default:
                        System.out.println("Ugyldig input.");
            }
        }
    }
}