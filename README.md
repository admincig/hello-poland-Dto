# HelloPoland DTO

**Dokumentacja techniczna:** [artefakt, struktura i referencja pól DTO](docs/technical.md).

Wspólna biblioteka obiektów wymiany danych Java dla backendów HP i HelloTicket. Nie jest usługą HTTP i nie uruchamia się jej jako aplikacji.

Stan dokumentacji: **31.10.2026**, na podstawie lokalnych źródeł.

## Artefakt i budowanie

Współrzędne z [pom.xml](pom.xml): `pl.hellopoland:hellopoland-dto:1.3.19`, pakowanie `jar`.
POM deklaruje `source/target=1.8`; nie oznacza to, że cały zestaw zależności lub odbiorcy działają na Java 8. Backend HP i HT kompilują obecnie kod dla Javy 21.

Polecenia z katalogu `hp-dto`, przy dostępnym JDK, Maven i dostępie do zależności:

```sh
mvn clean package
mvn install
```

Pierwsze tworzy `target/hellopoland-dto-1.3.19.jar`, drugie dodatkowo instaluje bibliotekę w lokalnym repozytorium Maven. Polecenia opisują procedurę; nie zostały wykonane w ramach przeglądu dokumentacji.

Publikacja do zdalnego Maven odbywa się według `distributionManagement` i wymaga uzgodnionych uprawnień w `settings.xml`. Sam commit lub `mvn install` nie publikuje biblioteki dla innych osób ani CI.

## Dokumentacja

- [Kontrakty i zasady zmian](docs/contracts.md).
- [Historia zmian](CHANGELOG.md).
- [Mapa systemu — GitHub](https://github.com/cig-hellopoland/hellopoland-docs/blob/main/README.md).

## Kiedy zmienić ten moduł

Gdy zmieniają się pola lub typy wspólnego DTO. Reguły biznesowe i autoryzacja należą do backendów. Przy zmianie kontraktu trzeba sprawdzić serializację po obu stronach API i zachowanie starszego klienta.
