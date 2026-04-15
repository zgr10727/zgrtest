package org.polymorphsm;

//测试多态特性
public class Test {
    public static void main(String[] args) {
        People p1 = new People();
        p1.func(); //调用的是People类的方法

        People t1 = new Teacher();
        t1.func(); //调用的是Teacher类的方法
        //t1.skill(); //编译错误，不能调用Teacher类的特有方法
        //注意：多态下不能调用子类的特有方法
        ((Teacher)t1).skill(); //使用强制类型转换，将t1转换为Teacher类型，然后调用skill方法

        test(p1); //实参是People类对象，调用的是People类的方法
        test(t1); //实参是Teacher类对象，调用的是Teacher类的方法

        System.out.println(t1); //输出对象时，看右边，调用的是Teacher类的toString方法

    }

    public static void test(People p) //形参用People类，实参可以是People类或其子类对象（多态）
    {
        //方法中使用instanceof关键字，判断传递进来的参数是父类对象还是他的其中一个子类对象 （常用）
        if(p instanceof Teacher) { //使用instanceof关键字，判断t1是否是Teacher类对象
            ((Teacher)p).skill(); //使用强制类型转换，调用特有方法
        }
        else if(p instanceof Student) {
            ((Student)p).study(); //使用强制类型转换，调用特有方法
        }
        else
        {
            p.func();
        }
    }

}
