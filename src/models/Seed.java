
package models;

import java.time.LocalDate;

public class Seed extends StoredProduce {
    public Seed(String lotId, String farmerId, int bags, LocalDate storageDate) {
        super(lotId, farmerId, bags, storageDate);
    }

    @Override public double getRatePerBagPerDay() { return 3.0; }
    @Override public int getSafeDays() { return 180; }
    @Override public double getRequiredTemperature() { return 5.0; }
}