package com.romanruins.tunisia.repository;

import com.romanruins.tunisia.model.ImageAttribution;
import com.romanruins.tunisia.model.Period;
import com.romanruins.tunisia.model.Province;
import com.romanruins.tunisia.model.RomanSite;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory repository for Roman archaeological sites.
 * Uses ConcurrentHashMap for thread-safe access.
 * Data is initialized in @PostConstruct method with complete information
 * about all major Roman sites in Tunisia.
 */
@Repository
public class RomanSiteRepository {
    
    private final Map<String, RomanSite> sites = new ConcurrentHashMap<>();
    
    @PostConstruct
    public void initialize() {
        // 1. Carthage
        sites.put("carthage", RomanSite.builder()
                .id("carthage")
                .name("Carthage")
                .ancientName("Carthago")
                .modernLocation("Tunis area, Tunisia")
                .description("Ancient Phoenician city-state, later became capital of Roman Africa province")
                .detailedHistory("Founded by Phoenician settlers from Tyre in the 9th century BC, Carthage became a major power in the Mediterranean. After the Third Punic War in 146 BC, the Romans destroyed the city but later rebuilt it as the capital of the Roman province of Africa. Under Roman rule, Carthage flourished as one of the most important cities in the empire, second only to Rome in the western Mediterranean. The city was a center of Christianity in North Africa, home to important figures like Tertullian and St. Cyprian.")
                .notableFeatures(List.of(
                    "Antonine Baths - Among the largest Roman baths outside Rome",
                    "Roman amphitheater - Once held 30,000 spectators",
                    "Roman villas with magnificent mosaics",
                    "Tophet sanctuary - Ancient Phoenician-Punic religious site",
                    "Roman theater and odeon",
                    "Circular harbor and military port"
                ))
                .period(Period.PUNIC_ROMAN)
                .periodDescription("146 BC - 698 AD (Roman period)")
                .unescoSite(true)
                .unescoYear(1979)
                .province(Province.AFRICA_PROCONSULARIS)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/9/94/Carthage_Antonine_Baths_Overview.jpg/800px-Carthage_Antonine_Baths_Overview.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e5/Carthage_Roman_amphitheatre.JPG/800px-Carthage_Roman_amphitheatre.JPG",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c4/Tunisia-3449_-_Theatre_of_Carthage.jpg/800px-Tunisia-3449_-_Theatre_of_Carthage.jpg"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/9/94/Carthage_Antonine_Baths_Overview.jpg/800px-Carthage_Antonine_Baths_Overview.jpg")
                        .title("Carthage Antonine Baths Overview")
                        .author("Dennis Jarvis")
                        .license("CC BY-SA 2.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Carthage_Antonine_Baths_Overview.jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/e/e5/Carthage_Roman_amphitheatre.JPG/800px-Carthage_Roman_amphitheatre.JPG")
                        .title("Carthage Roman Amphitheatre")
                        .author("Pradigue")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Carthage_Roman_amphitheatre.JPG")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/c/c4/Tunisia-3449_-_Theatre_of_Carthage.jpg/800px-Tunisia-3449_-_Theatre_of_Carthage.jpg")
                        .title("Theatre of Carthage")
                        .author("Dennis Jarvis")
                        .license("CC BY-SA 2.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Tunisia-3449_-_Theatre_of_Carthage.jpg")
                        .build()
                ))
                .latitude(36.8525)
                .longitude(10.3233)
                .build());
        
        // 2. Dougga
        sites.put("dougga", RomanSite.builder()
                .id("dougga")
                .name("Dougga")
                .ancientName("Thugga")
                .modernLocation("Northern Tunisia, 110 km southwest of Tunis")
                .description("Best-preserved Roman small town in North Africa")
                .detailedHistory("Originally a Numidian settlement, Dougga became a Roman city after the annexation of Numidia. The site reached its peak during the 2nd and 3rd centuries AD. Dougga is remarkable for its well-preserved monuments which give an excellent picture of a small Roman provincial town. The city was never rebuilt, preserving its Roman layout and architecture remarkably intact.")
                .notableFeatures(List.of(
                    "Capitol temple dedicated to Jupiter, Juno, and Minerva",
                    "Roman theater with capacity of 3,500 spectators",
                    "Temple of Saturn built on earlier Punic sanctuary",
                    "Libyco-Punic Mausoleum - unique pre-Roman monument",
                    "Forum and market",
                    "Triumphal arch of Septimius Severus",
                    "House of Trifolium with stunning mosaics"
                ))
                .period(Period.HIGH_EMPIRE)
                .periodDescription("2nd-3rd century AD peak")
                .unescoSite(true)
                .unescoYear(1997)
                .province(Province.AFRICA_PROCONSULARIS)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/4/49/Dougga-Capitol.jpg/800px-Dougga-Capitol.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b0/Tunisia-3227_-_Dougga_Theatre_%287861806110%29.jpg/800px-Tunisia-3227_-_Dougga_Theatre_%287861806110%29.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c1/Dougga_temple.JPG/800px-Dougga_temple.JPG"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/4/49/Dougga-Capitol.jpg/800px-Dougga-Capitol.jpg")
                        .title("Dougga Capitol")
                        .author("Bernard Gagnon")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Dougga-Capitol.jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/b/b0/Tunisia-3227_-_Dougga_Theatre_%287861806110%29.jpg/800px-Tunisia-3227_-_Dougga_Theatre_%287861806110%29.jpg")
                        .title("Dougga Theatre")
                        .author("Dennis Jarvis")
                        .license("CC BY-SA 2.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Tunisia-3227_-_Dougga_Theatre_(7861806110).jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/c/c1/Dougga_temple.JPG/800px-Dougga_temple.JPG")
                        .title("Dougga Temple")
                        .author("Pradigue")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Dougga_temple.JPG")
                        .build()
                ))
                .latitude(36.4225)
                .longitude(9.2194)
                .build());
        
        // 3. El Djem
        sites.put("eldjem", RomanSite.builder()
                .id("eldjem")
                .name("El Djem")
                .ancientName("Thysdrus")
                .modernLocation("Central Tunisia, 60 km south of Sousse")
                .description("Home to one of the largest Roman amphitheaters in the world")
                .detailedHistory("Thysdrus was a major center of olive oil production in Roman times, which brought great wealth to the city. Built in the early 3rd century AD under proconsul Gordian, the amphitheater could hold up to 35,000 spectators. The city played a role in the revolt of Gordian I against Emperor Maximinus Thrax in 238 AD. The amphitheater is exceptionally well-preserved, rivaling the Colosseum in Rome in both size and architectural sophistication.")
                .notableFeatures(List.of(
                    "Amphitheater - Third largest in Roman world after Rome and Capua",
                    "Capacity of 35,000 spectators",
                    "Well-preserved underground passages and chambers",
                    "Roman villas with intricate floor mosaics",
                    "House of Africa with famous mosaic now in Bardo Museum",
                    "Archaeological museum on site"
                ))
                .period(Period.HIGH_EMPIRE)
                .periodDescription("3rd century AD")
                .unescoSite(true)
                .unescoYear(1979)
                .province(Province.BYZACENA)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/8/86/El_Djem_%2838%29.jpg/800px-El_Djem_%2838%29.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2a/Tunisia-3272_-_Awesome_%287860889128%29.jpg/800px-Tunisia-3272_-_Awesome_%287860889128%29.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f7/El_Jem_Amphitheatre_%2839%29.jpg/800px-El_Jem_Amphitheatre_%2839%29.jpg"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/8/86/El_Djem_%2838%29.jpg/800px-El_Djem_%2838%29.jpg")
                        .title("El Djem Amphitheatre")
                        .author("Citizen59")
                        .license("CC BY-SA 4.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:El_Djem_(38).jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/2/2a/Tunisia-3272_-_Awesome_%287860889128%29.jpg/800px-Tunisia-3272_-_Awesome_%287860889128%29.jpg")
                        .title("El Djem Interior")
                        .author("Dennis Jarvis")
                        .license("CC BY-SA 2.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Tunisia-3272_-_Awesome_(7860889128).jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/f/f7/El_Jem_Amphitheatre_%2839%29.jpg/800px-El_Jem_Amphitheatre_%2839%29.jpg")
                        .title("El Djem Amphitheatre Detail")
                        .author("Citizen59")
                        .license("CC BY-SA 4.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:El_Jem_Amphitheatre_(39).jpg")
                        .build()
                ))
                .latitude(35.2964)
                .longitude(10.7067)
                .build());
        
        // 4. Bulla Regia
        sites.put("bullaregia", RomanSite.builder()
                .id("bullaregia")
                .name("Bulla Regia")
                .ancientName("Bulla Regia")
                .modernLocation("Northwestern Tunisia, near Jendouba")
                .description("Unique underground Roman villas to escape summer heat")
                .detailedHistory("Originally a Numidian royal city, Bulla Regia became a Roman settlement after 46 BC. The site is famous for its unique architectural adaptation to the hot climate - wealthy Romans built subterranean villas with rooms dug into the ground to stay cool during summer. The upper floors were used in winter, while the lower floors provided relief from the heat. This innovative architecture is found nowhere else in the Roman world.")
                .notableFeatures(List.of(
                    "Subterranean houses - unique in Roman architecture",
                    "House of the Hunt with underground peristyle",
                    "House of Amphitrite with stunning mosaics",
                    "Roman theater",
                    "Baths of Julia Memmia",
                    "Christian basilicas",
                    "Temple of Apollo"
                ))
                .period(Period.HIGH_EMPIRE)
                .periodDescription("2nd-3rd century AD")
                .unescoSite(false)
                .province(Province.AFRICA_PROCONSULARIS)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7a/Bulla_Regia_00.jpg/800px-Bulla_Regia_00.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/6/63/Tunisia-3154_-_Bulla_Regia_%287862968800%29.jpg/800px-Tunisia-3154_-_Bulla_Regia_%287862968800%29.jpg"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/7/7a/Bulla_Regia_00.jpg/800px-Bulla_Regia_00.jpg")
                        .title("Bulla Regia Underground Villa")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Bulla_Regia_00.jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/6/63/Tunisia-3154_-_Bulla_Regia_%287862968800%29.jpg/800px-Tunisia-3154_-_Bulla_Regia_%287862968800%29.jpg")
                        .title("Bulla Regia")
                        .author("Dennis Jarvis")
                        .license("CC BY-SA 2.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Tunisia-3154_-_Bulla_Regia_(7862968800).jpg")
                        .build()
                ))
                .latitude(36.5575)
                .longitude(8.7533)
                .build());
        
        // 5. Chemtou
        sites.put("chemtou", RomanSite.builder()
                .id("chemtou")
                .name("Chemtou")
                .ancientName("Simitthus")
                .modernLocation("Northwestern Tunisia, near Tunisian-Algerian border")
                .description("Ancient marble quarrying site famous for Numidian yellow marble")
                .detailedHistory("Chemtou was the site of extensive marble quarries that produced the highly prized Numidian yellow marble (marmor numidicum). This golden-yellow marble was used throughout the Roman Empire for prestigious buildings and was particularly favored by emperors. The quarries were imperial property, and the site included a large workforce of slaves and convicts. The Roman bridge at Chemtou is one of the oldest surviving Roman bridges in North Africa.")
                .notableFeatures(List.of(
                    "Ancient marble quarries producing Numidian yellow marble",
                    "Roman bridge over Oued Medjerda - one of oldest in Africa",
                    "Roman theater",
                    "Temple complex",
                    "Workers' housing and administrative buildings",
                    "Museum displaying marble artifacts"
                ))
                .period(Period.EARLY_EMPIRE)
                .periodDescription("2nd century BC onwards")
                .unescoSite(false)
                .province(Province.NUMIDIA)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/1/15/Chemtou_06.jpg/800px-Chemtou_06.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/6/62/Chemtou_-_Roman_bridge.jpg/800px-Chemtou_-_Roman_bridge.jpg"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/1/15/Chemtou_06.jpg/800px-Chemtou_06.jpg")
                        .title("Chemtou Quarries")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Chemtou_06.jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/6/62/Chemtou_-_Roman_bridge.jpg/800px-Chemtou_-_Roman_bridge.jpg")
                        .title("Chemtou Roman Bridge")
                        .author("Pradigue")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Chemtou_-_Roman_bridge.jpg")
                        .build()
                ))
                .latitude(36.4978)
                .longitude(8.5767)
                .build());
        
        // 6. Thuburbo Majus
        sites.put("thurbomajus", RomanSite.builder()
                .id("thurbomajus")
                .name("Thuburbo Majus")
                .ancientName("Thuburbo Majus")
                .modernLocation("Northern Tunisia, 60 km south of Tunis")
                .description("Major Roman city with impressive monuments")
                .detailedHistory("Founded in the 1st century BC as a military colony for veterans, Thuburbo Majus flourished during the 2nd and 3rd centuries AD. The city was granted municipal status under Hadrian and became a colonia under Commodus. Its prosperity was based on agriculture, particularly olive oil production. The site features well-preserved public buildings that showcase the wealth and sophistication of Roman provincial cities.")
                .notableFeatures(List.of(
                    "Capitol - One of best preserved Roman capitols in Africa",
                    "Forum with porticoes",
                    "Winter Baths with well-preserved hypocaust system",
                    "Summer Baths",
                    "Palaestra - gymnasium complex",
                    "Market area",
                    "Temple of Mercury"
                ))
                .period(Period.HIGH_EMPIRE)
                .periodDescription("2nd-3rd century AD")
                .unescoSite(false)
                .province(Province.AFRICA_PROCONSULARIS)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/35/Thuburbo_Majus_02.jpg/800px-Thuburbo_Majus_02.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2d/Thuburbo_Majus_17.jpg/800px-Thuburbo_Majus_17.jpg"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/3/35/Thuburbo_Majus_02.jpg/800px-Thuburbo_Majus_02.jpg")
                        .title("Thuburbo Majus Capitol")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Thuburbo_Majus_02.jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/2/2d/Thuburbo_Majus_17.jpg/800px-Thuburbo_Majus_17.jpg")
                        .title("Thuburbo Majus Columns")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Thuburbo_Majus_17.jpg")
                        .build()
                ))
                .latitude(36.4056)
                .longitude(9.9067)
                .build());
        
        // 7. Sbeitla
        sites.put("sbeitla", RomanSite.builder()
                .id("sbeitla")
                .name("Sbeitla")
                .ancientName("Sufetula")
                .modernLocation("Central Tunisia, 240 km south of Tunis")
                .description("Well-preserved Byzantine and Roman ruins")
                .detailedHistory("Sufetula was founded in the 1st century AD and reached its peak during the Byzantine period. The city is historically significant as the site where Byzantine Exarch Gregory declared himself emperor in 646 AD before being defeated by Arab forces. The site features unique architectural elements including three temples standing side by side, dedicated to the Capitoline Triad.")
                .notableFeatures(List.of(
                    "Three temples (Jupiter, Juno, Minerva) standing together",
                    "Forum with triumphal arch",
                    "Byzantine fortifications",
                    "Great Baths",
                    "Christian basilicas with baptisteries",
                    "Theater",
                    "Antonine Gate"
                ))
                .period(Period.BYZANTINE)
                .periodDescription("1st-7th century AD")
                .unescoSite(false)
                .province(Province.BYZACENA)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/1/19/Sbeitla_forum_03.JPG/800px-Sbeitla_forum_03.JPG",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f4/Sbeitla_08.jpg/800px-Sbeitla_08.jpg"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/1/19/Sbeitla_forum_03.JPG/800px-Sbeitla_forum_03.JPG")
                        .title("Sbeitla Three Temples")
                        .author("Pradigue")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Sbeitla_forum_03.JPG")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/f/f4/Sbeitla_08.jpg/800px-Sbeitla_08.jpg")
                        .title("Sbeitla Forum")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Sbeitla_08.jpg")
                        .build()
                ))
                .latitude(35.2367)
                .longitude(9.1167)
                .build());
        
        // 8. Makthar
        sites.put("makthar", RomanSite.builder()
                .id("makthar")
                .name("Makthar")
                .ancientName("Mactaris")
                .modernLocation("Western Tunisia, 160 km southwest of Tunis")
                .description("Roman and Numidian settlement")
                .detailedHistory("Originally a Numidian settlement, Mactaris was integrated into the Roman Empire and became a municipium under Trajan. The city prospered during the 2nd and 3rd centuries AD. The site is notable for its well-preserved triumphal arch and the famous Mactaris Inscription, which provides valuable insights into the social mobility possible in Roman Africa.")
                .notableFeatures(List.of(
                    "Arch of Trajan",
                    "Large amphitheater",
                    "Great Baths complex",
                    "Forum area",
                    "Schola of the Juvenes (youth organization building)",
                    "Byzantine fortress",
                    "Numerous inscriptions"
                ))
                .period(Period.HIGH_EMPIRE)
                .periodDescription("2nd-3rd century AD")
                .unescoSite(false)
                .province(Province.AFRICA_PROCONSULARIS)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/8/88/Maktar_03.jpg/800px-Maktar_03.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9f/Maktar_08.jpg/800px-Maktar_08.jpg"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/8/88/Maktar_03.jpg/800px-Maktar_03.jpg")
                        .title("Maktar Arch of Trajan")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Maktar_03.jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/9/9f/Maktar_08.jpg/800px-Maktar_08.jpg")
                        .title("Maktar Amphitheatre")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Maktar_08.jpg")
                        .build()
                ))
                .latitude(35.8333)
                .longitude(9.2000)
                .build());
        
        // 9. Uthina
        sites.put("uthina", RomanSite.builder()
                .id("uthina")
                .name("Uthina")
                .ancientName("Oudhna")
                .modernLocation("Northern Tunisia, 30 km south of Tunis")
                .description("Important Roman city with magnificent mosaics")
                .detailedHistory("Uthina was established as a colony for veterans of the Marian wars around 100 BC. The city flourished during the imperial period and was known for its wealthy residents, as evidenced by the elaborate houses with extraordinary floor mosaics. Recent excavations have uncovered stunning mosaics depicting mythological scenes, daily life, and spectacular geometric patterns.")
                .notableFeatures(List.of(
                    "Capitol temple",
                    "Large amphitheater (capacity 16,000)",
                    "Houses with intricate mosaic floors",
                    "Baths complex",
                    "Forum area",
                    "Byzantine fortifications",
                    "Christian basilicas"
                ))
                .period(Period.HIGH_EMPIRE)
                .periodDescription("2nd-3rd century AD")
                .unescoSite(false)
                .province(Province.AFRICA_PROCONSULARIS)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/3/34/Oudna_amphitheatre_01.jpg/800px-Oudna_amphitheatre_01.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bb/Oudna_02.jpg/800px-Oudna_02.jpg"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/3/34/Oudna_amphitheatre_01.jpg/800px-Oudna_amphitheatre_01.jpg")
                        .title("Uthina Amphitheatre")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Oudna_amphitheatre_01.jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/b/bb/Oudna_02.jpg/800px-Oudna_02.jpg")
                        .title("Uthina Capitol")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Oudna_02.jpg")
                        .build()
                ))
                .latitude(36.6833)
                .longitude(10.1667)
                .build());
        
        // 10. Utica
        sites.put("utica", RomanSite.builder()
                .id("utica")
                .name("Utica")
                .ancientName("Utica")
                .modernLocation("Northern Tunisia, 30 km northwest of Tunis")
                .description("One of the most ancient cities, predating Carthage")
                .detailedHistory("Founded by Phoenician colonists around 1100 BC, Utica is one of the oldest Phoenician settlements in North Africa, predating Carthage. After the destruction of Carthage in 146 BC, Utica briefly became the capital of the Roman province of Africa. The city was associated with Cato the Younger, who committed suicide there in 46 BC after Caesar's victory. The site has yielded important Phoenician-Punic artifacts.")
                .notableFeatures(List.of(
                    "Phoenician-Punic necropolis",
                    "Roman houses with mosaics",
                    "Cascade baths complex",
                    "Forum ruins",
                    "Insula of the Cascade - residential complex",
                    "Ancient port area (now silted)",
                    "Museum on site"
                ))
                .period(Period.PUNIC_ROMAN)
                .periodDescription("Ancient Phoenician, Roman from 146 BC")
                .unescoSite(false)
                .province(Province.AFRICA_PROCONSULARIS)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/1/12/Utica_Mus%C3%A9e.JPG/800px-Utica_Mus%C3%A9e.JPG",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/5/58/Utica_-_Maison_de_la_cascade.JPG/800px-Utica_-_Maison_de_la_cascade.JPG"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/1/12/Utica_Mus%C3%A9e.JPG/800px-Utica_Mus%C3%A9e.JPG")
                        .title("Utica Museum")
                        .author("Pradigue")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Utica_Mus%C3%A9e.JPG")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/5/58/Utica_-_Maison_de_la_cascade.JPG/800px-Utica_-_Maison_de_la_cascade.JPG")
                        .title("Utica House of the Cascade")
                        .author("Pradigue")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Utica_-_Maison_de_la_cascade.JPG")
                        .build()
                ))
                .latitude(37.0594)
                .longitude(10.0611)
                .build());
        
        // 11. Hadrumetum (Sousse)
        sites.put("hadrumetum", RomanSite.builder()
                .id("hadrumetum")
                .name("Hadrumetum")
                .ancientName("Sousse")
                .modernLocation("Eastern coast of Tunisia")
                .description("Major Roman port city")
                .detailedHistory("Originally a Phoenician colony, Hadrumetum became an important Roman port city after 46 BC. The city thrived as a major trading center and military base. During the 3rd century AD, Hadrumetum was known for its Christian community and was the site of early Christian martyrdoms. The city's catacombs are among the most important early Christian sites in North Africa.")
                .notableFeatures(List.of(
                    "Early Christian catacombs - second largest after Rome",
                    "Ancient harbor remains",
                    "Magnificent mosaics (now in Sousse Museum)",
                    "Roman houses",
                    "City walls and fortifications",
                    "Amphitheater ruins"
                ))
                .period(Period.EARLY_EMPIRE)
                .periodDescription("Phoenician origin, Roman from 146 BC")
                .unescoSite(false)
                .province(Province.BYZACENA)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/8/81/Catacombes_de_Sousse_02.jpg/800px-Catacombes_de_Sousse_02.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/0/06/Tunisia-3332_-_Sousse_Archaeological_Museum_%287860550138%29.jpg/800px-Tunisia-3332_-_Sousse_Archaeological_Museum_%287860550138%29.jpg"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/8/81/Catacombes_de_Sousse_02.jpg/800px-Catacombes_de_Sousse_02.jpg")
                        .title("Sousse Catacombs")
                        .author("Pradigue")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Catacombes_de_Sousse_02.jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/0/06/Tunisia-3332_-_Sousse_Archaeological_Museum_%287860550138%29.jpg/800px-Tunisia-3332_-_Sousse_Archaeological_Museum_%287860550138%29.jpg")
                        .title("Sousse Archaeological Museum Mosaic")
                        .author("Dennis Jarvis")
                        .license("CC BY-SA 2.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Tunisia-3332_-_Sousse_Archaeological_Museum_(7860550138).jpg")
                        .build()
                ))
                .latitude(35.8254)
                .longitude(10.6361)
                .build());
        
        // 12. Gigthis
        sites.put("gigthis", RomanSite.builder()
                .id("gigthis")
                .name("Gigthis")
                .ancientName("Bou Grara")
                .modernLocation("Southern Tunisia, island of Djerba area")
                .description("Coastal Roman town")
                .detailedHistory("Gigthis was a small but prosperous coastal town that served as a port for trade with the interior of Africa. The town flourished during the 2nd and 3rd centuries AD. Despite its small size, Gigthis had all the amenities of a Roman town, including a forum, temples, and baths. The site provides insights into life in smaller Roman settlements.")
                .notableFeatures(List.of(
                    "Forum with surrounding porticoes",
                    "Temples including one to Ceres",
                    "Public baths",
                    "Residential areas",
                    "Market buildings",
                    "Port facilities"
                ))
                .period(Period.HIGH_EMPIRE)
                .periodDescription("1st-3rd century AD")
                .unescoSite(false)
                .province(Province.BYZACENA)
                .imageUrls(List.of(
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/7/76/Gigthis_01.jpg/800px-Gigthis_01.jpg",
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/e/ee/Gigthis_-_Temple.JPG/800px-Gigthis_-_Temple.JPG"
                ))
                .imageAttributions(List.of(
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/7/76/Gigthis_01.jpg/800px-Gigthis_01.jpg")
                        .title("Gigthis Ruins")
                        .author("AlMare")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Gigthis_01.jpg")
                        .build(),
                    ImageAttribution.builder()
                        .imageUrl("https://upload.wikimedia.org/wikipedia/commons/thumb/e/ee/Gigthis_-_Temple.JPG/800px-Gigthis_-_Temple.JPG")
                        .title("Gigthis Temple")
                        .author("Pradigue")
                        .license("CC BY-SA 3.0")
                        .sourceUrl("https://commons.wikimedia.org/wiki/File:Gigthis_-_Temple.JPG")
                        .build()
                ))
                .latitude(33.5833)
                .longitude(10.8833)
                .build());
    }
    
    public Collection<RomanSite> findAll() {
        return new ArrayList<>(sites.values());
    }
    
    public Optional<RomanSite> findById(String id) {
        return Optional.ofNullable(sites.get(id));
    }
    
    public List<RomanSite> findByPeriod(Period period) {
        return sites.values().stream()
                .filter(site -> site.getPeriod() == period)
                .toList();
    }
    
    public List<RomanSite> findByProvince(Province province) {
        return sites.values().stream()
                .filter(site -> site.getProvince() == province)
                .toList();
    }
    
    public List<RomanSite> findUnescoSites() {
        return sites.values().stream()
                .filter(RomanSite::isUnescoSite)
                .toList();
    }
    
    public List<RomanSite> search(String query) {
        String lowerQuery = query.toLowerCase();
        return sites.values().stream()
                .filter(site -> 
                    site.getName().toLowerCase().contains(lowerQuery) ||
                    site.getAncientName().toLowerCase().contains(lowerQuery) ||
                    site.getDescription().toLowerCase().contains(lowerQuery) ||
                    site.getModernLocation().toLowerCase().contains(lowerQuery)
                )
                .toList();
    }
}
