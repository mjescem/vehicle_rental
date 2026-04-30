package com.example.samplesp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles({"test", "dev"})
@Transactional
public abstract class SampleSpApplicationIntegrationTests {

    @Test
    @DisplayName("Smoke test: Spring context should load successfully")
    void contextLoads() {
    }

}
