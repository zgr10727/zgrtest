package org.example;

public class Movie {
    private String name;
    private double price;
    private int id;
    private static int count=0;

    public Movie(){
        count++;
    }

    public Movie(String name, double price, int id){
        this.name = name;
        this.price = price;
        this.id = id;
        count++;
    }

    public String getName()
    {
        return this.name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public double getPrice()
    {
        return this.price;
    }

    public void setPrice(double price)
    {
        this.price = price;
    }

    public int getId()
    {
        return this.id;
    }

    public void setId(int id)
    {
        this.id = id;
    }
}
