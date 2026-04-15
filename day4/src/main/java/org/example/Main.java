package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int num;
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        Movie[] movie=new Movie[num];
        for(int i=0;i<num;i++)
        {
            String name=sc.next();
            double price=sc.nextDouble();
            int id=sc.nextInt();
            //赋值并创建对象
            movie[i]= new Movie(name,price,id);
        }
        MovieOperator mo=new MovieOperator(movie);
        mo.showMovieInfo(); //alt+enter 快速创建方法
        int id=sc.nextInt();
        mo.getMovieByID(id);
    }
}