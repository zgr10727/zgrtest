package org.example;

public class OperatorB implements StudentOperator {
    private Student[] s;
    public OperatorB(Student[] s) {
        this.s = s;
    }

    public void print()
    {
        for(Student s:s){
            System.out.println(s.getName());
        }
    }

    public void printAvg(){
        int sum=0;
        int cnt=0;
        for(Student s:s){
            sum+=s.getScore();
            cnt++;
        }
        System.out.println((double)sum/(double)cnt);
    }
}
