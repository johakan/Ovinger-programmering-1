package Oving10;

public class Arrangement {
    private int ID;
    private String navn;
    private String sted;
    private String arrangor;
    private String type;
    private long tid;


    public Arrangement(int ID, String navn, String sted, String arrangor, String type, long tid){
        this.ID = ID;
        this.navn = navn;
        this.sted = sted;
        this.arrangor = arrangor;
        this.type = type;
        this.tid = tid;

    }
    public int getID() {
        return ID;
    }
    public String getNavn() {
        return navn;
    }
    public String getSted() {
        return sted;
    }
    public String getArrangor() {
        return arrangor;
    }
    public String getType() {
        return type;
    }
    public long getTid() {
        return tid;
    }
    public String formatertTid() {
        String t = String.valueOf(tid);
        String dato = t.substring(6, 8) + "." + t.substring(4, 6) + "." + t.substring(0, 4);
        String klokkeslett = t.substring(8, 10) + ":" + t.substring(10, 12);
        return dato + " kl. " + klokkeslett;
    }

    @Override
    public String toString(){
        return "Arrangement ID + navn: " + ID + " " + navn +
                "\n Hvor og når: " + sted + ", " + formatertTid() +
                "\n Type: " + type +
                "\n Arrangør: " + arrangor;
    }
}
