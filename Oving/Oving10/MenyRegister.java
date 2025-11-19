package Oving10;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MenyRegister {
  private ArrayList<Rett> retter;
  private ArrayList<Meny> menyer;

  public MenyRegister() {
    retter = new ArrayList<>();
    menyer = new ArrayList<>();
  }
  public void registrerRett(Rett r) {
    retter.add(r);
  }
  public Rett finnRett(String navn) {
    for (Rett r : retter) {
      if (r.getNavn().equalsIgnoreCase(navn)) {
        return r;
      }
    }
    return null;
  }
  public ArrayList<Rett> finnRetterAvType(String type) {
    ArrayList<Rett> treff = new ArrayList();
    for (Rett r : retter) {
      if (r.getType().equalsIgnoreCase(type)) {
        treff.add(r);
      }
    }
    return treff;
  }
  public void registrerMeny(Meny m) {
    menyer.add(m);
  }
  public void sorterEtterType() {
    Collections.sort(retter, Comparator.comparing(Rett::getType));
  }

  public ArrayList<Meny> finnMenyerPris(double minPris, double maxPris) {
    ArrayList<Meny> funn = new ArrayList();
    for (Meny m : menyer) {
      double total = m.getTotalPris();
      if (total >= minPris && total <= maxPris) {
        funn.add(m);
      }
    }
    return funn;
  }
}