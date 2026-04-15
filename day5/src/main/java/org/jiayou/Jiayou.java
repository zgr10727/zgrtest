package org.jiayou;

import java.util.Scanner;

public class Jiayou { //主程序
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入办卡人数：");
        int n=sc.nextInt();
        Card[] cards=setCards(n); //调用本类中的静态方法
        CardOperator.printCards(cards);
        System.out.println("请输入操作次数：");
        int cnt=sc.nextInt();
        consumeCards(cnt,cards);
        CardOperator.printCards(cards);
    }

    /**
     * 办卡
     * @param n 办卡人数
     * @return 卡片数组
     */
    public static Card[] setCards(int n)
    {
        Scanner sc = new Scanner(System.in);
        Card[] cards=new Card[n];
        for(int i=0;i<n;i++) { //对每个办卡人进行处理
            System.out.println("请输入办卡人姓名：");
            String name = sc.next();
            System.out.println("请输入办卡人车牌号：");
            String id = sc.next();
            System.out.println("请输入办卡人电话号：");
            String phone = sc.next();
            Chezhu cz=new Chezhu(name,id,phone);
            System.out.println("请输入办卡额度：");
            double balance = sc.nextDouble();
            if (balance < 0) {
                System.out.println("输入的额度有误，请重新输入");
            } else if (balance > 0 && balance < 2000) { //创建青铜卡
                Bronzecard b = new Bronzecard(cz, balance);
                cards[i] = b;
            } else if (balance >= 2000 && balance < 5000) { //创建白银卡
                Silvercard s = new Silvercard(cz, balance);
                cards[i] = s;
            } else { //创建黄金卡
                Goldcard g = new Goldcard(cz, balance);
                cards[i] = g;
            }
        }
        return cards;
    }

    /**
     * 消费
     * @param cnt 操作次数
     * @param cards 卡片数组
     */
    public static void consumeCards(int cnt, Card[] cards)
    {
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<cnt;i++){ //循环操作次数,对每个操作进行处理
            System.out.println("请输入车牌号：");
            String id=sc.next();
            Card c=CardOperator.findCardById(id,cards);
            while(c==null)
            {
                System.out.println("未找到该卡，请重新输入");
                id=sc.next();
                c=CardOperator.findCardById(id,cards);
            }
            System.out.println("请输入操作类型（充卡，消费）：");
            String type=sc.next();
            if(type.equals("充卡")){
                System.out.println("请输入充卡金额：");
                double price=sc.nextDouble();
                CardOperator.addMoney(c, price); //充卡
            }
            else{
                System.out.println("请输入消费金额：");
                double price=sc.nextDouble();
                while(!CardOperator.pay(c,price)) //消费，直到支付成功
                {
                    System.out.println("余额不足，请重新输入");
                    price=sc.nextDouble();
                }
            }
        }
    }

    // 定义一个record类，代替Lombok的@Data注解
    public record Point(int x,int y) { //record类,自动生成final成员变量、构造方法、getter方法、toString方法、equals方法、hashCode方法
        public static Point of(){ //定义静态工厂方法
            return new Point(0,0);
        }
        public static Point of(int x,int y){
            return new Point(x,y);
        }
        public void print(){ //实例方法
            System.out.println(this.x+" "+this.y);
        }
    }
}
