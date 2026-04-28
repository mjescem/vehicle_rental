package com.example.samplesp.config.pricing;

public class FlatRatePricingEngine implements PricingEngine {

    private static final long DAILY_RATE = 100L;

    @Override
    public long calculatePrice(String vehicleType, int days) {
        return DAILY_RATE * days;
    }
}
