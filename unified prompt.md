Perfect! Here's a comprehensive prompt for creating your Roman Ruins of Tunisia website:

---

# Spring Boot Website Prompt: Roman Ruins of Tunisia

## Project Overview
Create a Spring Boot 3.x web application using Java 21 that showcases the magnificent Roman ruins of Tunisia. The website should be an informative, visually elaborate platform featuring detailed information about Tunisia's Roman archaeological sites, using public domain content from Wikipedia and Wikimedia Commons.

## Technical Requirements

### Core Technologies
- **Java**: Version 21
- **Spring Boot**: Version 3.2.x or later (compatible with Java 21)
- **Build Tool**: Maven
- **Template Engine**: Thymeleaf
- **Data Storage**: In-memory data structures (no database)
- **Deployment**: Local development server

### Maven Dependencies (pom.xml)
```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-thymeleaf</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-devtools</artifactId>
        <scope>runtime</scope>
        <optional>true</optional>
    </dependency>
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
</dependencies>
```

## Application Structure

### Package Organization
```
com.romanruins.tunisia
├── TunisiaRomanRuinsApplication.java (main class)
├── controller
│   ├── HomeController.java
│   ├── SiteController.java
│   └── AttributionController.java
├── model
│   ├── RomanSite.java
│   ├── Period.java (enum)
│   └── Province.java (enum)
├── service
│   ├── RomanSiteService.java
│   └── RomanSiteServiceImpl.java
└── repository
    └── RomanSiteRepository.java (in-memory)
```

## Roman Sites to Feature

Based on https://en.wikipedia.org/wiki/History_of_Roman-era_Tunisia, include these major sites:

### 1. **Carthage** (Tunis area)
- **Description**: Ancient Phoenician city-state, later became capital of Roman Africa province
- **Notable Features**: Antonine Baths, Roman amphitheater, Roman villas, Tophet sanctuary
- **Period**: 146 BC - 698 AD (Roman period)
- **UNESCO Status**: World Heritage Site (1979)
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/8/8e/Antonine_Baths_Carthage.jpg
  - https://upload.wikimedia.org/wikipedia/commons/3/3f/Carthage_Roman_Amphitheater.jpg

### 2. **Dougga (Thugga)**
- **Description**: Best-preserved Roman small town in North Africa
- **Notable Features**: Capitol temple, Theater (3,500 seats), Temple of Saturn, Libyco-Punic Mausoleum
- **Period**: 2nd-3rd century AD peak
- **UNESCO Status**: World Heritage Site (1997)
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/0/0d/Dougga_capitol.jpg
  - https://upload.wikimedia.org/wikipedia/commons/5/54/Dougga_Theatre.jpg

### 3. **El Djem (Thysdrus)**
- **Description**: Home to one of the largest Roman amphitheaters in the world
- **Notable Features**: Amphitheater (capacity 35,000), Roman villas with mosaics
- **Period**: 3rd century AD
- **UNESCO Status**: World Heritage Site (1979)
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/d/d4/El_Jem_Amphitheatre%2C_Tunisia.jpg
  - https://upload.wikimedia.org/wikipedia/commons/8/89/Thysdrus_colosseum.jpg

### 4. **Bulla Regia**
- **Description**: Unique underground Roman villas to escape summer heat
- **Notable Features**: Subterranean houses, Theater, Baths of Julia Memmia
- **Period**: 2nd-3rd century AD
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/2/2d/Bulla_Regia_underground_villa.jpg
  - https://upload.wikimedia.org/wikipedia/commons/e/e7/Bulla_Regia_mosaic.jpg

### 5. **Chemtou (Simitthus)**
- **Description**: Ancient marble quarrying site (Numidian yellow marble)
- **Notable Features**: Quarries, Roman bridge, Theater, Temple
- **Period**: 2nd century BC onwards
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/a/a0/Chemtou_quarries.jpg
  - https://upload.wikimedia.org/wikipedia/commons/3/34/Simitthu_bridge.jpg

### 6. **Thuburbo Majus**
- **Description**: Major Roman city with impressive monuments
- **Notable Features**: Capitol, Forum, Baths, Palaestra
- **Period**: 2nd-3rd century AD
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/9/9c/Thuburbo_Majus_Capitol.jpg
  - https://upload.wikimedia.org/wikipedia/commons/5/5e/Thuburbo_Majus_columns.jpg

### 7. **Sbeitla (Sufetula)**
- **Description**: Well-preserved Byzantine and Roman ruins
- **Notable Features**: Three temples (Jupiter, Juno, Minerva), Forum, Triumphal arch
- **Period**: 1st-7th century AD
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/2/2f/Sbeitla_temples.jpg
  - https://upload.wikimedia.org/wikipedia/commons/4/4e/Sufetula_forum.jpg

### 8. **Makthar (Mactaris)**
- **Description**: Roman and Numidian settlement
- **Notable Features**: Arch of Trajan, Amphitheater, Great Baths
- **Period**: 2nd-3rd century AD
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/1/1f/Mactaris_arch.jpg

### 9. **Uthina (Oudhna)**
- **Description**: Important Roman city with magnificent mosaics
- **Notable Features**: Capitol, Amphitheater, Houses with mosaics
- **Period**: 2nd-3rd century AD
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/a/a7/Uthina_amphitheatre.jpg

### 10. **Utica**
- **Description**: One of the most ancient cities, predating Carthage
- **Notable Features**: Roman houses, Phoenician-Punic necropolis, Cascade baths
- **Period**: Ancient Phoenician, Roman from 146 BC
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/e/eb/Utica_ruins.jpg

### 11. **Hadrumetum (Sousse)**
- **Description**: Major Roman port city
- **Notable Features**: Catacombs, Mosaics (now in museum), Ancient port
- **Period**: Phoenician origin, Roman from 146 BC
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/3/34/Sousse_catacombs.jpg

### 12. **Gigthis (Bou Grara)**
- **Description**: Coastal Roman town
- **Notable Features**: Forum, Temples, Baths
- **Period**: 1st-3rd century AD
- **Image URLs**:
  - https://upload.wikimedia.org/wikipedia/commons/a/ab/Gigthis_ruins.jpg

## Data Model

### RomanSite Entity
```java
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

@Data
@Builder
public class ImageAttribution {
    private String imageUrl;
    private String title;
    private String author;
    private String license;
    private String sourceUrl;
}

public enum Period {
    PUNIC_ROMAN("Punic-Roman Transition", "146 BC - 27 BC"),
    EARLY_EMPIRE("Early Roman Empire", "27 BC - 193 AD"),
    HIGH_EMPIRE("High Empire", "193 AD - 284 AD"),
    LATE_EMPIRE("Late Empire", "284 AD - 439 AD"),
    BYZANTINE("Byzantine Period", "533 AD - 698 AD");
    
    private final String displayName;
    private final String dateRange;
}

public enum Province {
    AFRICA_PROCONSULARIS("Africa Proconsularis"),
    BYZACENA("Byzacena"),
    NUMIDIA("Numidia");
    
    private final String displayName;
}
```

## Website Pages

### 1. Home Page (`/`)
- Hero section with stunning image of El Djem amphitheater or Dougga
- Brief introduction to Roman Tunisia (Africa Proconsularis province)
- Historical timeline from 146 BC (Fall of Carthage) to 698 AD (Arab conquest)
- Grid/card layout showcasing all sites with thumbnail images
- Quick statistics: number of UNESCO sites, period covered, etc.
- "Did You Know?" section with interesting facts

### 2. Site Detail Pages (`/site/{siteName}`)
- Large hero image gallery (2-3 images per site)
- Site name (modern and ancient)
- Location information
- Comprehensive description and history
- Notable features section
- Period and province information
- UNESCO World Heritage designation (if applicable)
- Interactive map showing location (can use static map or embedded Google Maps)
- Image attribution footer for all images on the page

### 3. Attribution Page (`/attribution`)
- Complete list of all images used with full attribution
- Wikipedia content attribution (CC BY-SA 3.0)
- Wikimedia Commons acknowledgment
- Links to original sources

### 4. About Page (`/about`)
- Purpose of the website
- Brief history of Roman Tunisia
- Educational mission
- Technology stack information

### 5. Timeline Page (`/timeline`)
- Interactive or visual timeline of Roman rule in Tunisia
- Key events: 146 BC (destruction of Carthage), 27 BC (Augustus), 439 AD (Vandal conquest), 533 AD (Byzantine reconquest), 698 AD (Arab conquest)
- Major construction periods for each site

## Design & Styling Requirements

### Visual Theme
- **Color Palette**: 
  - Primary: Terra cotta/Roman red (#8B4513, #CD853F)
  - Secondary: Marble white (#F5F5F0)
  - Accent: Mediterranean blue (#4682B4)
  - Text: Charcoal (#2C2C2C)
  - Gold accents for highlights (#DAA520)

- **Typography**:
  - Headings: Serif font (suggest: Trajan Pro, Cinzel, or similar classical style)
  - Body: Clean sans-serif for readability (suggest: Open Sans, Lato)

### Design Elements
- **Elaborate Features**:
  - Parallax scrolling effects on hero sections
  - Image galleries with lightbox functionality
  - Fade-in animations for content sections
  - Decorative Roman border patterns (CSS borders)
  - Column layouts inspired by Roman architecture
  - Mosaic-style grid patterns for site listings
  - Responsive design for mobile, tablet, desktop

- **Header/Navigation**:
  - Fixed navigation bar with logo
  - Dropdown menu for all sites
  - Search functionality (filter sites)
  - Smooth scroll to sections

- **Footer**:
  - Links to all main pages
  - Attribution notice
  - Social media placeholders
  - Copyright notice with Creative Commons information

### CSS Structure
```
static/
├── css/
│   ├── main.css (core styles)
│   ├── home.css
│   ├── site-detail.css
│   ├── timeline.css
│   └── animations.css
├── js/
│   ├── main.js (navigation, smooth scroll)
│   ├── gallery.js (image lightbox)
│   └── animations.js
└── images/
    └── decorative/ (roman patterns, borders)
```

## Controller Endpoints

### HomeController
- `GET /` - Home page with site grid
- `GET /about` - About page
- `GET /timeline` - Timeline page

### SiteController
- `GET /sites` - List all sites (could be JSON API for future)
- `GET /site/{siteId}` - Individual site detail page
- `GET /sites/search?q={query}` - Search/filter sites

### AttributionController
- `GET /attribution` - Complete attribution page

## Service Layer

### RomanSiteService
```java
public interface RomanSiteService {
    List<RomanSite> getAllSites();
    RomanSite getSiteById(String id);
    List<RomanSite> getSitesByPeriod(Period period);
    List<RomanSite> getSitesByProvince(Province province);
    List<RomanSite> getUnescoSites();
    List<RomanSite> searchSites(String query);
}
```

### Implementation Details
- Initialize all site data in a `@PostConstruct` method
- Store in a `ConcurrentHashMap` for thread-safe access
- Include complete historical information for each site from Wikipedia
- Ensure all image URLs point to Wikimedia Commons public domain/CC-licensed images

## Content Guidelines

### Historical Information (from Wikipedia)
Include the following historical context:

1. **Province of Africa** (146 BC - 439 AD)
   - Created after Third Punic War
   - Capital: Utica, later Carthage
   - Major agricultural exporter (grain, olive oil)
   - Divided into Africa Proconsularis, Byzacena, Numidia

2. **Roman Development**
   - Urbanization and infrastructure (roads, aqueducts)
   - Romanization of Berber population
   - Christianity spread (3rd century onwards)
   - Notable figures: Apuleius, Tertullian, St. Augustine

3. **Decline**
   - Vandal conquest (439 AD)
   - Byzantine reconquest (533 AD)
   - Arab conquest (698 AD)

### Image Attribution Format
For each image, include:
```
Image: [Title]
Author: [Photographer/Uploader]
Source: Wikimedia Commons
License: [CC BY-SA 4.0 / Public Domain]
URL: [Direct link to Wikimedia page]
```

## Testing Requirements
- Unit tests for service layer
- Integration tests for controllers
- Test data initialization
- Verify all image URLs are accessible

## Running the Application
```bash
mvn clean install
mvn spring-boot:run
```
Access at: `http://localhost:8080`

## Additional Features to Consider
1. **Breadcrumb navigation** on detail pages
2. **Related sites** section (by province or period)
3. **Print-friendly** CSS for educational use
4. **Accessibility** features (ARIA labels, alt text)
5. **Meta tags** for SEO
6. **Responsive images** with srcset
7. **Lazy loading** for images
8. **404 error page** with Roman theme

## Documentation Requirements
- README.md with setup instructions
- Javadoc comments for all classes
- Inline code comments for complex logic
- Architecture decision record (ADR) for in-memory storage choice

## Legal & Attribution
- All content sourced from Wikipedia (CC BY-SA 3.0 license)
- All images from Wikimedia Commons (Public Domain or CC licenses)
- Include prominent attribution on every page
- Link back to original Wikipedia article
- Comply with Creative Commons attribution requirements

---

## Success Criteria
✅ Runs on Java 21 with Spring Boot 3.x  
✅ Uses Maven for dependency management  
✅ Thymeleaf templates for all pages  
✅ No database dependency (in-memory only)  
✅ Features all 12+ major Roman sites  
✅ Includes public domain images with URLs  
✅ Proper attribution on dedicated page  
✅ Elaborate, visually appealing design  
✅ Responsive layout for all devices  
✅ Educational and informative content  
✅ Locally runnable without external dependencies  

---

This prompt provides a complete specification for building your Roman Ruins of Tunisia website. The developer can follow this to create a fully-functional, beautiful, and educational Spring Boot application!

Similar code found with 2 license types