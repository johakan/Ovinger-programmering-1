package Oving5;

import Oving6.Tekstanalyse;

public class testMinRandom{
    public static void main(Tekstanalyse[] args) {
        minRandom min = new minRandom();
        for (int i = 0; i < 10; i++) {
            System.out.println(min.nesteHeltall(0, 10));
        }
        System.out.println();
        for (int i = 0; i < 10; i++) {
            System.out.println(min.nesteDesimaltall(0.0, 1.0));
        }
        System.out.println();
    }
}
