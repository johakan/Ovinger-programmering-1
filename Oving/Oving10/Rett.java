package Oving10;

public class Rett {
  private String navn;
  private String oppskrift;
  private String type;
  private double pris;

  public Rett(String navn, String oppskrift, String type, double pris) {
    this.navn = navn;
    this.oppskrift = oppskrift;
    this.type = type;
    this.pris = pris;
  }
  public String getNavn() {
    return navn;
  }
  public String getOppskrift() {
    return oppskrift;
  }
  public String getType() {
    return type;
  }
  public double getPris() {
    return pris;
  }
  @Override
  public String toString() {
    return navn + " (" + type + ") " + pris +"kr" + " Oppskrift: " + oppskrift;
    }
}
