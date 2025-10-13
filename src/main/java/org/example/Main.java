package org.example;

import java.util.*;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        problema1();
    }
    public static void problema1()
    {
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
}