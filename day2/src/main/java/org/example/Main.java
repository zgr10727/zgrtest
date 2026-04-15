package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        /*
        String code=getCode(6);
        System.out.println(code);
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        String code2=getCode(a);
        System.out.println(code2);
        long b=sc.nextLong();
        String code3=getCode((int)b); //将范围大的变量赋值给范围小的变量要进行强制类型转换*/
        Calculator c=new Calculator();
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        char op=sc.next().charAt(0);
        switch(op)
        {
            case '+':
                System.out.println(c.add(a,b));
                break;
            case '-':
                System.out.println(c.sub(a,b));
                break;
            case '*':
                System.out.println(c.mul(a,b));
                break;
            case '/':
                System.out.println(c.div(a,b));
                break;
            default:
                System.out.println("输入错误");
        }
        sc.close();
        Verifier v=new Verifier();
        String code=v.generateCode(10);
        System.out.println(code);

    }

    public static String getCode(int len)
    {
        String code="";
        for(int i=0;i<len;i++)
        {
            code += (int)(Math.random()*10); //Math.random()生成一个0到1之间的浮点数，通过强制类型转换为int 字符串会自动拼接整数
        }
        return code;
    }
}