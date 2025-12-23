package org.example;

public class NewCalculate extends Calculate{
    private String name;
    private double a;
    private double b;

    //构造函数
    public NewCalculate(){}
    //带参数的构造函数
    public NewCalculate(String name, double a, double b){
        this.name=name;
        this.a=a;
        this.b=b;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getA() {
        return a;
    }
    public void setA(double a) {
        this.a = a;
    }
    public double getB() {
        return b;
    }
    public void setB(double b) {
        this.b = b;
    }

    @Override
    public int add(int a, int b) {
        System.out.println("newadd");
        return a+b;
    }

    @Override
    public int sub(int a, int b) {
        System.out.println("newsub");
        return a-b;
    }
}
