package org.jiayou;

public final class CardOperator { //工具类, 其中所有方法都是静态的, 使用final防止继承
    private CardOperator() {// 私有构造方法, 防止实例化

    }
    // 工具类中所有方法都是静态的
    public static void addMoney(Card card, double amount) //多态，card可以是Card的任何子类对象
    {
        card.setBalance(card.getBalance() + amount);
    }

    public static Boolean pay(Card card, double amount) //多态，card可以是Card的任何子类对象
    {
        if(card instanceof Goldcard)
        {
            if(card.getBalance() >= amount*0.8) {
                card.setBalance(card.getBalance() - amount * 0.8); //黄金卡8折
                if(amount*0.8>200)
                {
                    System.out.println("黄金卡单次消费金额超过200元，提供免费洗车票");
                    ((Goldcard)card).setTicket(((Goldcard)card).getTicket() + 1); //此时card对象是Goldcard类型
                }
                return true;
            }
            else {
                return false;
            }
        }
        else if (card instanceof Silvercard)
        {
            if(card.getBalance() >= amount*0.9) {
                card.setBalance(card.getBalance() - amount * 0.9); //白银卡9折
                return true;
            }
            else {
                return false;
            }
        }
        else {
            if(card.getBalance() >= amount) {
                card.setBalance(card.getBalance() - amount); //青铜卡100%
                return true;
            }
            else {
                return false;
            }
        }
    }

    public static Card findCardById(String id, Card[] cards) {
        for (Card card : cards) {
            if (card.getCz().getId().equals(id)) {
                return card;
            }
        }
        return null;
    }

    public static Card findCardByName(String name, Card[] cards) {
        for (Card card : cards) {
            if (card.getCz().getName().equals(name)) {
                return card;
            }
        }
        return null;
    }

    public static void printCards(Card[] cards) {
        for(Card card : cards)
        {
            System.out.println(card);
        }
    }
}
