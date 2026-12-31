package models;
import java.time.LocalDate;

public class Deposit extends Transaction {
    public Deposit(StoredProduce lot, int bags, LocalDate date) {
        super(lot, bags, date);
    }

    @Override public double calculateAmount() {
        return 0;
    }
}