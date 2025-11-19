package Oving8;

public class Person {
    private String etternavn;
    private String fornavn;
    private int fodselsar;

    Person(String etternavn, String fornavn, int fodselsar) {
        this.etternavn = etternavn;
        this.fornavn = fornavn;
        this.fodselsar = fodselsar;
    }
    public String getEtternavn() {
        return etternavn;
    }
    public String getFornavn() {
        return fornavn;
    }
    public int getFodselsar(){
        return fodselsar;
    }
    public String toString(){
        return "Navn: " + etternavn + ", " + fornavn + " Født: " + fodselsar;
    }
}