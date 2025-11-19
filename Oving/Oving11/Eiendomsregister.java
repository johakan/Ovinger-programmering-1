package Oving11;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * valget mitt om å bruke ArrayList<> begrunnes av at antallet eiendommer kan variere
 * og ArrayList er fleksibel.
 */
public class Eiendomsregister {
  private ArrayList<Eiendom> eiendommer;

  /**
   * Oppretter et nytt Eiendomsregister
   */
  public Eiendomsregister() {
    eiendommer = new ArrayList<>();
  }

  /**
   * Legger til eiendommer i registeret
   *
   * @param e Eiendoms-objektet som skal legges til
   */
  public void leggTilEiendom(Eiendom e) {
    eiendommer.add(e);
  }

  /**
   *
   * @return Antall eiendommer i registeret
   */
  public int getAntallEiendommer() {
    return eiendommer.size();
  }

  /**
   * Sletter en eiendom basert på kommunenummer, gårdsnummer og bruksnummer
   *
   * @param kommunenummer Kommunenummer
   * @param gnr           Gårdsnummer
   * @param bnr           Bruksnummer
   * @return true hvis eiendommen ble slettet, false hvis den ikke fantes
   */
  public boolean slettEiendom(int kommunenummer, int gnr, int bnr) {
    Iterator<Eiendom> itr = eiendommer.iterator();
    while (itr.hasNext()) {
      Eiendom e = itr.next();
      if (e.getKommunenr() == kommunenummer && e.getGnr() == gnr && e.getBnr() == bnr) {
        itr.remove();
        return true;
      }
    }
    return false;
  }

  /**
   * Finner eiendommer i registeret basert på kummunenummer, bnr og gnr
   *
   * @param kommunenr Kommunenummer
   * @param gnr       Gårdsnummer
   * @param bnr       Bruksnummer
   * @return Eiendoms-objetet hvis funnet, om ikke null
   */
  public Eiendom finnEiendom(int kommunenr, int gnr, int bnr) {
    for (Eiendom e : eiendommer) {
      if (e.getKommunenr() == kommunenr && e.getGnr() == gnr && e.getBnr() == bnr) {
        return e;
      }
    }
    return null;
  }

    /**
     * beregner gjennomsnittsareal for alle eiendommer i registeret
     * @return gjennomsnittsareal, 0 hvis registeret er tomt.
     */
    public double beregnGjennomsnittsAreal () {
      if (eiendommer.isEmpty()) return 0;

      double sum = 0;
      for (Eiendom e : eiendommer) {
        sum += e.getAreal();
      }
      return sum / eiendommer.size();
    }
    /**
     * returnerer alle eiendommer med gitt gårdsnummer
     * @param gnr gårdsnummer
     * @return liste over eiendommer med dette gnr
     */
    public ArrayList<Eiendom> getAlleEiendommerMedGnr (int gnr){
      ArrayList<Eiendom> resultat = new ArrayList<>();
      for (Eiendom e : eiendommer) {
        if (e.getGnr() == gnr) {
          resultat.add(e);
        }
      }
      return resultat;
    }
}
