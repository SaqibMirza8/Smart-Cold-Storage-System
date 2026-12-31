package models;
import java.time.LocalDate;

public abstract class Transaction {
    protected final StoredProduce lot;
    protected final int bags;
    protected final LocalDate date;

    public Transaction(StoredProduce lot, int bags, LocalDate date) {
        this.lot = lot;
        this.bags = bags;
        this.date = date;
    }

    public abstract double calculateAmount();
}