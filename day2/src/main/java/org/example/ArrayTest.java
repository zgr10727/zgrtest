package org.example;

public class ArrayTest {
    private static int[][] array;

    public static void main(String[] args)
    {
        start(6);
        shuffle();
        print();
        start(9);
        shuffle();
        print();
    }
    public static void start(int a)
    {
        array = new int[a][a];
        for(int i=0;i<a;i++) {
            for (int j = 0; j < a; j++) {
                array[i][j] = i * a + j;
            }
        }
    }
    public static void shuffle()
    {
        int n=array.length;
        for(int i=0;i<array.length;i++)
        {
            int x1=(int)(Math.random()*n);
            int x2=(int)(Math.random()*n);
            int y1=(int)(Math.random()*n);
            int y2=(int)(Math.random()*n);
            int temp=array[x1][y1];
            array[x1][y1]=array[x2][y2];
            array[x2][y2]=temp;
        }
    }
    public static void print()
    {
        for(int i=0;i<array.length;i++)
        {
            for(int j=0;j<array.length;j++)
            {
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }
    }
}
