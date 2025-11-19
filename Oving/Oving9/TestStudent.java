package Oving9;

public class TestStudent {
    public static void main(String[] args) {
        Student stud = new Student("johanna");

        assert stud.getNavn().equals("johanna") : "feil, navnet skal være johanna";

        assert stud.getAntOppg() == 0 : "feil, startverdi skal være = 0";

        stud.økAntOppg(6);
        assert stud.getAntOppg() == 6 : "feil, det skal være 6 godkjente oppgaver";

        stud.økAntOppg(-1);
        assert stud.getAntOppg() == 6 : "feil, negativ endring skal ikke påvirke systemet";

        String forventet = "johanna har 6 godkjente oppgaver.";
        assert stud.toString().equals(forventet) : "feil i toString: " + stud.toString();

        System.out.println("Systemet funker som forventet.");

    }
}
