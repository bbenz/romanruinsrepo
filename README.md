# Tunisia Roman Ruins Website 🏛️

An interactive web application showcasing the magnificent Roman archaeological heritage of Tunisia, built with Spring Boot and Java 21.

## 📖 About

This website celebrates the rich Roman history of Tunisia, featuring 12 major archaeological sites including UNESCO World Heritage Sites like Carthage, Dougga, and the El Djem Amphitheatre. The application provides detailed historical information, image galleries, and an interactive timeline spanning from 146 BC to 698 AD.

## ✨ Features

- **12 Roman Sites**: Comprehensive information about major archaeological sites
- **Interactive Timeline**: Visual timeline of Roman Tunisia from Punic Wars to Byzantine period
- **Image Galleries**: High-quality images with proper attribution from Wikimedia Commons
- **Search Functionality**: Find sites by name, period, or province
- **Responsive Design**: Works beautifully on desktop, tablet, and mobile devices
- **Roman-Themed UI**: Elaborate design with terra cotta, marble white, and Mediterranean blue color palette
- **Smooth Animations**: Scroll-based animations and transitions for enhanced user experience
- **UNESCO Sites Filter**: Quickly access UNESCO World Heritage Sites
- **Period & Province Filters**: Browse sites by historical period or Roman province

## 🛠️ Technology Stack

- **Java 21**: Latest LTS version with modern language features
- **Spring Boot 3.2.5**: Enterprise-grade web framework
- **Thymeleaf**: Server-side template engine
- **Maven**: Build automation and dependency management
- **Lombok**: Reduces boilerplate code
- **In-Memory Storage**: ConcurrentHashMap for thread-safe data access

## 📋 Prerequisites

Before running this application, ensure you have:

- **Java 21** or higher installed ([Download](https://adoptium.net/))
- **Maven 3.6+** installed ([Download](https://maven.apache.org/download.cgi))
- A modern web browser (Chrome, Firefox, Safari, or Edge)

To verify your installations:

```bash
java -version
mvn -version
```

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd romanruinsrepo
```

### 2. Build the Project

```bash
mvn clean install
```

This will:
- Compile all Java source files
- Run any tests
- Package the application as a JAR file

### 3. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR directly:

```bash
java -jar target/tunisia-roman-ruins-1.0.0.jar
```

### 4. Access the Website

Open your browser and navigate to:

```
http://localhost:8080
```

## 📁 Project Structure

```
romanruinsrepo/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── romanruins/
│   │   │           └── tunisia/
│   │   │               ├── TunisiaRomanRuinsApplication.java
│   │   │               ├── controller/
│   │   │               │   ├── HomeController.java
│   │   │               │   ├── SiteController.java
│   │   │               │   └── AttributionController.java
│   │   │               ├── model/
│   │   │               │   ├── RomanSite.java
│   │   │               │   ├── Period.java
│   │   │               │   ├── Province.java
│   │   │               │   └── ImageAttribution.java
│   │   │               ├── repository/
│   │   │               │   └── RomanSiteRepository.java
│   │   │               └── service/
│   │   │                   ├── RomanSiteService.java
│   │   │                   └── RomanSiteServiceImpl.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   ├── main.css
│   │       │   │   ├── home.css
│   │       │   │   ├── site-detail.css
│   │       │   │   ├── timeline.css
│   │       │   │   └── animations.css
│   │       │   └── js/
│   │       │       ├── main.js
│   │       │       ├── animations.js
│   │       │       └── gallery.js
│   │       ├── templates/
│   │       │   ├── layout.html
│   │       │   ├── home.html
│   │       │   ├── site-detail.html
│   │       │   ├── about.html
│   │       │   ├── timeline.html
│   │       │   └── attribution.html
│   │       └── application.properties
├── pom.xml
└── README.md
```

## 🌐 Application Routes

- **`/`** - Home page with featured sites and statistics
- **`/about`** - About the project and Tunisia's Roman heritage
- **`/timeline`** - Interactive historical timeline
- **`/site/{siteId}`** - Individual site detail pages
- **`/sites/search?q={query}`** - Search results
- **`/attribution`** - Image and content attribution

## 🏛️ Featured Sites

1. **Carthage** - Ancient Phoenician city and later Roman capital
2. **Dougga** - Best-preserved Roman small town in North Africa (UNESCO)
3. **El Djem** - Third-largest Roman amphitheatre in the world (UNESCO)
4. **Bulla Regia** - Famous for unique underground villas
5. **Chemtou** - Ancient marble quarry and workers' settlement
6. **Thuburbo Majus** - Well-preserved Roman city with beautiful mosaics
7. **Sbeitla** - Three standing temples in the forum
8. **Makthar** - Agricultural center with impressive ruins
9. **Uthina** - Major city with extensive mosaics
10. **Utica** - One of the oldest Phoenician settlements
11. **Hadrumetum (Sousse)** - Important port city with catacombs
12. **Gigthis** - Coastal trading post in southern Tunisia

## 🎨 Design Features

- **Color Palette**:
  - Terra Cotta: `#8B4513`, `#CD853F`
  - Marble White: `#F5F5F0`
  - Mediterranean Blue: `#4682B4`
  - Gold Accent: `#DAA520`

- **Typography**:
  - Headings: Cinzel (serif, Roman-style)
  - Body: Lato (sans-serif, modern readability)

- **Animations**:
  - Fade-in effects on scroll
  - Parallax hero sections
  - Smooth transitions
  - Lightbox image gallery

## 🔧 Configuration

The application can be configured in `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080

# Thymeleaf Configuration
spring.thymeleaf.cache=false
spring.thymeleaf.enabled=true
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
```

## 📚 Data Sources

All content and images are sourced from:

- **Wikipedia**: Historical information and descriptions
- **Wikimedia Commons**: Public domain and Creative Commons images

Proper attribution is provided on the `/attribution` page.

## 🧪 Testing

Run the test suite:

```bash
mvn test
```

## 📦 Building for Production

Create a production-ready JAR:

```bash
mvn clean package -DskipTests
```

The JAR file will be created in the `target/` directory.

## 🐳 Docker Support (Optional)

Create a `Dockerfile`:

```dockerfile
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build and run:

```bash
docker build -t tunisia-roman-ruins .
docker run -p 8080:8080 tunisia-roman-ruins
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit issues or pull requests.

## 📄 License

This project uses content from Wikipedia (CC BY-SA 3.0) and images from Wikimedia Commons (various licenses). See the Attribution page for details.

## 🙏 Acknowledgments

- Wikipedia contributors for historical content
- Wikimedia Commons photographers for images
- Spring Boot team for the excellent framework
- The ancient Romans for building such magnificent structures!

## 📞 Support

If you encounter any issues or have questions:

1. Check the application logs for error messages
2. Ensure Java 21 and Maven are properly installed
3. Verify port 8080 is not in use by another application
4. Clear your browser cache if you experience display issues

## 🗺️ Future Enhancements

Potential features for future versions:

- [ ] Virtual tours with 360° images
- [ ] Interactive maps with site locations
- [ ] User comments and reviews
- [ ] Multi-language support (Arabic, French)
- [ ] Mobile application
- [ ] Export site information as PDF
- [ ] Integration with Google Maps API
- [ ] Site comparison feature

---

**Built with ❤️ to celebrate Tunisia's magnificent Roman heritage**

*Explore. Learn. Discover.*
