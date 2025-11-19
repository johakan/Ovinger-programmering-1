package Oving11;
  /**
   * klassen {@code Eiendom} represneterer en bestemt eiendom i en kommune.
   * den inneholder informasjon om kommunenummer, gårds- og bruksnummer,
   * eventuelt bruksnavn, areal og eier av eiendomen
   *
   * klassen bruker get- og set-metoder for å ivareta prinsippet om inkapsling.
   * dette betyr at feltverdiene holdes private, og kun kan leses/endres via egne metoder.
   * dette gir bedre kontroll over hvordan data håndteres og beskytter mot ugyldige endringer.
   */
  public class Eiendom {
    private String kommunenavn;
    private int kommunenr;
    private int gnr;                      //gårdsnummer
    private int bnr;                      //bruksnummer
    private String bruksnavn;
    private double areal;                 //m**2
    private String navnEier;
    /**
     * Oppretter et nytt {@code Eiendom}-objekt med definerte verdier.
     *
     * @param kommunenr kommunenr
     * @param kommunenavn kommunenavn
     * @param gnr gårdsnummer
     * @param bnr bruksnummer
     * @param bruksnavn bruksnavn på tomten (kan være tom streng)
     * @param areal areal av eiendom
     * @param navnEier navn på eier av eiendommen
     */
    public Eiendom(int kommunenr, String kommunenavn, int gnr, int bnr,
                   String bruksnavn, double areal, String navnEier) {
      this.kommunenr = kommunenr;
      this.kommunenavn = kommunenavn;
      this.gnr = gnr;
      this.bnr = bnr;
      this.bruksnavn = bruksnavn;
      this.areal = areal;
      this.navnEier = navnEier;
    }
    /**
     * henter kommunenummeret til eiendommen
     * @return kommunenummeret
     *
     * get-metoden brukes i stedet for å gi direkte tilgang til feltet,
     * slik at informasjonen kan leses uten å kunne endres utenom kontroll.
     */
    public int getKommunenr() {
      return kommunenr;
    }
    /**
     * henter kommunenavnet
     * @return kommunenavnet
     */
    public String getKommunenavn() {
      return kommunenavn;
    }
    /**
     * henter gårdsnummeret
     * @return gårdsnummert
     */
    public int getGnr() {
      return gnr;
    }
    /**
     * henter bruksnummeret
     * @return bruksnummeret
     */
    public int getBnr() {
      return bnr;
    }

    /**
     * henter bruksnavnet til eiendommen
     * @return bruksnavnet
     */
    public String getBruksnavn() {
      return bruksnavn;
    }
    /**
     * henter arealet til eiendommen i kvadratmeter
     * @return arealet
     */
    public double getAreal() {
      return areal;
    }
    /**
     * henter navnet på eieren av eiendommen
     * @return eierens navn
     */
    public String getNavnEier() {
      return navnEier;
    }
    /**
     * endrer navnet på eieren av eiendommen
     * @param navnEier
     *
     * set-metoden brukes for å kunne endre verdier på en kontrollert måte,
     * f.eks. kan man senere legge inn validering her for å sikre at feltet
     * ikke settes til ugyldige verdier.
     *
     */
    public void setNavnEier(String navnEier) {
      this.navnEier = navnEier;
    }
    /**
     * endrer bruksnavnet på eiendommen
     *
     * @param bruksnavn
     */
    public void setBruksnavn(String bruksnavn) {
      this.bruksnavn = bruksnavn;
    }

    /**
     * Returnerer en tekststreng med den unike IDen til eiendommen på formatet
     * kommunenummer-bnr/bnr.
     *
     * @return en streng som representerer den unike IDen til eiendommmen
     */
    public String getID() {
      return kommunenr + "-" + gnr + "/" + bnr;
    }
    /**
     * returnerer en tekstilig representasjon av eiendommen
     * @return en streng med informasjon om eiendommen
     */

  @Override
  public String toString() {
    return "Kommune: " + kommunenavn + " " +
        "\n Kommunenr-gnr/bnr: " + getID() +
        (bruksnavn != null && !bruksnavn.isEmpty() ? "\n Bruksnavn: " + bruksnavn : " ") +
        "\n Areal: " + areal +
        "\n Navn av eier: " + navnEier;
  }
  }
