package Oving7;

public final class NyString {
    private final String tekst;

    public NyString(String tekst) {
        this.tekst = tekst;
    }

    public String plukkUtForsteBokstav() {
        String[] ord = tekst.split("\\s+");
        StringBuilder resultat = new StringBuilder();

        for (String ordet : ord) {
            if (!ordet.isEmpty()) {
                resultat.append(ordet.charAt(0));
            }
        }
        return resultat.toString();
    }

    public String plukkBokstav(char bokstav) {
        StringBuilder resultat = new StringBuilder();

        for (int i = 0; i < tekst.length(); i++) {
            char onsketBokstav = tekst.charAt(i);
            if (onsketBokstav != bokstav) {
                resultat.append(onsketBokstav);
            }
        }
        return resultat.toString();
    }
}


