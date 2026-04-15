package org.jiayou;

public class Silvercard extends Card {
    public Silvercard() {
        super();
    }
    public Silvercard(Chezhu cz, double balance) {
        super(cz, balance);
        this.setType("白银卡");
    }

    @Override
    public String toString() {
        return "Silvercard{" +
                "id='" + this.getCz().getId() + '\'' +
                ", name='" + this.getCz().getName() + '\'' +
                ", phone='" + this.getCz().getPhone() + '\'' +
                ", balance=" + this.getBalance() +
                ", type='" + this.getType() + '\'' +
                '}';
    }
}
