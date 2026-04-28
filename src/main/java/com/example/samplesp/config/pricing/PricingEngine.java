package com.example.samplesp.config.pricing;

public interface PricingEngine {

    long calculatePrice(String vehicleType, int days);
}
