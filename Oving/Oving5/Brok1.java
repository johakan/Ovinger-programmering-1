package Oving5;

import java.util.Scanner;

public class Brok1 {
    private int teller1;
    private int nevner1;

    public Brok1(int teller1, int nevner1) {
        if (nevner1 == 0) {
            throw new IllegalArgumentException("Dette er ikke en ekte brøk");
        }
        this.teller1 = teller1;
        this.nevner1 = nevner1;
    }
    public Brok1(int teller1) {
        this.teller1 = teller1;
        this.nevner1 = 1;
    }
    public int getTeller1() {
        return teller1;
    }
    public int getNevner1() {
        return nevner1;
    }
    public void add(Brok1 brok2) {
        teller1 = teller1 * brok2.nevner1 + nevner1 * brok2.teller1;
        nevner1 = nevner1 * brok2.nevner1;
    }
    public void sub(Brok1 brok2) {
        teller1 = teller1 * brok2.nevner1 - nevner1 * brok2.teller1;
        nevner1 = nevner1 * brok2.nevner1;
    }
    public void multiply(Brok1 brok2) {
        teller1 = teller1 * brok2.teller1;
        nevner1 = nevner1 * brok2.nevner1;
    }
    public void divide(Brok1 brok2) {
        if (brok2.teller1 == 0) {
            throw new IllegalArgumentException("Dette er ikke en ekte brøk");
        }
        teller1 = teller1 * brok2.nevner1;
        nevner1 = nevner1 * brok2.teller1;
    }
    public String toString() {
        return teller1 + "/" + nevner1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("skriv inn første brøk: ");

        System.out.println("teller: ");
        int tellerA = sc.nextInt();
        System.out.println("nevner: ");
        int nevnerA = sc.nextInt();
        Brok1 brok1 = new Brok1(tellerA, nevnerA);

        System.out.println("skriv inn andre brøk: ");
        System.out.println("teller: ");
        int tellerB = sc.nextInt();
        System.out.println("nevner: ");
        int nevnerB = sc.nextInt();
        Brok1 brok2 = new Brok1(tellerB, nevnerB);

        brok1.add(brok2);
        System.out.println("Brøkene addert: " + brok1);
        brok1 = new Brok1(tellerA, nevnerA);

        brok1.sub(brok2);
        System.out.println("Brøkene subtrahert: " + brok1);
        brok1 = new Brok1(tellerA, nevnerA);

        brok1.multiply(brok2);
        System.out.println("Brøkene multiplisert: " + brok1);
        brok1 = new Brok1(tellerA, nevnerA);

        brok1.divide(brok2);
        System.out.println("Brøkene dividert: " + brok1);
    }
}