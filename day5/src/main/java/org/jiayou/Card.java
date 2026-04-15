package org.jiayou;

import lombok.Data;

@Data
public class Card {
    private Chezhu cz;
    private double balance;
    private String type;

    public Card() {
    }

    public Card(Chezhu cz, double balance) {
        this.cz = cz;
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Card{" +
                "id='" + this.cz.getId() + '\'' +
                ", name='" + this.cz.getName() + '\'' +
                ", phone='" + this.cz.getPhone() + '\'' +
                ", balance=" + balance +
                ", type='" + type + '\'' +
                '}';
    }
}
