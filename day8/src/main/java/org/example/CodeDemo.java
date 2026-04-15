package org.example;

public class CodeDemo {
    //演示静态代码块
    public static String schoolname;
    public static int[] score = new int[2];
    static{
        //静态代码块属于类，与类一起优先加载，自动执行一次
        //在static代码块中可以完成对类的静态资源的初始化
        schoolname = "华中科技大学";
        score[0] = 1;
        score[1] = 1;
        System.out.println("静态代码块执行");
    }

}
