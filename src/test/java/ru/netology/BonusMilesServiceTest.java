package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BonusMilesServiceTest {

    @Test
    public void testCalculateWithPrice10000() {
        BonusMilesService service = new BonusMilesService();

        int actualMiles = service.calculate(10_000);
        int expectedMiles = 500;

        assertEquals(expectedMiles, actualMiles);
    }

    @Test
    public void testCalculateWithPrice13676() {
        BonusMilesService service = new BonusMilesService();

        int actualMiles = service.calculate(13676);
        int expectedMiles = 683;

        assertEquals(expectedMiles, actualMiles);
    }

    @Test
    public void testCalculateWithCheapTicket() {
        BonusMilesService service = new BonusMilesService();

        int actualMiles = service.calculate(19);
        int expectedMiles = 0;

        assertEquals(expectedMiles, actualMiles);
    }
}