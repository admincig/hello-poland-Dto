# Kontrakty DTO

Sprawdzono lokalne źródła 31.10.2026. Dokument opisuje strukturę biblioteki, nie wersję wdrożonych backendów.

## Mapa kodu

| Miejsce | Zawartość |
| --- | --- |
| [Pakiet dto](../src/main/java/pl/hellopoland/dto) | Oferty (`SightEventDTO`), atrakcje (`SightDTO`), partnerzy, użytkownicy, bilety, pule i słowniki |
| [Pakiet booking](../src/main/java/pl/hellopoland/dto/booking) | Obiekty rezerwacji i biletów wymieniane z HelloTicket |
| [POM](../pom.xml) | Wersja artefaktu, poziom kompilacji i repozytoria publikacji |

DTO używają m.in. publicznych pól. Ich nazwy i typy są częścią kontraktu JSON odbiorców. Zmiana klasy bez zmiany endpointu również może zmienić zachowanie API.

## Flaga E2G

Aktualizacja 2.11.2026: od wersji **1.3.20** `SightEventDTO.googleExportEnabled` (`Boolean`) jest informacyjną flagą E2G, przechowywaną wyłącznie w HP. `true` oznacza wybór do zakresu eksportu, `false` wyłączenie; nowa oferta ma domyślnie `false`. Pominięcie pola lub `null` przy aktualizacji zachowuje ustawienie. Flaga jest wspólna dla tłumaczeń, niezależna od sprzedaży i pomijana w żądaniach HP → HT. Nie oznacza wykonania eksportu. [Opis techniczny](technical.md#e2g--kontrakt-od-1320).

## Przykład: zamknięcie sezonowe

[SightDTO](../src/main/java/pl/hellopoland/dto/SightDTO.java) i [SightEventDTO](../src/main/java/pl/hellopoland/dto/SightEventDTO.java) zawierają:

| Pole | Znaczenie |
| --- | --- |
| `seasonallyClosed` | Przełącznik informacyjnego zamknięcia |
| `seasonalClosureFrom` | Opcjonalna data początku, tekst `yyyy-MM-dd` |
| `seasonalClosureTo` | Opcjonalna data końca, tekst `yyyy-MM-dd` |
| `seasonalClosureActive` | Status obliczany przez backend HP |

Biblioteka deklaruje pola. Walidacja dat i obliczenie aktywności w `Europe/Warsaw` znajdują się w backendzie HP. Nie należy samodzielnie wnioskować o blokadzie sprzedaży na podstawie tej flagi.

## Procedura zmiany kontraktu

1. Ustalić, który backend zapisuje pole i który je zwraca; opisać znaczenie `null`, braku pola i wartości domyślnej.
2. Sprawdzić odbiorców w HP, HT i frontendach. Usunięcie pola lub zmiana typu wymaga uzgodnienia migracji; dodanie pola też wymaga sprawdzenia mapperów i serializerów.
3. Zaktualizować DTO, opis kontraktu i changelog. Jeśli zmiana wymaga nowej wersji biblioteki, zmienić ją w POM i jawnie zaktualizować odbiorców.
4. Zbudować i udostępnić artefakt przed budowaniem backendów używających nowej wersji.
5. Sprawdzić odpowiedzi JSON oraz zapis i odczyt danych w testach odbiorców.

## Zależności odbiorców

Po aktualizacji E2G 2.11.2026 POM backendu HP wskazuje DTO **1.3.20**. HT nie wymaga aktualizacji w ramach tej zmiany. Są to informacje o źródłach, nie dowód wersji wdrożonych.

## Ograniczenia weryfikacji

Nie znaleziono katalogu testów `src/test` w tym module. 2.11.2026 zbudowano i zainstalowano `1.3.20` w lokalnym repozytorium Maven. Nie publikowano artefaktu zdalnie. Weryfikacja E2G opiera się na testach backendu HP.

## Logo obiektu od 1.3.21

`SightDTO.logoUrl` zawiera adres PNG albo pozostaje puste. Zmiana zdjęcia i galerii nie modyfikuje logo. Helpdesk zapisuje je osobno przez `PUT /helpdesk/sights/{id}/logo` i usuwa przez `DELETE` pod tym samym adresem.
