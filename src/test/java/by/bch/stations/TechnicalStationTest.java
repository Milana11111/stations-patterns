package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TechnicalStationTest {
    @Test
    void technical() {
        Station station = StationFactory.create(StationType.TECHNICAL, "Гомель-Технический");
        assertEquals("Гомель-Технический: техническая станция, ремонт и осмотр составов",
                new StationDescriber().describe(station));
    }
}