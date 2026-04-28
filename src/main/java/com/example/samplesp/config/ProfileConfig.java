package com.example.samplesp.config;

import com.example.samplesp.config.pricing.DynamicPricingEngine;
import com.example.samplesp.config.pricing.FlatRatePricingEngine;
import com.example.samplesp.config.pricing.PricingEngine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
public class ProfileConfig {

    @Bean
    @Profile("dev")
    public PricingEngine devPricingEngine() {
        return new FlatRatePricingEngine();
    }

    @Bean
    @Profile("prod")
    @Primary
    public PricingEngine prodPricingEngine() {
        return new DynamicPricingEngine();
    }
}
