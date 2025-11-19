package Oving5;

import java.util.Random;
public class minRandom {
    private Random random;
    public minRandom() {
        random = new Random();
    }
    public int nesteHeltall(int nedre, int ovre){
        return nedre + random.nextInt(ovre - nedre);
    }
    public double nesteDesimaltall(double nedre, double ovre) {
        return nedre + random.nextDouble() * (ovre-nedre);
    }
}
