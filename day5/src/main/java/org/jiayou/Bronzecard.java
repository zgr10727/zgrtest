package org.jiayou;

public class Bronzecard extends Card {
    public Bronzecard() {
        super();
    }
    public Bronzecard(Chezhu cz, double balance) {
        super(cz, balance);
        this.setType("青铜卡");
    }

    @Override
    public String toString() {
        return "Bronzecard{" +
                "id='" + this.getCz().getId() + '\'' +
                ", name='" + this.getCz().getName() + '\'' +
                ", phone='" + this.getCz().getPhone() + '\'' +
                ", balance=" + this.getBalance() +
                ", type='" + this.getType() + '\'' +
                '}';
    }
}
