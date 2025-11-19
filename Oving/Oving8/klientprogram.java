package Oving8;

import java.util.Scanner;

public class klientprogram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Person person = new Person("Anderson", "Johanna", 2004);
        ArbTaker ansatt = new ArbTaker(person, 99, 2020, 45000,38);

        boolean print = true;

        while (print) {
            System.out.println("\t\tMENY");
            System.out.println("1. Vis arbeidstakerinfo");
            System.out.println("2. Endre månedslønn");
            System.out.println("3. Endre skatteprosent");
            System.out.println("4. Vis antall år ansatt");
            System.out.println("5. Avslutt");
            System.out.println("Skriv ditt valg: ");
            int valg = input.nextInt();

            switch (valg) {
                case 1:
                    System.out.println(ansatt.toString());
                    break;
                case 2:
                    System.out.println("Ny måndeslønn: ");
                    double nyLonn = input.nextDouble();
                    ansatt.setMånedslønn(nyLonn);
                    System.out.println("Ny månedslønn: " + ansatt.getManedslonn() + "kr");
                    System.out.println(ansatt.toString());
                    break;
                case 3:
                    System.out.println("Ny skatteprosent: ");
                    double nySkatteprosent = input.nextDouble();
                    ansatt.setSkatteprosent(nySkatteprosent);
                    System.out.println("Nytt skattetrekk: " + ansatt.getSkatteprosent() + "%");
                    System.out.println(ansatt.toString());
                    break;
                case 4:
                    System.out.print("Antall år ansatt: " + ansatt.antallÅrAnsatt());
                    if (ansatt.ansattLengreEnn(10)) {
                        System.out.println(" Har vært ansatt over 10 år");
                    } else {
                        System.out.println(" Har vært ansatt i mindre enn ti år");
                    }
                    break;
                case 5:
                    print = false;
                    System.out.println("Avslutter... ");
                    break;

                default:
                    System.out.println("Ugyldig input");
            }
        }
        input.close();
    }
}