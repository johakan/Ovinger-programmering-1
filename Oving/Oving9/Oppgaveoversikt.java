package Oving9;

public class Oppgaveoversikt{
    private Student[] studenter;
    private int antStud;

    public Oppgaveoversikt(int i){
        studenter = new Student[100];
    }
    public void nyStudent(String navn){
        if (finnStudent(navn) == -1 && antStud < studenter.length){
            studenter[antStud] = new Student(navn);
            antStud++;

        }
    }
    public void økAntOppg(String navn, int økning){
        int index = finnStudent(navn);
        if (index != -1){
            studenter[index].økAntOppg(økning);
        }
    }
    public int finnAntalOppg(String navn){
        int index = finnStudent(navn);
        if (index != -1){
            return studenter[index].getAntOppg();
        }
        return -1;
    }
    int finnStudent(String navn){
        for (int i = 0; i < antStud; i++){
            if (studenter[i].getNavn().equalsIgnoreCase(navn)){
                return i;
            }
        }
        return -1;
    }

    public int getAntStud() {
        return antStud;
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Registrerte studenter: \n");
        for (int i = 0; i < antStud; i++){
            sb.append(studenter[i].toString()).append("\n");
        }
        return sb.toString();
    }
}
