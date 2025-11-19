package Oving2;/*Lag et program som hjelper oss i forhold til følgende problemstilling: Kjøttdeig av merke A
koster kr 35,90 for 450 gram, mens kjøttdeig av merke B koster kr 39,50 for 500 gram.
Hvilket merke er billigst?*/

public class IISporsmol2 {
    public static double beregnKiloPris(double pris, double vekt) {
        double prisPerGram = pris / vekt;
        double kilopris = prisPerGram * 1000;
        return kilopris;
    }
    public static void main(String[] args) {
        double kiloPrisA = beregnKiloPris(35.90, 450.0);
        System.out.println(kiloPrisA);

        double kiloPrisB = beregnKiloPris(39.50, 500.0);
        System.out.println(kiloPrisB);

        if (kiloPrisA > kiloPrisB) {
            System.out.println("kjøtteig B er billigere enn kjøtteig A");
        } else if (kiloPrisA < kiloPrisB) {
            System.out.println("kjøttdeig A er billigere enn kjøttdeig B");
        } else {
            System.out.println("begge har samme kilopris");
        }

    }


    }

