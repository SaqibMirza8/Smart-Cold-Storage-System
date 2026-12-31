package models;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Withdrawal extends Transaction {
    public Withdrawal(StoredProduce lot, int bags, LocalDate date) {
        super(lot, bags, date);
    }

    @Override
    public double calculateAmount() {
        long days = ChronoUnit.DAYS.between(lot.getStorageDate(), date);
        long lateDays = Math.max(0, days - lot.getSafeDays());
        return lot.calculateRent(bags, date) + lateDays * bags * 1.0; // demo fine
    }
}