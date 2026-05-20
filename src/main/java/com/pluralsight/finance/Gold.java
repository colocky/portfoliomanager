package com.pluralsight.finance;

public class Gold extends FixedAsset {
    private double weight;

    public Gold(double weight) {
        super("Gold", weight * 50.0);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
        setMarketValue(weight * 50.0);
    }

    @Override
    public double getValue() {
        return getMarketValue();
    }
}
