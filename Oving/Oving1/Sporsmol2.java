package Oving1;//Q2

import java.util.Scanner;

public class Sporsmol2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("antallTimer");
        int timer  = sc.nextInt();

        System.out.println("antallMinutter");
        int minutter = sc.nextInt();

        System.out.println("antallSekunder");
        int sekunder = sc.nextInt();

        int totaleSekunder = timer * 3600 + minutter * 60 + sekunder;

        System.out.println("totaleSekunder:" + totaleSekunder);

    }
}
