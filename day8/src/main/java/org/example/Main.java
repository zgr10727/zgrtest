package org.example;
import  java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        CodeDemo2[] cd2 = new CodeDemo2[3];
        for (int i=0; i<cd2.length; i++){
            cd2[i] = new CodeDemo2(); //每次实例化一个对象，都会执行实例代码块一次
        }
        CodeDemo[] cd = new CodeDemo[3];
        for(int i=0; i<cd.length; i++){
            cd[i] = new CodeDemo(); //类中的静态代码块只会执行一次
        }
        System.out.println("主方法执行");
    }
}