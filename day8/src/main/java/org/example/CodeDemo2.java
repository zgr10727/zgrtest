package org.example;

public class CodeDemo2 {
    //演示实例代码块
    private int score;
    private String name;
    //实例代码块，无static修饰，属于对象，每次创建对象时都会优先执行一次
    {
        score = 20;
        name = "zgr";
        System.out.println("实例代码块执行");
    }

}
