package org.example;

public class Calculate {
    public Calculate(){}
    public int add(int a, int b) {
        return a+b;
    }

    public int sub(int a, int b) {
        return a-b;
    }

    public int mul(int a, int b) {
        return a*b;
    }

    public int div(int a, int b) {
        if(b==0)
        {
            System.out.println("Division by zero");
            return -1;
        }
        return a/b;
    }
}
