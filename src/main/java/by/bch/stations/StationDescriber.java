package by.bch.stations;

import java.util.EnumMap;
import java.util.Map;

/** Выдаёт короткое описание станции. */
public class StationDescriber {

    private final Map<StationType, String> descriptions = new EnumMap<>(StationType.class);

    public StationDescriber() {
        descriptions.put(StationType.PASSENGER, "пассажирская станция, посадка и высадка");
        descriptions.put(StationType.FREIGHT, "грузовая станция, погрузка и выгрузка");
        descriptions.put(StationType.SORTING, "сортировочная станция, формирование составов");
        descriptions.put(StationType.TECHNICAL, "техническая станция, ремонт и осмотр составов");
    }

    public String describe(Station station) {
        String desc = descriptions.get(station.getType());
        if (desc == null) {
            throw new IllegalArgumentException("Неизвестный тип");
        }
        return station.getName() + ": " + desc;
    }
}