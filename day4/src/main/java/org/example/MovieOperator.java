package org.example;

public class MovieOperator {
    private Movie[] movie;
    public MovieOperator(Movie[] movie) {
        this.movie = movie;
    }

    public void showMovieInfo() {
        for(Movie m:movie) {
            System.out.println("名称:" + m.getName() + " " + "价格:" + m.getPrice());
        }
    }

    public void getMovieByID(int id) {
        for(Movie m:movie)
        {
            if(m.getId() == id)
            {
                System.out.println("名称:" + m.getName() + " " + "价格:" + m.getPrice()); //找到了电影输出这句话
                return; //找到了就直接返回
            }
        }
        System.out.println("没有找到该电影"); //没找到就输出这句话
    }
}
