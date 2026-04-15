package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] a1=new int[3];
        int[] a2=new int[3];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<3;i++)
        {
            a1[i]=sc.nextInt();
            a2[i]=sc.nextInt();
        }
        Student s1=new Student("zgr",19,a1);
        Student s2=new Student("zr",20,a2);
        StudentOperator so=new StudentOperator();
        double av1=so.getAverageScore(s1);
        double av2=so.getAverageScore(s2);
        System.out.println("Average score:"+av1);
        System.out.println("Average score:"+av2);
    }
}