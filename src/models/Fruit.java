package models;

import java.time.LocalDate;

public class Fruit extends StoredProduce {
    public Fruit(String lotId, String farmerId, int bags, LocalDate storageDate) {
        super(lotId, farmerId, bags, storageDate);
    }

    @Override public double getRatePerBagPerDay() { return 4.0; }
    @Override public int getSafeDays() { return 90; }
    @Override public double getRequiredTemperature() { return 2.0; }
}