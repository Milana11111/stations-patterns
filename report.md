\# Лабораторная работа №5. Шаблоны проектирования на готовом коде



\*\*Вариант:\*\* 20 (соответствует варианту 2)

\*\*Студент:\*\* Хамицевич Джульетта



\---



\## 1. Поиск шаблонов проектирования



\### 1.1. Singleton (Одиночка)



\*\*Класс:\*\* `Config`



\*\*Фрагмент кода:\*\*

```java

private static Config instance;

private Config() { ... }

public static Config getInstance() {

&#x20;   if (instance == null) instance = new Config();

&#x20;   return instance;

}



Признак: закрытый (private) конструктор и статический метод getInstance(), возвращающий единственный экземпляр класса.



Зачем нужен: общие настройки программы должны быть одни на всё приложение, чтобы не создавать дубли и не рассинхронизировать состояние.



1.2. Factory (Фабрика)

Класс: StationFactory



Фрагмент кода:



java

public static Station create(StationType type, String name) {

&#x20;   switch (type) {

&#x20;       case PASSENGER: return new Station(name, type, 4);

&#x20;       case FREIGHT:   return new Station(name, type, 8);

&#x20;       case SORTING:   return new Station(name, type, 20);

&#x20;       case TECHNICAL: return new Station(name, type, 6);

&#x20;       default: throw new IllegalArgumentException("Неизвестный тип: " + type);

&#x20;   }

}

Признак: метод create(...), который по параметру выбирает, какой объект построить.



Зачем нужен: вызывающий код не знает конкретных классов станций и их параметров — детали создания скрыты.



1.3. Observer (Наблюдатель)

Классы: StationRegistry (издатель), StationListener (подписчик)



Фрагмент кода:



java

public void subscribe(StationListener listener) { listeners.add(listener); }

public void addStation(Station station) {

&#x20;   stations.add(station);

&#x20;   for (StationListener l : listeners) l.onStationAdded(station);

}

Признак: список подписчиков, метод subscribe(), цикл оповещения всех подписчиков.



Зачем нужен: при изменении реестра автоматически уведомляются все подписчики, не завязываясь друг на друга.



1.4. Strategy (Стратегия)

Классы: TariffStrategy (интерфейс), StandardTariff, DiscountTariff (реализации)



Фрагмент кода:



java

public interface TariffStrategy {

&#x20;   double calculate(Station station, int wagons);

}

Признак: интерфейс с одним методом и несколько его реализаций.



Зачем нужен: способ расчёта тарифа можно подменять, не меняя вызывающий код.

