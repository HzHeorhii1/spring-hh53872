# Spring Data REST Weather Service

Projekt demonstruje użycie Spring Data JPA i Spring Data REST do udostępniania danych pogodowych.

## Uruchomienie

```bash
mvn spring-boot:run
```

Aplikacja nasłuchuje na `http://localhost:8080`, a zasoby REST są dostępne pod `http://localhost:8080/api`.

## Kluczowe elementy

- Encje `Location` i `WeatherData` tworzą relację dwukierunkową 1:N.
- Repozytoria `LocationRepository` i `WeatherDataRepository` rozszerzają `JpaRepository`, korzystają z query methods oraz są oznaczone `@RepositoryRestResource`, aby Spring Data REST wystawiło operacje CRUD bez pisania dodatkowego kodu kontrolerów.
- Konfiguracja połączenia z bazą H2 znajduje się w `src/main/resources/application.properties`.
- Plik `data.sql` ładuje przykładowe rekordy, dzięki czemu można od razu testować API.

## Przykładowe zapytania

```bash
# Lista lokalizacji (GET)
curl http://localhost:8080/api/locations

# Stronicowane wyszukiwanie lokalizacji wg kraju (GET)
curl "http://localhost:8080/api/locations/search/byCountry?country=PL&page=0&size=5"

# Lokalizacja wg miasta (GET)
curl "http://localhost:8080/api/locations/search/byCity?city=Warsaw"

# Dane pogodowe od określonej daty dla konkretnej lokalizacji (GET)
curl "http://localhost:8080/api/weather/search/since?date=2024-11-01&location=http://localhost:8080/api/locations/1"

# Dodanie lokalizacji (POST)
curl -X POST http://localhost:8080/api/locations \
     -H "Content-Type: application/json" \
     -d '{"city":"Gdansk","countryCode":"PL","displayName":"Gdańsk, Poland","timeZone":"Europe/Warsaw"}'

# Aktualizacja danych pogodowych (PUT)
curl -X PUT http://localhost:8080/api/weather/100 \
     -H "Content-Type: application/json" \
     -d '{"observationDate":"2024-11-10","temperatureC":5.1,"humidityPercent":90,"summary":"Frosty dawn","location":"/api/locations/1"}'
```

Analogicznie można wykonywać wywołania `PATCH` i `DELETE`, aby zweryfikować pełen zakres operacji CRUD wymaganych w zadaniu.

