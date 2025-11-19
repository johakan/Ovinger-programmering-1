package Oving9;

public class Student {
    private final String navn;
    private int antOppg;

    public Student(String navn) {
        this.navn = navn;
        this.antOppg = 0;
    }
    public String getNavn() {
        return navn;
    }
    public int getAntOppg() {
        return antOppg;
    }
    public void økAntOppg(int økning) {
        if (økning > 0){
            antOppg += økning;
        }
    }
    @Override
    public String toString() {
        return navn + " har " + antOppg + " godkjente oppgaver.";
    }
}

