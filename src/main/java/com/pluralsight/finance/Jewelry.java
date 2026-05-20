package com.pluralsight.finance;

public class Jewelry extends FixedAsset {
    private double karat;

    public Jewelry(double karat) {
        super("Jewelry", karat * 100.0);
        this.karat = karat;
    }

    public double getKarat() {
        return karat;
    }

    public void setKarat(double karat) {
        this.karat = karat;
        setMarketValue(karat * 100.0);
    }

    @Override
    public double getValue() {
        return getMarketValue();
    }
}
