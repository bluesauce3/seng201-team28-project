package nz.ac.uclive.seng201_project;

import org.junit.jupiter.api.*;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class AdventurerStatsTest {

    @Test
    void shouldReturnFormattedString() {
        AdventurerStats stats = new AdventurerStats();
        stats.name = "NAME";
        stats.stamina = 5.0;
        stats.perception = 5.0;
        stats.strength = 5.0;
        stats.agility = 5.0;
        stats.hiringCost = 10;
        stats.pay = 10;
        assertEquals("NAME: stamina=5.0, perception=5.0, strength=5.0, agility=5.0, hiringCost=10, pay=10",  stats.toString());
    }

}
