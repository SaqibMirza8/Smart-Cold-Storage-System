package models;

import java.time.LocalDate;

public class Potato extends StoredProduce {
    public Potato(String lotId, String farmerId, int bags, LocalDate storageDate) {
        super(lotId, farmerId, bags, storageDate);
    }

    @Override public double getRatePerBagPerDay() { return 2.0; }
    @Override public int getSafeDays() { return 240; }
    @Override public double getRequiredTemperature() { return 4.0; }
}