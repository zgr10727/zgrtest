package org.example.innerclass;

public class InnerClass {
    public static void main(String[] args) { //匿名内部类演示
        //匿名内部类实际是有名字：外部类名$编号.class
        //匿名内部类本质是一个子类，同时会立即构建一个子类对象
        Animal animal=new Animal(){
            @Override
            public void func() {
                System.out.println("Inside InnerClass.func()");
            }
        };
        animal.func();
    }
}
