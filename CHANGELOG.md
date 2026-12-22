# Changelog — Hello Poland DTO

## Unreleased

## 1.3.21 — 2026-12-22

- Dodałem opcjonalne pole tylko do odczytu `SightDTO.logoUrl`. Logo jest wspólne dla wszystkich tłumaczeń obiektu.

## 1.3.20 — 2026-11-02

- Dodano `SightEventDTO.googleExportEnabled` (`Boolean`): informacyjne oznaczenie oferty E2G w HP, bez przesyłania do HT. Brak pola lub `null` przy aktualizacji zachowuje zapisane ustawienie.

## 1.3.19 — 2026-10-31

- Rozszerzono `SightDTO` i `SightEventDTO` o przełącznik `seasonallyClosed`, opcjonalne daty `seasonalClosureFrom` i `seasonalClosureTo` w formacie `yyyy-MM-dd` oraz wyliczany przez backend status `seasonalClosureActive`.
- Nowe pola opisują informacyjne zamknięcie sezonowe atrakcji i ofert; status aktywności uwzględnia czas `Europe/Warsaw`.

Data oznacza zapis zmian w repozytorium, a nie potwierdzenie publikacji biblioteki.
