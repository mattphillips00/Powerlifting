package org.example.constants;

public enum MeasurementUnit {
    KG("Kilogram", 2.20462),
    LB("Pound", 1.0);

    private final String fullName;
    private final double conversionFactor;

    MeasurementUnit(String fullName, double conversionFactor) {
        this.fullName = fullName;
        this.conversionFactor = conversionFactor;
    }

    public String getFullName() {
        return fullName;
    }

    public double getConversionFactor() {
        return conversionFactor;
    }
}

