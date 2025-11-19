package Oving7;

public class Tekstbehandling {
    private String tekst;

    public Tekstbehandling(String tekst) {
        this.tekst = tekst;
    }

    public String getTekst() {
        return tekst;
    }

    public int antallOrd() {
        String[] ordArray = tekst.split("[^\\p{L}\\p{N}]+");
        int antallOrd = 0;

        for (String ord : ordArray) {
            if (!ord.isEmpty()) {
                antallOrd++;
            }
        }
        return antallOrd;
    }

    public double gjennomsnittLengde() {
        String[] ordArray = tekst.split("[^\\p{L}\\p{N}]+");
        int totalLengde = 0;
        int antallOrd = 0;

        for (String ord : ordArray) {
            if (!ord.isEmpty()) {
                totalLengde += ord.length();
                antallOrd++;
            }
        }
        if (totalLengde == 0) {
            return 0;
        }
        return (double) totalLengde / antallOrd;
    }

    public double snittPeriode() {
        String[] perioder = tekst.split("[.!?:]+\\s*");
        int totalOrd = 0;
        int antallPerioder = 0;
        for (String period : perioder) {
            period = period.trim();
            if (period.isEmpty()) continue;

            String[] ord = period.split("[^\\p{L}\\p{N}]+");
            int antallOrdPeriode = 0;
            for (String ord2 : ord) {
                if (!ord2.isEmpty()) antallOrdPeriode++;
            }
            totalOrd += antallOrdPeriode;
            antallPerioder++;
        }
        if (antallPerioder == 0) return 0;
        return (double) totalOrd / antallPerioder;
    }
    public String bytteUtOrd(String gammeltOrd, String nyttOrd) {
        return tekst.replaceAll("\\b" + gammeltOrd + "\\b", nyttOrd);
    }
}



