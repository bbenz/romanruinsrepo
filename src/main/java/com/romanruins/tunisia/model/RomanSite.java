package com.romanruins.tunisia.model;

import lombok.Builder;
import lombok.Data;
import java.util.List;

/**
 * Model class representing a Roman archaeological site in Tunisia.
 * Contains comprehensive information about the site including location,
 * history, features, images, and attribution details.
 */
@Data
@Builder
public class RomanSite {
    private String id;
    private String name;
    private String ancientName;
    private String modernLocation;
    private String description;
    private String detailedHistory;
    private List<String> notableFeatures;
    private Period period;
    private String periodDescription;
    private boolean unescoSite;
    private Integer unescoYear;
    private Province province;
    private List<String> imageUrls;
    private List<ImageAttribution> imageAttributions;
    private double latitude;
    private double longitude;
}
