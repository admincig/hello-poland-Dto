package pl.hellopoland.dto;

import java.util.List;
import java.util.Set;

public class SightDTO extends ImagedDTO {

  public Long id;
  public String name;
  /** Read-only URL of the optional, language-independent sight logo. */
  public String logoUrl;
  public String lead;
  public String description;
  public Float score;
  public String email;
  public String phone;
  public String googlePlaceId;
  public Boolean generalAdmission;
  public LocationDTO location;
  public List<SightEventDTO> sightEvents;
  public List<OpeningHoursDTO> openingHours;
  public List<AgreementDTO> agreements;
  public Boolean published;
  public Boolean blocked;
  // Optional ISO dates (yyyy-MM-dd); active is calculated in Europe/Warsaw.
  public Boolean seasonallyClosed;
  public String seasonalClosureFrom;
  public String seasonalClosureTo;
  public Boolean seasonalClosureActive;
  public Integer minPrice;
  public Integer minDiscountPrice;
  public String defaultLanguage;
  public Set<String> availableLanguageVersions;
  public String language;
  public Set<CategoryDTO> categories;
  public Set<TagDTO> tags;
  public List<SightDTO> similar;
  public Long partnerId;
  public String partnerName;
  public boolean favourite;
  public Boolean animalsAllowed;
  public Boolean carParkAvailable;
  public Boolean foodAndDrinkAvailable;

  public Boolean disabledAccessHearing;
  public Boolean disabledAccessMovement;
  public Boolean disabledAccessVision;

}
