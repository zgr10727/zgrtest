package org.jiayou;

public class Goldcard extends Card {
    private int ticket;

    public Goldcard() {
        super();
    }

    public Goldcard(Chezhu cz, double balance) {
        super(cz, balance);
        this.setType("黄金卡");
    }

    public int getTicket() {
        return ticket;
    }

    public void setTicket(int ticket) {
        this.ticket = ticket;
    }

    @Override
    public String toString() {
        return "Goldcard{" +
                "ticket='" + ticket + '\'' +
                ", id='" + this.getCz().getId() + '\'' +
                ", name='" + this.getCz().getName() + '\'' +
                ", phone='" + this.getCz().getPhone() + '\'' +
                ", balance=" + this.getBalance() +
                ", type='" + this.getType() + '\'' +
                '}';
    }
}
