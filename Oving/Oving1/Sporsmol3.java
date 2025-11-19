package Oving1;/*Q3 Skriv et program som leser inn et antall sekunder og beregner hvor mange timer, minutter og
sekunder dette er. (Hint: Bruk heltallsdivisjon.) Sett opp testdatasett og prøv ut program*/

import java.util.Scanner;

public class Sporsmol3 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

       System.out.println("antallSekunder:");
       int totaleSekunder = sc.nextInt();

       int timer = totaleSekunder/3600;
       int resterendeSekunder = totaleSekunder%3600;

       int minutter = resterendeSekunder/60;
       int sekunder = resterendeSekunder%60;

       System.out.println("Timer:" + timer + "Minutter:" + minutter + "Sekunder:" + sekunder);


    }
}
