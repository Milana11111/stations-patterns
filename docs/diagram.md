# Диаграммы классов

## Singleton

```mermaid
classDiagram
class Config {
-static Config instance
-Config()
+static getInstance() Config
}
note for Config "Singleton: единственный экземпляр"
```

## Observer

```mermaid
classDiagram
class StationRegistry {
-List~Station~ stations
-List~StationListener~ listeners
+subscribe(StationListener l)
+addStation(Station s)
}
class StationListener {
<<interface>>
+onStationAdded(Station s)
}
StationRegistry o-- StationListener : "Издатель → Подписчик"
```
