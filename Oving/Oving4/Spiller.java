package Oving4;

import java.util.Random;

public class Spiller {

    private int sumPoeng = 0;
    private Random terning = new Random();

    public int getSumPoeng() {
        return sumPoeng;
    }

    public void kastTerningen() {
        int kast = terning.nextInt(6) + 1;
        System.out.println("spilleren kastet: " + kast);
        if (kast == 1) {
            sumPoeng = 0;
        } else {
            sumPoeng += kast;
        }
    }

    public boolean erFerdig() {
        return sumPoeng > 100;
    }
}

