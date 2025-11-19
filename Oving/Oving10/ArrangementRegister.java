package Oving10;
import java.util.ArrayList;
import java.util.Comparator;

public class ArrangementRegister {
    ArrayList<Arrangement> arrangement;

    public ArrangementRegister() {
        arrangement = new ArrayList<>();
    }

    public void registrerArrengement(Arrangement a) {                       //registrerer nytt arrangement
        arrangement.add(a);
    }
    public ArrayList<Arrangement> finnArrangementSted(String sted) {        //finner alle arrangement på gitt sted
        ArrayList<Arrangement> treff = new ArrayList();
        for (Arrangement a : arrangement) {
            if (a.getSted().equals(sted)) {
                treff.add(a);
            }
        }
        return treff;
    }
    public ArrayList<Arrangement> finnArrangementDato(long tid) {            //finner arrangement på gitt dato
        ArrayList<Arrangement> treff = new ArrayList();
        for (Arrangement a : arrangement) {
            if (a.getTid() / 10000 == tid) {
                treff.add(a);
            }
        }
        return treff;

    }
    public ArrayList<Arrangement> finnArrangementMellomDato(long start, long slutt) {
        ArrayList<Arrangement> treff = new ArrayList();
        for (Arrangement a : arrangement) {
            if (a.getTid() >= start && a.getTid() <= slutt) {
                treff.add(a);
            }
        }
        treff.sort(Comparator.comparingLong(Arrangement::getTid));         //returnerer datoer i et gitt tidsintervall, sortert etter tid

        return treff;

    }

    public ArrayList<Arrangement> sorterEtterSted() {
        ArrayList<Arrangement> liste = new ArrayList(arrangement);
        liste.sort(Comparator.comparing(Arrangement::getSted));
        return liste;
        }

    public ArrayList<Arrangement> sorterEtterDato() {
        ArrayList<Arrangement> liste = new ArrayList(arrangement);
        liste.sort(Comparator.comparingLong(Arrangement::getTid));
        return liste;
    }

    public ArrayList<Arrangement> sorterEtterType() {
        ArrayList<Arrangement> liste = new ArrayList(arrangement);
        liste.sort(Comparator.comparing(Arrangement::getType));
        return liste;
    }
}