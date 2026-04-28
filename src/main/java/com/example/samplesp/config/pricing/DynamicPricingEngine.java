package com.example.samplesp.config.pricing;

import java.util.Map;

public class DynamicPricingEngine implements PricingEngine{

    private static final Map<String, Long> BASE_RATES = Map.of(
            "hover-bike",  80L,
            "sky-pod",    150L,
            "levitator",  200L
    );

    private static final long DEFAULT_RATE   = 120L;
    private static final double SURGE_FACTOR = 1.35;

    @Override
    public long calculatePrice(String vehicleType, int days) {
        long dailyRate = BASE_RATES.getOrDefault(vehicleType, DEFAULT_RATE);
        return Math.round(dailyRate * days * SURGE_FACTOR);
    }
}
