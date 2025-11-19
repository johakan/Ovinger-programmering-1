package Oving10;
import java.util.ArrayList;

public class Meny {
  private  ArrayList<Rett> retter;
  private String navn;

  public Meny(String navn) {
    this.navn = navn;
    this.retter = new ArrayList<>();
  }
  public void registrerRett(Rett r) {
    if(r != null) {
      retter.add(r);
    }
  }

  public ArrayList<Rett> getRetter() {
    return retter;
  }
  public String getNavn() {
    return navn;
  }

  public double getTotalPris() {
    double sum = 0;
    for (Rett r : retter) {
      sum += r.getPris();
    }
    return sum;
  }
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Meny: ").append(navn).append("\n");
    for (Rett r : retter) {
      sb.append(" - ").append(r).append("\n");
    }
    sb.append("Totalpris: ").append(getTotalPris()).append("kr");
    return sb.toString();
  }
}