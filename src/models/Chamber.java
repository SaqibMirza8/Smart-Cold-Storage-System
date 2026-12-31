package models;

import java.util.ArrayList;
import java.util.List;

public class Chamber {
    private final String chamberId;
    private final double temperature;
    private final int capacity;
    private final List<StoredProduce> lots = new ArrayList<>();

    public Chamber(String chamberId, double temperature, int capacity) {
        this.chamberId = chamberId;
        this.temperature = temperature;
        this.capacity = capacity;
    }

    public String getChamberId() { return chamberId; }
    public double getTemperature() { return temperature; }
    public List<StoredProduce> getLots() { return new ArrayList<>(lots); }

    public int getAvailableSpace() {
        int used = 0;
        for (StoredProduce lot : lots) used += lot.getBags();
        return capacity - used;
    }

    public boolean addLot(StoredProduce lot) {
        if (lot.getRequiredTemperature() != temperature || lot.getBags() > getAvailableSpace()) return false;
        lots.add(lot);
        return true;
    }
}