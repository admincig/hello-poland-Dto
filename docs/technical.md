# hp-dto — dokumentacja techniczna

Stan lokalnych źródeł: **2.11.2026**. Moduł jest biblioteką JAR, bez własnego procesu, portu, bazy i endpointów HTTP.

## Referencje

- [Publiczne pola i deklaracje typów](dto-reference.md).
- [Zasady utrzymania kontraktów](contracts.md).
- [POM](../pom.xml) i [changelog](../CHANGELOG.md).

## Struktura

Kod znajduje się w `src/main/java/pl/hellopoland/dto` oraz podpakiecie `booking`. Główne rodziny typów to dane katalogowe, lokalizacje, użytkownicy/partnerzy, słowniki biletowe, definicje i pule oraz obiekty rezerwacji.

DTO to struktury wymieniane między aplikacjami Java i serializowane przez odbiorców. Biblioteka nie definiuje samodzielnie finalnej konfiguracji JSON-B, autoryzacji ani reguł transakcji. Wartości `null`, brak pola i wartość domyślna mogą być różnie obsługiwane przez serwis i mapper odbiorcy.

Wykaz publicznych pól jest generowany z deklaracji Java. Nie rozwija dziedziczenia ani metod getter/setter. Przy ustalaniu pełnego kontraktu trzeba otworzyć również klasę bazową i konfigurację serializera w backendzie.

## Artefakt i zależności

Współrzędne POM: `pl.hellopoland:hellopoland-dto:1.3.20`, pakowanie `jar`. Deklarowany `source/target` to `1.8`; bezpośrednia zależność to `jakarta.validation:jakarta.validation-api:3.1.0`. Sam poziom bytecode DTO nie rozstrzyga minimalnego runtime całego grafu zależności. Odbiorcy HP/HT są budowani dla Javy 21.

POM zawiera konfigurację dołączania źródeł i `distributionManagement`. Dane uwierzytelniające Maven pozostają w konfiguracji narzędzia, nie w dokumentacji ani przykładzie XML.

## Budowanie i publikacja

Z katalogu `hp-dto`, z przygotowanym JDK/Maven i dostępem do zależności:

```sh
mvn clean package
mvn install
```

Wynik pierwszego kroku: `target/hellopoland-dto-1.3.20.jar`. Drugi udostępnia artefakt w lokalnym repozytorium Maven. Publikacja zdalna wymaga osobnej, uzgodnionej operacji; nie wynika z commitu ani lokalnego install.

Przed budowaniem odbiorcy sprawdzamy konkretną wersję zadeklarowaną w jego POM. Lokalnie HP wskazuje 1.3.20. Oznaczenie E2G nie wymaga zmiany wersji DTO w HT ani wdrażania HT.

## E2G — kontrakt od 1.3.20

`SightEventDTO.googleExportEnabled` jest opcjonalnym `Boolean`, oznaczającym wybór oferty do procesu eksportu Google. Backend HP zapisuje jawne `true`/`false`; brak pola lub `null` przy aktualizacji zachowuje dotychczasowe ustawienie. Nowa oferta ma domyślnie `false`. Odpowiedź API HP zawiera zapisaną wartość.

Flaga jest informacyjna, niezależna od publikacji, sezonowości i sprzedaży. Nie jest potwierdzeniem wysyłki do Google. HP pomija ją przy serializacji żądań do HT; biblioteka DTO sama nie narzuca tej polityki wszystkim odbiorcom.

2.11.2026 wykonano `mvn -o install` na JDK 21: sukces. POM, JAR i JAR źródeł `1.3.20` zapisano w `C:\Users\piotr\.m2\repository\pl\hellopoland\hellopoland-dto\1.3.20`. Nie publikowano biblioteki zdalnie.

## Zmiana kontraktu i kontrola

| Zmiana | Kontrola techniczna |
| --- | --- |
| Dodane pole | Mapper odpowiedzi, deserializacja wejścia, domyślna wartość i starszy klient |
| Zmieniony typ | Zakres wartości, format JSON, kompilacja odbiorców i migracja danych |
| Zmieniona nazwa | Zgodność nazw JSON i obsługa dotychczasowego payloadu |
| Enum | Obsługa nowej wartości po obu stronach i w UI |
| Kolekcja / dziedziczenie | Pełna struktura odpowiedzi, pola bazowe i nullability |

Nie znaleziono `src/test` modułu. Praktycznym sprawdzeniem jest build biblioteki i odpowiednie testy w odbiorcach. Dla E2G sprawdzono tworzenie i edycję oferty, wartości domyślne, starszego klienta i pomijanie wartości flagi na wejściu klienta HT w testach backendu HP; nie jest to odbiór integracji na środowisku.
