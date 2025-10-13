package org.example;

import java.util.*;
import java.util.stream.IntStream;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       // problema1();
        problema2();
    }
    public static void problema1() {
        List<Integer> x = new ArrayList();
        List<Integer> y = new ArrayList();
        List<Integer> xPlusY = new ArrayList(); //a
        Set<Integer> zSet = new TreeSet(); //b
        List<Integer> xMinusY = new ArrayList();//c
        int p = 4;
        List<Integer> xPlusYLimitedByP = new ArrayList();//d
        java.util.Random r = new java.util.Random();
        IntStream.range(0,5).forEach(i -> x.add(r.nextInt(10)));
        IntStream.range(0,7).forEach(i -> y.add(r.nextInt(10)));
        Collections.sort(x);
        Collections.sort(y);
        System.out.println("Sirul x este:"+x);
        System.out.println("Sirul y este:"+y);
        for(Integer i : x){
            xPlusY.add(i);
        }
        for(Integer i : y){
            xPlusY.add(i);
        }
        Collections.sort(xPlusY);
        System.out.println("Sirul xPlusy este:"+xPlusY);
        for(Integer i : x){
            if(x.indexOf(i)!=-1 && y.indexOf(i)!=-1){
                zSet.add(i);
            }
        }
        System.out.println("Sirul zSet este:"+zSet);
        for(Integer i: x){
            if(x.indexOf(i)!=-1 && y.indexOf(i)==-1){
                xMinusY.add(i);
            }
        }
        Collections.sort(xMinusY);
        System.out.println("Sirul xMinusY este:"+xMinusY);
        for(Integer i : x){
            if(i<=p){
                xPlusYLimitedByP.add(i);
            }
        }
        for(Integer i : y){
            if(i<=p){
                xPlusYLimitedByP.add(i);
            }
        }
        Collections.sort(xPlusYLimitedByP);
        System.out.println("Sirul xPlusYLimitedByP este:"+xPlusYLimitedByP);
    }
    public static void problema2() {
        List<Student> students = new ArrayList();

        students.add(new Student("Popescu", "Marian", "225_3"));
        students.add(new Student("Popescu", "Maria", "225_3"));
        students.add(new Student("Popa", "Marian", "225_3"));
        students.add(new Student("Bica", "Irina", "225_3"));
        students.add(new Student("Badea", "Ion", "225_1"));
        students.add(new Student("Cacoveanu", "Andreea", "225_1"));
        students.add(new Student("Onofrei", "Mircea", "225_1"));

        for (Student student : students) {
            java.util.Random r = new java.util.Random();
            for(int i=0;i<5;i++){
                student.addNota(r.nextInt(1,11));
            }
        }
        class ByGradeComparator implements Comparator<Student>{
            @Override
            public int compare(Student o1, Student o2) {
                if(o1.medie() == o2.medie()) {
                    return 0;
                }
                return o1.medie() < o2.medie() ? 1 : -1;
            }
        }
        class ByRestanteComparator implements Comparator<Student>{
            @Override
            public int compare(Student o1, Student o2) {
                if(o1.getnrRest()== o2.getnrRest()) {
                    return 0;
                }
                return o1.medie() > o2.medie() ? 1 : -1;
            }
        }
        class ByNameComparator implements Comparator<Student>{
            @Override
            public int compare(Student o1, Student o2) {
                int c=o1.getGrupa().compareTo(o2.getGrupa());
                if(c==0) {
                    int h=o1.getName().compareTo(o2.getName());
                    if(h==0) {
                        int d=o1.getPrenume().compareTo(o2.getPrenume());
                        if(d<0)
                            return 1;
                        return -1;
                    }
                    return 1;
                }
                return c;
            }
        }
        List<Student> integralisti = new ArrayList();
        List<Student> restantieri = new ArrayList();
        for (Student student : students) {
            if(student.medie()>=5){
                integralisti.add(student);
            }else{
                restantieri.add(student);
            }
        }
        Collections.sort(integralisti, new ByGradeComparator());
        System.out.println("Integralisti sortati descrescator:"+integralisti);
        Collections.sort(restantieri, new ByRestanteComparator());
        System.out.println("Restantieri sortati crescator:"+restantieri);
        Collections.sort(students, new ByNameComparator());
        System.out.println("Sortati alfabetic:"+students);
    }

}