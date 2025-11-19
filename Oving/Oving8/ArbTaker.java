package Oving8;

import java.util.Calendar;
public class ArbTaker {
    java.util.GregorianCalendar cal = new java.util.GregorianCalendar();
    int year = cal.get(java.util.Calendar.YEAR);

    private Person personalia;
    int arbtakernr;
    int ansettelsesar;
    double manedslonn;
    double skatteprosent;

    ArbTaker(Person personalia, int arbtakernr, int ansettelsesar, double manedslonn, double skatteprosent) {
        this.personalia = personalia;
        this.arbtakernr = arbtakernr;
        this.ansettelsesar = ansettelsesar;
        this.manedslonn = manedslonn;
        this.skatteprosent = skatteprosent;
    }

    public Person getPersonalia() {
        return personalia;
    }

    public int antallÅrAnsatt(){
        int now = cal.get(Calendar.YEAR);
        return now - ansettelsesar;
    }
    public boolean ansattLengreEnn(int år){
        return antallÅrAnsatt() > år;
    }
    public void setMånedslønn(double NyLonn) {
        manedslonn = NyLonn;
    }
    public void setSkatteprosent(double NySkatt) {
        skatteprosent = NySkatt;
    }

    public double getManedslonn() {
        return manedslonn;
    }
    public double getSkatteprosent() {
        return skatteprosent;
    }

    public double skattetrekkPerAr(){
        return ((manedslonn*(skatteprosent/100) * 10) + (manedslonn/2));
    }
    public String toString(){
        return "Arbeidstaker #" + arbtakernr + ": " + personalia.toString() +
                "\nJobbet her siden: " + ansettelsesar +
                "\nMånedslønn: " + manedslonn + " kr/mnd " +
                "\nSkatt: " +  skatteprosent + "%" +
                "\nSkattetrekk : " + skattetrekkPerAr() + " kr";
    }

}
