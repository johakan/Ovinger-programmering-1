package Oving6;

public class Tekstanalyse {
    private int[] antallTegn = new int[30];

    public Tekstanalyse(String tekst) {
        for (int i = 0; i < tekst.length(); i++) {
            char tegn = Character.toLowerCase(tekst.charAt(i));
            int index = finnIndex(tegn);
            antallTegn[index]++;
        }
    }

    private int finnIndex(char tegn) {
        if (tegn >= 'a' && tegn <= 'z') {
            return tegn - 'a';
        } else if (tegn == 'æ') {
            return 26;
        } else if (tegn == 'ø') {
            return 27;
        } else if (tegn == 'å') {
            return 28;
        } else {
            return 29;
        }
    }

    public int[] getAntallTegn() {
        return antallTegn;
    }

    public int totaltAntallBokstaver() {
        int sum = 0;
        for (int i = 0; i <= 28; i++) sum += antallTegn[i];
        return sum;
    }

    public int antallForskjelligeBokstaver() {
        int count = 0;
        for (int i = 0; i <= 28; i++) {
            if (antallTegn[i] > 0) count++;
        }
        return count;
    }

    public double prosentSomIkkeErBokstaver() {
        int totalt = totaltAntallBokstaver() + antallTegn[29];
        if (totalt == 0) return 0.0;
        return (antallTegn[29] * 100.0) / totalt;
    }

    public int sammeBokstaver(char bokstav) {
        int index = finnIndex(Character.toLowerCase(bokstav));
        return antallTegn[index];
    }

    public String[] mestBrukteBokstav() {
        int maks = 0;
        for (int i = 0; i <= 28; i++) {
            if (antallTegn[i] > maks) maks = antallTegn[i];
        }

        int count = 0;
        for (int i = 0; i <= 28; i++) {
            if (antallTegn[i] == maks && maks > 0) count++;
        }

        String[] bokstaver = new String[count];
        int idx = 0;
        for (int i = 0; i <= 28; i++) {
            if (antallTegn[i] == maks && maks > 0) {
                char c = (char) ('a' + i);
                if (i == 26) c = 'æ';
                else if (i == 27) c = 'ø';
                else if (i == 28) c = 'å';
                bokstaver[idx++] = String.valueOf(c);
            }
        }
        return bokstaver;
    }
}