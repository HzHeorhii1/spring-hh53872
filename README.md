# Person Management App

Aplikacja Angular do zarządzania danymi osobowymi z wykorzystaniem LocalStorage.

## Funkcjonalności

- Dodawanie nowych osób z danymi osobowymi (imię, nazwisko, wiek, adres)
- Wyświetlanie listy wszystkich zapisanych osób
- Przeglądanie szczegółów wybranej osoby
- Usuwanie osób z listy
- Przechowywanie danych w LocalStorage przeglądarki

## Struktura projektu

- `ListComponent` - wyświetla listę wszystkich osób
- `DetailsComponent` - wyświetla szczegóły wybranej osoby
- `AddPersonComponent` - formularz dodawania nowej osoby
- `NotFoundComponent` - strona błędu 404
- `PersonService` - serwis zarządzający danymi w LocalStorage

## Instalacja i uruchomienie

1. Zainstaluj zależności:
```bash
npm install
```

2. Uruchom serwer deweloperski:
```bash
npm start
```

3. Otwórz przeglądarkę i przejdź do `http://localhost:4200`

## Routing

- `/` - lista osób
- `/add` - dodawanie nowej osoby
- `/details/:id` - szczegóły osoby o podanym ID
- `/**` - strona 404 dla nieistniejących ścieżek

