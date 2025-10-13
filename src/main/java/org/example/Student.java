package org.example;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String nume;
    private String prenume;
    private String grupa;
    private List<Integer> note;
    private int nrRest;
    public Student(String nume,String prenume, String grupa) {
        this.nume = nume;
        this.prenume = prenume;
        this.grupa = grupa;
        note = new ArrayList<Integer>();
    }

    public String getName() {
        return nume;
    }
    public String getPrenume() {
        return prenume;
    }

    public String getGrupa() {
        return grupa;
    }

    public void addNota(int nota) {
        this.note.add(nota);
        if(nota<5)
            this.nrRest++;
    }
    public Integer medie(){
        int medie=0;
        for (Integer integ : this.note) {
            medie += integ;
        }
        medie = medie / this.note.size();
        return (int) medie;
    }
    public int getnrRest() {
        return nrRest;
    }
    public boolean esteIntegralist(int nota) {
        if(this.medie()>=5)
            return true;
        return false;
    }
    public String toString() {
        String result="";
        result+=grupa;
        result+=" ";
        result+=nume;
        result+=" ";
        result+=prenume;
        result+=" ";
        result+=this.medie();
        return result;
    }
}
