# Referencja publicznych pól DTO

Inwentaryzacja lokalnych źródeł: **2026-10-31**. Ostatni commit spoza dokumentacji: `9995b4e`; uwzględniono również bieżące pliki robocze.

Plik generowany przez `hellopoland-docs/scripts/build-technical-reference.py`. Opis architektury i ograniczeń: [technical.md](technical.md). Wykaz nie potwierdza wdrożenia ani wykonania testów.

Zestawienie deklaracji w plikach Java. Nie rozstrzyga reguł biznesowych, wymagalności JSON, walidacji na serwerze ani pól odziedziczonych. W plikach z klasami zagnieżdżonymi ich pola również są pokazane; dokładną przynależność ustala źródło. Nazwy pól są częścią kontraktu odbiorców.

## AbstractErrorDTO

[AbstractErrorDTO.java](../src/main/java/pl/hellopoland/dto/AbstractErrorDTO.java)

Deklaracja: `public class AbstractErrorDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `exception` | `String` | [AbstractErrorDTO.java](../src/main/java/pl/hellopoland/dto/AbstractErrorDTO.java#L5) |
| `message` | `String` | [AbstractErrorDTO.java](../src/main/java/pl/hellopoland/dto/AbstractErrorDTO.java#L6) |
| `object` | `Object` | [AbstractErrorDTO.java](../src/main/java/pl/hellopoland/dto/AbstractErrorDTO.java#L7) |
| `code` | `String` | [AbstractErrorDTO.java](../src/main/java/pl/hellopoland/dto/AbstractErrorDTO.java#L8) |

## AgreementDTO

[AgreementDTO.java](../src/main/java/pl/hellopoland/dto/AgreementDTO.java)

Deklaracja: `public class AgreementDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [AgreementDTO.java](../src/main/java/pl/hellopoland/dto/AgreementDTO.java#L4) |
| `linkUrl` | `String` | [AgreementDTO.java](../src/main/java/pl/hellopoland/dto/AgreementDTO.java#L5) |
| `text` | `String` | [AgreementDTO.java](../src/main/java/pl/hellopoland/dto/AgreementDTO.java#L6) |
| `obligatory` | `Boolean` | [AgreementDTO.java](../src/main/java/pl/hellopoland/dto/AgreementDTO.java#L7) |

## ApplicationPropertyDTO

[ApplicationPropertyDTO.java](../src/main/java/pl/hellopoland/dto/ApplicationPropertyDTO.java)

Deklaracja: `public class ApplicationPropertyDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `propertyName` | `String` | [ApplicationPropertyDTO.java](../src/main/java/pl/hellopoland/dto/ApplicationPropertyDTO.java#L5) |
| `propertyValue` | `String` | [ApplicationPropertyDTO.java](../src/main/java/pl/hellopoland/dto/ApplicationPropertyDTO.java#L6) |

## AvailableTicketNumberAssociationDTO

[AvailableTicketNumberAssociationDTO.java](../src/main/java/pl/hellopoland/dto/AvailableTicketNumberAssociationDTO.java)

Deklaracja: `public class AvailableTicketNumberAssociationDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `ticketPoolDefinitions` | `List<TicketPoolDefinitionDTO>` | [AvailableTicketNumberAssociationDTO.java](../src/main/java/pl/hellopoland/dto/AvailableTicketNumberAssociationDTO.java#L6) |
| `ticketPools` | `List<TicketPoolDTO>` | [AvailableTicketNumberAssociationDTO.java](../src/main/java/pl/hellopoland/dto/AvailableTicketNumberAssociationDTO.java#L7) |

## BookingDTO

[BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java)

Deklaracja: `public class BookingDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L12) |
| `date` | `Date` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L14) |
| `customerName` | `String` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L16) |
| `customerEmail` | `String` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L18) |
| `status` | `StatusDTO` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L20) |
| `serialNumber` | `String` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L22) |
| `tickets` | `List<TicketDTO>` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L24) |
| `ticketBookings` | `List<TicketOrderDTO>` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L26) |
| `invoice` | `Boolean` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L28) |
| `buyerNotes` | `String` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L30) |
| `sightEventPdfAttachments` | `Set<FileDescriptorDTO>` | [BookingDTO.java](../src/main/java/pl/hellopoland/dto/booking/BookingDTO.java#L33) |

## TicketDTO

[TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java)

Deklaracja: `public class TicketDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L12) |
| `name` | `String` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L13) |
| `price` | `Integer` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L14) |
| `date` | `Date` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L15) |
| `status` | `StatusDTO` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L16) |
| `serialNumber` | `String` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L17) |
| `qrCode` | `ByteArrayOutputStream` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L18) |
| `ticketDefinitionId` | `Long` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L19) |
| `tickerPoolDefinitionId` | `Long` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L20) |
| `bookingId` | `Long` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L21) |
| `booking` | `BookingDTO` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L22) |
| `wholeDay` | `boolean` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L23) |
| `discount` | `DiscountDTO` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L24) |
| `ticketPoolInfo` | `TicketPoolInfoDTO` | [TicketDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketDTO.java#L25) |

## TicketOrderDTO

[TicketOrderDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketOrderDTO.java)

Deklaracja: `public class TicketOrderDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `ticketDefinitionId` | `Long` | [TicketOrderDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketOrderDTO.java#L8) |
| `ticketPoolDefinitionId` | `Long` | [TicketOrderDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketOrderDTO.java#L10) |
| `numberOfTickets` | `Long` | [TicketOrderDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketOrderDTO.java#L12) |
| `date` | `Date` | [TicketOrderDTO.java](../src/main/java/pl/hellopoland/dto/booking/TicketOrderDTO.java#L14) |

## CategoryDTO

[CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java)

Deklaracja: `public class CategoryDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L7) |
| `label` | `String` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L8) |
| `language` | `String` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L9) |
| `defaultLanguage` | `String` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L10) |
| `iconUrl` | `String` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L11) |
| `backgroundUrl` | `String` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L12) |
| `displayOrder` | `Integer` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L13) |
| `availableLanguageVersions` | `Set<String>` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L14) |
| `assignedItemsCount` | `Integer` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L15) |
| `restricted` | `Boolean` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L16) |
| `recommended` | `Boolean` | [CategoryDTO.java](../src/main/java/pl/hellopoland/dto/CategoryDTO.java#L17) |

## CollectionWrapperDTO

[CollectionWrapperDTO.java](../src/main/java/pl/hellopoland/dto/CollectionWrapperDTO.java)

Deklaracja: `public class CollectionWrapperDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `items` | `Collection<?>` | [CollectionWrapperDTO.java](../src/main/java/pl/hellopoland/dto/CollectionWrapperDTO.java#L7) |

## ContactPersonDTO

[ContactPersonDTO.java](../src/main/java/pl/hellopoland/dto/ContactPersonDTO.java)

Deklaracja: `public class ContactPersonDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `name` | `String` | [ContactPersonDTO.java](../src/main/java/pl/hellopoland/dto/ContactPersonDTO.java#L4) |
| `email` | `String` | [ContactPersonDTO.java](../src/main/java/pl/hellopoland/dto/ContactPersonDTO.java#L5) |
| `phone` | `String` | [ContactPersonDTO.java](../src/main/java/pl/hellopoland/dto/ContactPersonDTO.java#L6) |

## CountryDTO

[CountryDTO.java](../src/main/java/pl/hellopoland/dto/CountryDTO.java)

Deklaracja: `public class CountryDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `symbol` | `String` | [CountryDTO.java](../src/main/java/pl/hellopoland/dto/CountryDTO.java#L5) |
| `label` | `String` | [CountryDTO.java](../src/main/java/pl/hellopoland/dto/CountryDTO.java#L6) |
| `language` | `String` | [CountryDTO.java](../src/main/java/pl/hellopoland/dto/CountryDTO.java#L7) |

## DiscountDTO

[DiscountDTO.java](../src/main/java/pl/hellopoland/dto/DiscountDTO.java)

Deklaracja: `public class DiscountDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `percent` | `Integer` | [DiscountDTO.java](../src/main/java/pl/hellopoland/dto/DiscountDTO.java#L5) |
| `amount` | `Integer` | [DiscountDTO.java](../src/main/java/pl/hellopoland/dto/DiscountDTO.java#L6) |
| `price` | `Integer` | [DiscountDTO.java](../src/main/java/pl/hellopoland/dto/DiscountDTO.java#L7) |
| `value` | `Integer` | [DiscountDTO.java](../src/main/java/pl/hellopoland/dto/DiscountDTO.java#L9) |
| `type` | `DiscountTypeDTO` | [DiscountDTO.java](../src/main/java/pl/hellopoland/dto/DiscountDTO.java#L10) |
| `isCustomCommission` | `Boolean` | [DiscountDTO.java](../src/main/java/pl/hellopoland/dto/DiscountDTO.java#L12) |
| `hplPart` | `Integer` | [DiscountDTO.java](../src/main/java/pl/hellopoland/dto/DiscountDTO.java#L13) |
| `partnerPart` | `Integer` | [DiscountDTO.java](../src/main/java/pl/hellopoland/dto/DiscountDTO.java#L14) |

## DiscountTypeDTO

[DiscountTypeDTO.java](../src/main/java/pl/hellopoland/dto/DiscountTypeDTO.java)

Deklaracja: `public enum DiscountTypeDTO`.

Brak publicznych pól rozpoznanych przez generator; sprawdź enum lub metody w źródle.

## DTOSuperclass

[DTOSuperclass.java](../src/main/java/pl/hellopoland/dto/DTOSuperclass.java)

Deklaracja: `public abstract class DTOSuperclass implements Cloneable`.

Brak publicznych pól rozpoznanych przez generator; sprawdź enum lub metody w źródle.

## EmailSendingReportDTO

[EmailSendingReportDTO.java](../src/main/java/pl/hellopoland/dto/EmailSendingReportDTO.java)

Deklaracja: `public class EmailSendingReportDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `validSentAddresses` | `String[]` | [EmailSendingReportDTO.java](../src/main/java/pl/hellopoland/dto/EmailSendingReportDTO.java#L4) |
| `validUnsentAddresses` | `String[]` | [EmailSendingReportDTO.java](../src/main/java/pl/hellopoland/dto/EmailSendingReportDTO.java#L5) |
| `invalidAddresses` | `String[]` | [EmailSendingReportDTO.java](../src/main/java/pl/hellopoland/dto/EmailSendingReportDTO.java#L6) |

## FileDescriptorDTO

[FileDescriptorDTO.java](../src/main/java/pl/hellopoland/dto/FileDescriptorDTO.java)

Deklaracja: `public class FileDescriptorDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [FileDescriptorDTO.java](../src/main/java/pl/hellopoland/dto/FileDescriptorDTO.java#L6) |
| `path` | `String` | [FileDescriptorDTO.java](../src/main/java/pl/hellopoland/dto/FileDescriptorDTO.java#L7) |
| `downloadUrl` | `String` | [FileDescriptorDTO.java](../src/main/java/pl/hellopoland/dto/FileDescriptorDTO.java#L8) |
| `created` | `LocalDateTime` | [FileDescriptorDTO.java](../src/main/java/pl/hellopoland/dto/FileDescriptorDTO.java#L9) |
| `type` | `String` | [FileDescriptorDTO.java](../src/main/java/pl/hellopoland/dto/FileDescriptorDTO.java#L10) |
| `name` | `String` | [FileDescriptorDTO.java](../src/main/java/pl/hellopoland/dto/FileDescriptorDTO.java#L11) |
| `originalName` | `String` | [FileDescriptorDTO.java](../src/main/java/pl/hellopoland/dto/FileDescriptorDTO.java#L12) |

## FilterDTO

[FilterDTO.java](../src/main/java/pl/hellopoland/dto/FilterDTO.java)

Deklaracja: `public class FilterDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `query` | `String` | [FilterDTO.java](../src/main/java/pl/hellopoland/dto/FilterDTO.java#L9) |
| `fromDate` | `LocalDate` | [FilterDTO.java](../src/main/java/pl/hellopoland/dto/FilterDTO.java#L10) |
| `toDate` | `LocalDate` | [FilterDTO.java](../src/main/java/pl/hellopoland/dto/FilterDTO.java#L11) |
| `city` | `List<String>` | [FilterDTO.java](../src/main/java/pl/hellopoland/dto/FilterDTO.java#L12) |
| `voivodeship` | `List<String>` | [FilterDTO.java](../src/main/java/pl/hellopoland/dto/FilterDTO.java#L13) |
| `prices` | `List<FilterPriceEntryDTO>` | [FilterDTO.java](../src/main/java/pl/hellopoland/dto/FilterDTO.java#L14) |
| `tags` | `List<TagDTO>` | [FilterDTO.java](../src/main/java/pl/hellopoland/dto/FilterDTO.java#L15) |
| `categories` | `List<CategoryDTO>` | [FilterDTO.java](../src/main/java/pl/hellopoland/dto/FilterDTO.java#L16) |

## FilterPriceEntryDTO

[FilterPriceEntryDTO.java](../src/main/java/pl/hellopoland/dto/FilterPriceEntryDTO.java)

Deklaracja: `public class FilterPriceEntryDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `minPrice` | `Integer` | [FilterPriceEntryDTO.java](../src/main/java/pl/hellopoland/dto/FilterPriceEntryDTO.java#L10) |
| `maxPrice` | `Integer` | [FilterPriceEntryDTO.java](../src/main/java/pl/hellopoland/dto/FilterPriceEntryDTO.java#L11) |

## FiltersContainerDTO

[FiltersContainerDTO.java](../src/main/java/pl/hellopoland/dto/FiltersContainerDTO.java)

Deklaracja: `public class FiltersContainerDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `cities` | `List<String>` | [FiltersContainerDTO.java](../src/main/java/pl/hellopoland/dto/FiltersContainerDTO.java#L6) |

## FrequencyDataDTO

[FrequencyDataDTO.java](../src/main/java/pl/hellopoland/dto/FrequencyDataDTO.java)

Deklaracja: `public class FrequencyDataDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `daysOfWeek` | `List<Integer>` | [FrequencyDataDTO.java](../src/main/java/pl/hellopoland/dto/FrequencyDataDTO.java#L8) |
| `daysOfMonth` | `List<Integer>` | [FrequencyDataDTO.java](../src/main/java/pl/hellopoland/dto/FrequencyDataDTO.java#L9) |
| `frequency` | `Integer` | [FrequencyDataDTO.java](../src/main/java/pl/hellopoland/dto/FrequencyDataDTO.java#L10) |
| `frequencyType` | `FrequencyTypeDTO` | [FrequencyDataDTO.java](../src/main/java/pl/hellopoland/dto/FrequencyDataDTO.java#L11) |
| `startDate` | `Date` | [FrequencyDataDTO.java](../src/main/java/pl/hellopoland/dto/FrequencyDataDTO.java#L12) |
| `endDate` | `Date` | [FrequencyDataDTO.java](../src/main/java/pl/hellopoland/dto/FrequencyDataDTO.java#L13) |

## FrequencyTypeDTO

[FrequencyTypeDTO.java](../src/main/java/pl/hellopoland/dto/FrequencyTypeDTO.java)

Deklaracja: `public enum FrequencyTypeDTO`.

Brak publicznych pól rozpoznanych przez generator; sprawdź enum lub metody w źródle.

## ImagedDTO

[ImagedDTO.java](../src/main/java/pl/hellopoland/dto/ImagedDTO.java)

Deklaracja: `public class ImagedDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `images` | `List<ImageDTO>` | [ImagedDTO.java](../src/main/java/pl/hellopoland/dto/ImagedDTO.java#L7) |
| `mainImage` | `ImageDTO` | [ImagedDTO.java](../src/main/java/pl/hellopoland/dto/ImagedDTO.java#L8) |

## ImageDTO

[ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java)

Deklaracja: `public class ImageDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L5) |
| `qvg` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L6) |
| `qvgWebp` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L7) |
| `vga` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L8) |
| `vgaWebp` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L9) |
| `hd` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L10) |
| `hdWebp` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L11) |
| `xga` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L12) |
| `xgaWebp` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L13) |
| `sxga` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L14) |
| `sxgaWebp` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L15) |
| `fhd` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L16) |
| `fhdWebp` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L17) |
| `fourK` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L18) |
| `fourKWebp` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L19) |
| `original` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L20) |
| `originalWebp` | `String` | [ImageDTO.java](../src/main/java/pl/hellopoland/dto/ImageDTO.java#L21) |

## LocationDTO

[LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java)

Deklaracja: `public class LocationDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `latitude` | `Double` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L7) |
| `longitude` | `Double` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L8) |
| `street` | `String` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L9) |
| `zipCode` | `String` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L10) |
| `city` | `String` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L11) |
| `country` | `String` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L12) |
| `directions` | `String` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L15) |
| `commune` | `String` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L17) |
| `county` | `String` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L18) |
| `voivodeship` | `String` | [LocationDTO.java](../src/main/java/pl/hellopoland/dto/LocationDTO.java#L19) |

## MarketPartnerDTO

[MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java)

Deklaracja: `public class MarketPartnerDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L11) |
| `name` | `String` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L12) |
| `categories` | `List<CategoryDTO>` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L13) |
| `mainImage` | `ImageDTO` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L14) |
| `cities` | `List<String>` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L15) |
| `description` | `String` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L18) |
| `location` | `LocationDTO` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L21) |
| `email` | `String` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L22) |
| `phone` | `String` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L23) |
| `sights` | `List<SightDTO>` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L24) |
| `sightEvents` | `List<SightEventDTO>` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L25) |
| `defaultLanguage` | `String` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L26) |
| `availableLanguageVersions` | `Set<String>` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L27) |
| `language` | `String` | [MarketPartnerDTO.java](../src/main/java/pl/hellopoland/dto/MarketPartnerDTO.java#L28) |

## OpeningHoursDTO

[OpeningHoursDTO.java](../src/main/java/pl/hellopoland/dto/OpeningHoursDTO.java)

Deklaracja: `public class OpeningHoursDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `sightEvent` | `SightEventDTO` | [OpeningHoursDTO.java](../src/main/java/pl/hellopoland/dto/OpeningHoursDTO.java#L6) |
| `sight` | `SightDTO` | [OpeningHoursDTO.java](../src/main/java/pl/hellopoland/dto/OpeningHoursDTO.java#L7) |
| `day` | `Integer` | [OpeningHoursDTO.java](../src/main/java/pl/hellopoland/dto/OpeningHoursDTO.java#L8) |
| `openTime` | `LocalTime` | [OpeningHoursDTO.java](../src/main/java/pl/hellopoland/dto/OpeningHoursDTO.java#L9) |
| `closeTime` | `LocalTime` | [OpeningHoursDTO.java](../src/main/java/pl/hellopoland/dto/OpeningHoursDTO.java#L10) |

## P24PassageCartDTO

[P24PassageCartDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartDTO.java)

Deklaracja: `public class P24PassageCartDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `requiresPayment` | `boolean` | [P24PassageCartDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartDTO.java#L4) |
| `orderId` | `Long` | [P24PassageCartDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartDTO.java#L5) |
| `orderHash` | `String` | [P24PassageCartDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartDTO.java#L6) |
| `isSandbox` | `boolean` | [P24PassageCartDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartDTO.java#L7) |
| `transactionParams` | `P24PassageTransactionParamsDTO` | [P24PassageCartDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartDTO.java#L8) |

## P24PassageCartEntryDTO

[P24PassageCartEntryDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartEntryDTO.java)

Deklaracja: `public class P24PassageCartEntryDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `description` | `String` | [P24PassageCartEntryDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartEntryDTO.java#L4) |
| `name` | `String` | [P24PassageCartEntryDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartEntryDTO.java#L5) |
| `number` | `Long` | [P24PassageCartEntryDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartEntryDTO.java#L6) |
| `price` | `Integer` | [P24PassageCartEntryDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartEntryDTO.java#L7) |
| `quantity` | `Integer` | [P24PassageCartEntryDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartEntryDTO.java#L8) |
| `targetAmount` | `Integer` | [P24PassageCartEntryDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartEntryDTO.java#L9) |
| `targetPosId` | `Integer` | [P24PassageCartEntryDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageCartEntryDTO.java#L10) |

## P24PassageTransactionParamsDTO

[P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java)

Deklaracja: `public class P24PassageTransactionParamsDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `address` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L6) |
| `amount` | `Integer` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L7) |
| `city` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L8) |
| `client` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L9) |
| `country` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L10) |
| `currency` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L11) |
| `description` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L12) |
| `email` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L13) |
| `language` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L14) |
| `merchantId` | `Integer` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L15) |
| `phone` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L16) |
| `sessionId` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L17) |
| `sign` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L18) |
| `urlStatus` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L19) |
| `zip` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L20) |
| `encoding` | `String` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L21) |
| `passageCart` | `Collection<P24PassageCartEntryDTO>` | [P24PassageTransactionParamsDTO.java](../src/main/java/pl/hellopoland/dto/P24PassageTransactionParamsDTO.java#L22) |

## PartnerDTO

[PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java)

Deklaracja: `public class PartnerDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L12) |
| `name` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L13) |
| `users` | `List<UserDTO>` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L14) |
| `sightEvents` | `List<SightEventDTO>` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L15) |
| `token` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L16) |
| `email` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L17) |
| `description` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L20) |
| `defaultLanguage` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L21) |
| `availableLanguageVersions` | `Set<String>` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L22) |
| `language` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L23) |
| `p24MerchantId` | `Integer` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L24) |
| `commission` | `BigDecimal` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L25) |
| `password` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L26) |
| `affiliateCode` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L27) |
| `affiliation` | `Boolean` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L28) |
| `location` | `LocationDTO` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L31) |
| `bankAccount` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L32) |
| `mainImage` | `ImageDTO` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L33) |
| `businessType` | `Integer` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L34) |
| `contactPerson` | `ContactPersonDTO` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L35) |
| `correspondenceAddress` | `LocationDTO` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L38) |
| `invoiceEmail` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L39) |
| `krs` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L40) |
| `taxNumber` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L41) |
| `socialNumber` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L42) |
| `phone` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L43) |
| `regon` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L44) |
| `representatives` | `List<PartnerRepresentativeDTO>` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L45) |
| `servicesDescription` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L48) |
| `shopUrl` | `String` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L49) |
| `technicalContact` | `ContactPersonDTO` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L50) |
| `skipP24` | `boolean` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L51) |
| `blocked` | `boolean` | [PartnerDTO.java](../src/main/java/pl/hellopoland/dto/PartnerDTO.java#L52) |

## PartnerRepresentativeDTO

[PartnerRepresentativeDTO.java](../src/main/java/pl/hellopoland/dto/PartnerRepresentativeDTO.java)

Deklaracja: `public class PartnerRepresentativeDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `name` | `String` | [PartnerRepresentativeDTO.java](../src/main/java/pl/hellopoland/dto/PartnerRepresentativeDTO.java#L4) |
| `socialNumber` | `String` | [PartnerRepresentativeDTO.java](../src/main/java/pl/hellopoland/dto/PartnerRepresentativeDTO.java#L5) |

## PushDTO

[PushDTO.java](../src/main/java/pl/hellopoland/dto/PushDTO.java)

Deklaracja: `public class PushDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `secret` | `String` | [PushDTO.java](../src/main/java/pl/hellopoland/dto/PushDTO.java#L7) |
| `sightEvents` | `List<SightEventDTO>` | [PushDTO.java](../src/main/java/pl/hellopoland/dto/PushDTO.java#L8) |

## RoleDTO

[RoleDTO.java](../src/main/java/pl/hellopoland/dto/RoleDTO.java)

Deklaracja: `public enum RoleDTO`.

Brak publicznych pól rozpoznanych przez generator; sprawdź enum lub metody w źródle.

## SalesRowDTO

[SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java)

Deklaracja: `public class SalesRowDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `bookingId` | `Long` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L7) |
| `purchaseDate` | `Date` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L8) |
| `eventDate` | `Date` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L9) |
| `customerName` | `String` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L11) |
| `customerEmail` | `String` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L12) |
| `status` | `String` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L14) |
| `hash` | `String` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L16) |
| `sightEventName` | `String` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L18) |
| `objectName` | `String` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L19) |
| `partnerName` | `String` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L20) |
| `partnerId` | `Long` | [SalesRowDTO.java](../src/main/java/pl/hellopoland/dto/SalesRowDTO.java#L21) |

## SearchResultDTO

[SearchResultDTO.java](../src/main/java/pl/hellopoland/dto/SearchResultDTO.java)

Deklaracja: `public class SearchResultDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `sightEvents` | `List<SightEventDTO>` | [SearchResultDTO.java](../src/main/java/pl/hellopoland/dto/SearchResultDTO.java#L7) |
| `sights` | `List<SightDTO>` | [SearchResultDTO.java](../src/main/java/pl/hellopoland/dto/SearchResultDTO.java#L8) |

## SightDTO

[SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java)

Deklaracja: `public class SightDTO extends ImagedDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L8) |
| `name` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L9) |
| `lead` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L10) |
| `description` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L11) |
| `score` | `Float` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L12) |
| `email` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L13) |
| `phone` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L14) |
| `googlePlaceId` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L15) |
| `generalAdmission` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L16) |
| `location` | `LocationDTO` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L17) |
| `sightEvents` | `List<SightEventDTO>` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L18) |
| `openingHours` | `List<OpeningHoursDTO>` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L19) |
| `agreements` | `List<AgreementDTO>` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L20) |
| `published` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L21) |
| `blocked` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L22) |
| `seasonallyClosed` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L24) |
| `seasonalClosureFrom` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L25) |
| `seasonalClosureTo` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L26) |
| `seasonalClosureActive` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L27) |
| `minPrice` | `Integer` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L28) |
| `minDiscountPrice` | `Integer` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L29) |
| `defaultLanguage` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L30) |
| `availableLanguageVersions` | `Set<String>` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L31) |
| `language` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L32) |
| `categories` | `Set<CategoryDTO>` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L33) |
| `tags` | `Set<TagDTO>` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L34) |
| `similar` | `List<SightDTO>` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L35) |
| `partnerId` | `Long` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L36) |
| `partnerName` | `String` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L37) |
| `favourite` | `boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L38) |
| `animalsAllowed` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L39) |
| `carParkAvailable` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L40) |
| `foodAndDrinkAvailable` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L41) |
| `disabledAccessHearing` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L43) |
| `disabledAccessMovement` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L44) |
| `disabledAccessVision` | `Boolean` | [SightDTO.java](../src/main/java/pl/hellopoland/dto/SightDTO.java#L45) |

## SightEventDTO

[SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java)

Deklaracja: `public class SightEventDTO extends ImagedDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L8) |
| `hptId` | `Long` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L9) |
| `name` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L10) |
| `lead` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L11) |
| `description` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L12) |
| `score` | `Float` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L13) |
| `email` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L14) |
| `phone` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L15) |
| `duration` | `Integer` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L16) |
| `location` | `LocationDTO` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L17) |
| `generalAdmission` | `Boolean` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L18) |
| `minPrice` | `Integer` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L19) |
| `minDiscountPrice` | `Integer` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L20) |
| `ticketPoolDefinitions` | `List<TicketPoolDefinitionDTO>` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L21) |
| `openingHours` | `List<OpeningHoursDTO>` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L22) |
| `agreements` | `List<AgreementDTO>` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L23) |
| `pdfAttachment` | `FileDescriptorDTO` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L24) |
| `published` | `Boolean` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L25) |
| `blocked` | `Boolean` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L26) |
| `googleExportEnabled` | `Boolean` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L28) |
| `seasonallyClosed` | `Boolean` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L30) |
| `seasonalClosureFrom` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L31) |
| `seasonalClosureTo` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L32) |
| `seasonalClosureActive` | `Boolean` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L33) |
| `partnerAffiliateCode` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L34) |
| `defaultLanguage` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L35) |
| `availableLanguageVersions` | `Set<String>` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L36) |
| `language` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L37) |
| `promotion` | `Integer` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L38) |
| `promoted` | `Boolean` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L39) |
| `partnerId` | `Long` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L40) |
| `partnerName` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L41) |
| `sightId` | `Long` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L42) |
| `sightName` | `String` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L43) |
| `categories` | `Set<CategoryDTO>` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L44) |
| `tags` | `Set<TagDTO>` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L45) |
| `similar` | `List<SightEventDTO>` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L46) |
| `favourite` | `boolean` | [SightEventDTO.java](../src/main/java/pl/hellopoland/dto/SightEventDTO.java#L47) |

## SightEventPriceDTO

[SightEventPriceDTO.java](../src/main/java/pl/hellopoland/dto/SightEventPriceDTO.java)

Deklaracja: `public class SightEventPriceDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [SightEventPriceDTO.java](../src/main/java/pl/hellopoland/dto/SightEventPriceDTO.java#L5) |
| `price` | `Integer` | [SightEventPriceDTO.java](../src/main/java/pl/hellopoland/dto/SightEventPriceDTO.java#L6) |
| `discountPrice` | `Integer` | [SightEventPriceDTO.java](../src/main/java/pl/hellopoland/dto/SightEventPriceDTO.java#L7) |

## StatusDTO

[StatusDTO.java](../src/main/java/pl/hellopoland/dto/StatusDTO.java)

Deklaracja: `public enum StatusDTO`.

Brak publicznych pól rozpoznanych przez generator; sprawdź enum lub metody w źródle.

## TagDTO

[TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java)

Deklaracja: `public class TagDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L7) |
| `label` | `String` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L8) |
| `language` | `String` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L9) |
| `defaultLanguage` | `String` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L10) |
| `iconUrl` | `String` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L11) |
| `availableLanguageVersions` | `Set<String>` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L12) |
| `assignedItemsCount` | `Integer` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L13) |
| `restricted` | `Boolean` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L14) |
| `recommended` | `Boolean` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L15) |
| `promotional` | `Boolean` | [TagDTO.java](../src/main/java/pl/hellopoland/dto/TagDTO.java#L16) |

## TicketDefinitionDTO

[TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java)

Deklaracja: `public class TicketDefinitionDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L7) |
| `name` | `String` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L8) |
| `availableTicketsNumber` | `Integer` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L9) |
| `price` | `Integer` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L10) |
| `originalPrice` | `Integer` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L11) |
| `poolId` | `Long` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L12) |
| `sightEventId` | `Long` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L13) |
| `atnaId` | `Long` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L14) |
| `partnerId` | `Long` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L15) |
| `ticketTypeId` | `Long` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L16) |
| `ticketType` | `TicketTypeDTO` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L17) |
| `ticketPools` | `List<Object>` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L19) |
| `discount` | `DiscountDTO` | [TicketDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketDefinitionDTO.java#L21) |

## TicketPoolDefinitionDTO

[TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java)

Deklaracja: `public class TicketPoolDefinitionDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L9) |
| `name` | `String` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L10) |
| `partnerId` | `Long` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L11) |
| `availableTicketsNumber` | `Integer` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L12) |
| `isCyclic` | `Boolean` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L13) |
| `frequencyData` | `FrequencyDataDTO` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L14) |
| `startDate` | `Date` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L15) |
| `endDate` | `Date` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L16) |
| `entryStartDate` | `Date` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L17) |
| `entryEndDate` | `Date` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L18) |
| `sightEventId` | `Long` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L19) |
| `ticketDefinitions` | `List<TicketDefinitionDTO>` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L20) |
| `deleted` | `boolean` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L21) |
| `wholeDay` | `boolean` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L22) |
| `poolType` | `TicketPoolTypeDTO` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L23) |
| `visibleForPartner` | `Boolean` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L24) |
| `visibleOnPortal` | `Boolean` | [TicketPoolDefinitionDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDefinitionDTO.java#L25) |

## TicketPoolDTO

[TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java)

Deklaracja: `public class TicketPoolDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L9) |
| `name` | `String` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L10) |
| `partnerId` | `Long` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L11) |
| `availableTicketsNumber` | `Integer` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L12) |
| `startDate` | `Date` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L13) |
| `endDate` | `Date` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L14) |
| `entryStartDate` | `Date` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L15) |
| `entryEndDate` | `Date` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L16) |
| `tickets` | `List<TicketDTO>` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L17) |
| `boughtTicketNumber` | `Integer` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L18) |
| `totalTicketsNumber` | `Integer` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L19) |
| `ticketDefinitions` | `List<TicketDefinitionDTO>` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L20) |
| `ticketPoolDefinitionId` | `Long` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L21) |
| `wholeDay` | `boolean` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L22) |
| `isCyclic` | `Boolean` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L23) |
| `poolType` | `TicketPoolTypeDTO` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L24) |
| `visibleForPartner` | `Boolean` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L25) |
| `visibleOnPortal` | `Boolean` | [TicketPoolDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolDTO.java#L26) |

## TicketPoolInfoDTO

[TicketPoolInfoDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolInfoDTO.java)

Deklaracja: `public class TicketPoolInfoDTO`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `boughtTicketCount` | `Long` | [TicketPoolInfoDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolInfoDTO.java#L5) |
| `toBePunchedTicketCount` | `Long` | [TicketPoolInfoDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolInfoDTO.java#L7) |
| `punchedTicketCount` | `Long` | [TicketPoolInfoDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolInfoDTO.java#L9) |

## TicketPoolTypeDTO

[TicketPoolTypeDTO.java](../src/main/java/pl/hellopoland/dto/TicketPoolTypeDTO.java)

Deklaracja: `public enum TicketPoolTypeDTO`.

Brak publicznych pól rozpoznanych przez generator; sprawdź enum lub metody w źródle.

## TicketTypeDTO

[TicketTypeDTO.java](../src/main/java/pl/hellopoland/dto/TicketTypeDTO.java)

Deklaracja: `public class TicketTypeDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [TicketTypeDTO.java](../src/main/java/pl/hellopoland/dto/TicketTypeDTO.java#L5) |
| `code` | `String` | [TicketTypeDTO.java](../src/main/java/pl/hellopoland/dto/TicketTypeDTO.java#L6) |
| `label` | `String` | [TicketTypeDTO.java](../src/main/java/pl/hellopoland/dto/TicketTypeDTO.java#L7) |
| `eligibleForPriceFrom` | `Boolean` | [TicketTypeDTO.java](../src/main/java/pl/hellopoland/dto/TicketTypeDTO.java#L8) |
| `active` | `Boolean` | [TicketTypeDTO.java](../src/main/java/pl/hellopoland/dto/TicketTypeDTO.java#L9) |
| `sortOrder` | `Integer` | [TicketTypeDTO.java](../src/main/java/pl/hellopoland/dto/TicketTypeDTO.java#L10) |

## UserAuthDTO

[UserAuthDTO.java](../src/main/java/pl/hellopoland/dto/UserAuthDTO.java)

Deklaracja: `public class UserAuthDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `login` | `String` | [UserAuthDTO.java](../src/main/java/pl/hellopoland/dto/UserAuthDTO.java#L5) |
| `password` | `String` | [UserAuthDTO.java](../src/main/java/pl/hellopoland/dto/UserAuthDTO.java#L6) |
| `passwordConfirmation` | `String` | [UserAuthDTO.java](../src/main/java/pl/hellopoland/dto/UserAuthDTO.java#L7) |
| `oldPassword` | `String` | [UserAuthDTO.java](../src/main/java/pl/hellopoland/dto/UserAuthDTO.java#L8) |
| `accessToken` | `String` | [UserAuthDTO.java](../src/main/java/pl/hellopoland/dto/UserAuthDTO.java#L9) |
| `refreshToken` | `String` | [UserAuthDTO.java](../src/main/java/pl/hellopoland/dto/UserAuthDTO.java#L10) |

## UserDTO

[UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java)

Deklaracja: `public class UserDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L7) |
| `name` | `String` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L8) |
| `email` | `String` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L9) |
| `password` | `String` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L10) |
| `picture` | `String` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L11) |
| `blocked` | `Boolean` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L12) |
| `roles` | `Set<RoleDTO>` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L13) |
| `allowedSightIds` | `List<Long>` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L14) |
| `allowedHelpdeskPartnerIds` | `List<Long>` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L15) |
| `allowedHelpdeskSightIds` | `List<Long>` | [UserDTO.java](../src/main/java/pl/hellopoland/dto/UserDTO.java#L16) |

## UserInfoDTO

[UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java)

Deklaracja: `public class UserInfoDTO extends DTOSuperclass`.

| Pole | Typ Java | Źródło |
| --- | --- | --- |
| `id` | `Long` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L4) |
| `name` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L5) |
| `email` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L6) |
| `password` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L7) |
| `passwordConfirmation` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L9) |
| `firstName` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L11) |
| `lastName` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L12) |
| `phone` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L14) |
| `street` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L15) |
| `zipCode` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L16) |
| `city` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L17) |
| `country` | `String` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L18) |
| `tosAgreement` | `Boolean` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L19) |
| `addToMailingList` | `boolean` | [UserInfoDTO.java](../src/main/java/pl/hellopoland/dto/UserInfoDTO.java#L21) |
