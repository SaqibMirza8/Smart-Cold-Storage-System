package models;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class StoredProduce {
    private final String lotId;
    private final String farmerId;
    private final LocalDate storageDate;
    private int bags;

    public StoredProduce(String lotId, String farmerId, int bags, LocalDate storageDate) {
        if (bags <= 0) throw new IllegalArgumentException("Bags must be positive");
        this.lotId = lotId;
        this.farmerId = farmerId;
        this.bags = bags;
        this.storageDate = storageDate;
    }

    public String getLotId() { return lotId; }
    public String getFarmerId() { return farmerId; }
    public LocalDate getStorageDate() { return storageDate; }
    public int getBags() { return bags; }

    public void removeBags(int count) {
        if (count <= 0 || count > bags) throw new IllegalArgumentException("Invalid bag count");
        bags -= count;
    }

    public abstract double getRatePerBagPerDay();
    public abstract int getSafeDays();
    public abstract double getRequiredTemperature();

    public double calculateRent(int count, LocalDate today) {
        long days = Math.max(1, ChronoUnit.DAYS.between(storageDate, today));
        return count * days * getRatePerBagPerDay();
    }
}
