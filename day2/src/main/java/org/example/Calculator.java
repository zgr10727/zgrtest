package org.example;

public class Calculator {
    public static double add(double a,double b)
    {
        return a+b;
    }

    public static int add(int a,int b)
    {
        return a+b;
    }

    public static double sub(double a,double b)
    {
        return a-b;
    }

    public static int sub(int a,int b)
    {
        return a-b;
    }

    public static double mul(double a,double b)
    {
        return a*b;
    }

    public static int mul(int a, int b)
    {
        return a*b;
    }

    public static double div(double a,double b)
    {
        if(b==0) return -1;
        return a/b;
    }

    public static int div(int a,int b)
    {
        if(b==0) return -1;
        return a/b;
    }
}
