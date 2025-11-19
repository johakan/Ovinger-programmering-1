package Oving6;

public class Oving6 {
    public static void main(Tekstanalyse[] args) {
        java.util.Random rand = new java.util.Random();
        int[] antall = new int[10];

        for (int i = 0; i < 5000; i++) {
            int tall = rand.nextInt(10);
            antall[tall]++;
            }
        for (int i = 0; i < antall.length; i++) {
            int stjerner = Math.round(antall[i]) / 100;
            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < stjerner; j++) {
                sb.append("*");
            }
            System.out.println(i + " " + antall[i] + " " + sb);
        }
        }
    }
