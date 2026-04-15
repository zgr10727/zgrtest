package org.example;

public class Student {
    private String name;
    private int age;
    private int[] scores;
    private static int test;

    public Student(String name, int age, int[] scores) {
        this.name = name;
        this.age = age;
        this.scores = scores;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int[] getScores() {
        return scores;
    }



}
