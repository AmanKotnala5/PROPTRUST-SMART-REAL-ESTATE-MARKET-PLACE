package com.proptrust.config;

import com.proptrust.entity.*;
import com.proptrust.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final UserRepository userRepository;
    private final AmenityRepository amenityRepository;
    private final StateCostConfigRepository stateConfigRepository;
    private final PropertyRepository propertyRepository;
    private final PropertyVerificationRepository verificationRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           AmenityRepository amenityRepository,
                           StateCostConfigRepository stateConfigRepository,
                           PropertyRepository propertyRepository,
                           PropertyVerificationRepository verificationRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.amenityRepository = amenityRepository;
        this.stateConfigRepository = stateConfigRepository;
        this.propertyRepository = propertyRepository;
        this.verificationRepository = verificationRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        log.info("Checking and seeding PropTrust master initial data...");

        seedAmenities();
        seedStateConfigs();
        seedUsersAndProperties();

        log.info("PropTrust database initialization completed successfully.");
    }

    private void seedAmenities() {
        if (amenityRepository.count() > 0) return;

        List<Amenity> list = List.of(
                new Amenity("Swimming Pool", "bi-water", "Leisure"),
                new Amenity("Fitness Gym", "bi-activity", "Health"),
                new Amenity("24/7 Security & CCTV", "bi-shield-check", "Safety"),
                new Amenity("100% Power Backup", "bi-lightning-charge", "Utility"),
                new Amenity("High-Speed Elevators", "bi-arrow-up-circle", "Convenience"),
                new Amenity("Clubhouse & Community Hall", "bi-building", "Community"),
                new Amenity("Reserved Covered Parking", "bi-car-front", "Parking"),
                new Amenity("High-Speed Wi-Fi", "bi-wifi", "Connectivity"),
                new Amenity("24/7 Corporation Water", "bi-droplet", "Utility"),
                new Amenity("Children's Play Area", "bi-emoji-smile", "Family"),
                new Amenity("Fire Safety System", "bi-fire", "Safety"),
                new Amenity("Central Air Conditioning", "bi-snow", "Comfort"),
                new Amenity("Piped Natural Gas", "bi-fuel-pump", "Utility"),
                new Amenity("Jogging Track & Garden", "bi-tree", "Outdoors"),
                new Amenity("Rooftop Terrace Lounge", "bi-cloud-sun", "Leisure"),
                new Amenity("Daily Housekeeping", "bi-stars", "PG / Service"),
                new Amenity("Homely Meals / Mess", "bi-cup-hot", "PG / Service"),
                new Amenity("Biometric Access", "bi-fingerprint", "Safety")
        );

        amenityRepository.saveAll(list);
        log.info("Seeded {} master amenities", list.size());
    }

    private void seedStateConfigs() {
        if (stateConfigRepository.count() > 0) return;

        List<StateCostConfig> configs = List.of(
                new StateCostConfig("Maharashtra", new BigDecimal("6.0"), new BigDecimal("5.0"), new BigDecimal("5.5"), new BigDecimal("1.0"), new BigDecimal("1.0")),
                new StateCostConfig("Karnataka", new BigDecimal("5.0"), new BigDecimal("3.0"), new BigDecimal("4.0"), new BigDecimal("2.0"), new BigDecimal("1.0")),
                new StateCostConfig("Delhi", new BigDecimal("6.0"), new BigDecimal("4.0"), new BigDecimal("5.0"), new BigDecimal("1.0"), new BigDecimal("1.0")),
                new StateCostConfig("Tamil Nadu", new BigDecimal("7.0"), new BigDecimal("7.0"), new BigDecimal("7.0"), new BigDecimal("4.0"), new BigDecimal("1.5")),
                new StateCostConfig("Telangana", new BigDecimal("6.0"), new BigDecimal("6.0"), new BigDecimal("6.0"), new BigDecimal("1.5"), new BigDecimal("1.0")),
                new StateCostConfig("Uttar Pradesh", new BigDecimal("7.0"), new BigDecimal("6.0"), new BigDecimal("6.5"), new BigDecimal("1.0"), new BigDecimal("1.0")),
                new StateCostConfig("Gujarat", new BigDecimal("4.9"), new BigDecimal("3.9"), new BigDecimal("4.4"), new BigDecimal("1.0"), new BigDecimal("1.0")),
                new StateCostConfig("Rajasthan", new BigDecimal("6.0"), new BigDecimal("5.0"), new BigDecimal("5.5"), new BigDecimal("1.0"), new BigDecimal("1.0")),
                new StateCostConfig("Haryana", new BigDecimal("7.0"), new BigDecimal("5.0"), new BigDecimal("6.0"), new BigDecimal("1.0"), new BigDecimal("1.0")),
                new StateCostConfig("West Bengal", new BigDecimal("6.0"), new BigDecimal("6.0"), new BigDecimal("6.0"), new BigDecimal("1.0"), new BigDecimal("1.0"))
        );

        stateConfigRepository.saveAll(configs);
        log.info("Seeded {} state-specific stamp duty and registration tax configs", configs.size());
    }

    private void seedUsersAndProperties() {
        if (userRepository.count() > 0) return;

        String hashedPw = passwordEncoder.encode("Password@123");

        // 1. Admin
        User admin = new User("Platform Administrator", "admin@proptrust.com", hashedPw, "+91 98765 00001", Role.ADMIN);
        userRepository.save(admin);

        // 2. Owners
        User owner1 = new User("Rajesh Sharma", "owner1@proptrust.com", hashedPw, "+91 98765 11111", Role.OWNER);
        User owner2 = new User("Priya Sundaram", "owner2@proptrust.com", hashedPw, "+91 98765 22222", Role.OWNER);
        userRepository.saveAll(List.of(owner1, owner2));

        // 3. Buyer & Tenant
        User buyer = new User("Vikram Malhotra", "buyer@proptrust.com", hashedPw, "+91 98765 33333", Role.BUYER);
        User tenant = new User("Ananya Deshmukh", "tenant@proptrust.com", hashedPw, "+91 98765 44444", Role.TENANT);
        userRepository.saveAll(List.of(buyer, tenant));

        // Get amenities
        List<Amenity> allAmenities = amenityRepository.findAll();
        Map<String, Amenity> aMap = new HashMap<>();
        allAmenities.forEach(a -> aMap.put(a.getName(), a));

        // Property 1: Pune Baner 3BHK Sale (Verified, Featured)
        Property p1 = new Property();
        p1.setOwner(owner1);
        p1.setTitle("3 BHK Ultra Luxury Skyline Apartment in Baner");
        p1.setDescription("Spectacular 3 BHK high-rise residence featuring panoramic hill views, Italian marble flooring, and smart home automation. Situated in a gated premier enclave in Baner, close to Mumbai-Bangalore Highway and Hinjawadi IT Park.");
        p1.setCategory(PropertyCategory.SALE);
        p1.setPropertyType(PropertyType.APARTMENT);
        p1.setPrice(new BigDecimal("12500000")); // ₹1.25 Cr
        p1.setDepositAmount(BigDecimal.ZERO);
        p1.setMaintenanceCharges(new BigDecimal("4500"));
        p1.setAddress("Tower B, Godrej Horizon, Pan Card Club Road, Baner");
        p1.setSocietyName("Godrej Horizon Enclave");
        p1.setCity("Pune");
        p1.setState("Maharashtra");
        p1.setPincode("411045");
        p1.setLandmark("Near Balewadi High Street");
        p1.setLatitude(18.5590);
        p1.setLongitude(73.7868);
        p1.setBhk(3);
        p1.setBathrooms(3);
        p1.setBalcony(2);
        p1.setCarpetAreaSqft(1650.0);
        p1.setFurnishingStatus(FurnishingStatus.SEMI_FURNISHED);
        p1.setParkingAvailable(ParkingType.BOTH);
        p1.setPropertyStatus(PropertyStatus.READY_TO_MOVE);
        p1.setConstructionYear(2023);
        p1.setReraId("P52100024981");
        p1.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        p1.setFeatured(true);
        p1.setExpiresAt(LocalDateTime.now().plusDays(28));
        p1.addImage(new PropertyImage("https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?auto=format&fit=crop&w=1200&q=80", true));
        p1.addImage(new PropertyImage("https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&w=1200&q=80", false));
        p1.addImage(new PropertyImage("https://images.unsplash.com/photo-1600566753376-12c8ab7fb75b?auto=format&fit=crop&w=1200&q=80", false));
        Set<Amenity> p1Am = new HashSet<>();
        addAmenityIfPresent(p1Am, aMap, "Swimming Pool", "Fitness Gym", "24/7 Security & CCTV", "100% Power Backup", "High-Speed Elevators", "Clubhouse & Community Hall", "Reserved Covered Parking");
        p1.setAmenities(p1Am);
        propertyRepository.save(p1);

        // Verification for p1
        PropertyVerification v1 = new PropertyVerification(p1);
        v1.setVerificationStatus(VerificationStatus.VERIFIED);
        v1.setReraRegistrationNumber(p1.getReraId());
        v1.setAdminNotes("Title deed, 7/12 extract, and MahaRERA project certification reviewed and approved by PropTrust Trust Operations.");
        v1.setReviewedBy(admin);
        v1.setReviewedAt(LocalDateTime.now().minusDays(3));
        v1.setOwnershipDocUrl("/uploads/documents/sample_sale_deed.pdf");
        v1.setIdentityProofUrl("/uploads/documents/sample_pan.pdf");
        v1.setTaxReceiptUrl("/uploads/documents/sample_property_tax.pdf");
        verificationRepository.save(v1);

        // Property 2: Mumbai Bandra 2BHK Sea-Facing (Sale, Verified, Featured)
        Property p2 = new Property();
        p2.setOwner(owner2);
        p2.setTitle("Sea-Facing 2 BHK Designer Suite on Carter Road");
        p2.setDescription("Rare sea-view boutique flat overlooking the Arabian Sea on Carter Road, Bandra West. Modern open layout, custom wooden finishes, and acoustic soundproof windows in one of Mumbai's most prestigious neighbourhoods.");
        p2.setCategory(PropertyCategory.SALE);
        p2.setPropertyType(PropertyType.APARTMENT);
        p2.setPrice(new BigDecimal("38000000")); // ₹3.80 Cr
        p2.setDepositAmount(BigDecimal.ZERO);
        p2.setMaintenanceCharges(new BigDecimal("8000"));
        p2.setAddress("Ocean Breeze Heights, Carter Road, Bandra West");
        p2.setSocietyName("Ocean Breeze CHS");
        p2.setCity("Mumbai");
        p2.setState("Maharashtra");
        p2.setPincode("400050");
        p2.setLandmark("Near Joggers Park");
        p2.setLatitude(19.0607);
        p2.setLongitude(72.8258);
        p2.setBhk(2);
        p2.setBathrooms(2);
        p2.setBalcony(1);
        p2.setCarpetAreaSqft(1050.0);
        p2.setFurnishingStatus(FurnishingStatus.FULLY_FURNISHED);
        p2.setParkingAvailable(ParkingType.FOUR_WHEELER);
        p2.setPropertyStatus(PropertyStatus.READY_TO_MOVE);
        p2.setConstructionYear(2022);
        p2.setReraId("P51800019230");
        p2.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        p2.setFeatured(true);
        p2.setExpiresAt(LocalDateTime.now().plusDays(25));
        p2.addImage(new PropertyImage("https://images.unsplash.com/photo-1512917774080-9991f1c4c750?auto=format&fit=crop&w=1200&q=80", true));
        p2.addImage(new PropertyImage("https://images.unsplash.com/photo-1613977257363-707ba9348227?auto=format&fit=crop&w=1200&q=80", false));
        Set<Amenity> p2Am = new HashSet<>();
        addAmenityIfPresent(p2Am, aMap, "24/7 Security & CCTV", "Central Air Conditioning", "High-Speed Elevators", "Reserved Covered Parking", "Rooftop Terrace Lounge");
        p2.setAmenities(p2Am);
        propertyRepository.save(p2);

        PropertyVerification v2 = new PropertyVerification(p2);
        v2.setVerificationStatus(VerificationStatus.VERIFIED);
        v2.setReraRegistrationNumber(p2.getReraId());
        v2.setAdminNotes("Share certificate, registered conveyance deed, and municipal tax receipts validated.");
        v2.setReviewedBy(admin);
        v2.setReviewedAt(LocalDateTime.now().minusDays(5));
        verificationRepository.save(v2);

        // Property 3: Bangalore Whitefield 3BHK Villa (Sale, Verified)
        Property p3 = new Property();
        p3.setOwner(owner1);
        p3.setTitle("Contemporary 3 BHK Gated Villa with Private Lawn");
        p3.setDescription("Sprawling independent duplex villa with private green garden, double-height ceiling in living hall, and solar power backup. Located 10 minutes from ITPL and international schools.");
        p3.setCategory(PropertyCategory.SALE);
        p3.setPropertyType(PropertyType.VILLA);
        p3.setPrice(new BigDecimal("19500000")); // ₹1.95 Cr
        p3.setDepositAmount(BigDecimal.ZERO);
        p3.setMaintenanceCharges(new BigDecimal("6000"));
        p3.setAddress("Villa 42, Prestige Glenwood, Budigere Cross, Whitefield");
        p3.setSocietyName("Prestige Glenwood");
        p3.setCity("Bangalore");
        p3.setState("Karnataka");
        p3.setPincode("560067");
        p3.setLandmark("Near ITPL Metro Station");
        p3.setLatitude(12.9698);
        p3.setLongitude(77.7499);
        p3.setBhk(3);
        p3.setBathrooms(3);
        p3.setBalcony(3);
        p3.setCarpetAreaSqft(2400.0);
        p3.setFurnishingStatus(FurnishingStatus.SEMI_FURNISHED);
        p3.setParkingAvailable(ParkingType.BOTH);
        p3.setPropertyStatus(PropertyStatus.READY_TO_MOVE);
        p3.setConstructionYear(2023);
        p3.setReraId("PRM/KA/RERA/1251/446/PR/171015/000854");
        p3.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        p3.setFeatured(true);
        p3.setExpiresAt(LocalDateTime.now().plusDays(29));
        p3.addImage(new PropertyImage("https://images.unsplash.com/photo-1613490493576-7fde63acd811?auto=format&fit=crop&w=1200&q=80", true));
        p3.addImage(new PropertyImage("https://images.unsplash.com/photo-1600585154526-990dced4db0d?auto=format&fit=crop&w=1200&q=80", false));
        Set<Amenity> p3Am = new HashSet<>();
        addAmenityIfPresent(p3Am, aMap, "Swimming Pool", "Fitness Gym", "Clubhouse & Community Hall", "Children's Play Area", "Jogging Track & Garden", "Reserved Covered Parking");
        p3.setAmenities(p3Am);
        propertyRepository.save(p3);

        PropertyVerification v3 = new PropertyVerification(p3);
        v3.setVerificationStatus(VerificationStatus.VERIFIED);
        v3.setReraRegistrationNumber(p3.getReraId());
        v3.setAdminNotes("Karnataka RERA clearance and BDA Katha A documentation validated.");
        v3.setReviewedBy(admin);
        v3.setReviewedAt(LocalDateTime.now().minusDays(2));
        verificationRepository.save(v3);

        // Property 4: Hyderabad Hitec City 2BHK Rent (Rent, Verified)
        Property p4 = new Property();
        p4.setOwner(owner2);
        p4.setTitle("Fully Furnished 2 BHK High-Floor Flat in Hitec City");
        p4.setDescription("Beautifully furnished 2 BHK apartment with modular kitchen, LG inverter appliances, 65-inch 4K TV, and dedicated work-from-home study desk. 5 minutes from Cyber Towers and Mindspace.");
        p4.setCategory(PropertyCategory.RENT);
        p4.setPropertyType(PropertyType.APARTMENT);
        p4.setPrice(new BigDecimal("42000")); // ₹42,000 / month
        p4.setDepositAmount(new BigDecimal("120000")); // ₹1.2 Lakhs
        p4.setMaintenanceCharges(new BigDecimal("3500"));
        p4.setAddress("Tower 4, My Home Bhooja, Silpa Gram Craft Village, Hitec City");
        p4.setSocietyName("My Home Bhooja");
        p4.setCity("Hyderabad");
        p4.setState("Telangana");
        p4.setPincode("500081");
        p4.setLandmark("Opposite Bio-Diversity Park");
        p4.setLatitude(17.4399);
        p4.setLongitude(78.3800);
        p4.setBhk(2);
        p4.setBathrooms(2);
        p4.setBalcony(1);
        p4.setCarpetAreaSqft(1250.0);
        p4.setFurnishingStatus(FurnishingStatus.FULLY_FURNISHED);
        p4.setParkingAvailable(ParkingType.BOTH);
        p4.setPropertyStatus(PropertyStatus.READY_TO_MOVE);
        p4.setConstructionYear(2021);
        p4.setReraId("P02400000492");
        p4.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        p4.setExpiresAt(LocalDateTime.now().plusDays(24));
        p4.addImage(new PropertyImage("https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?auto=format&fit=crop&w=1200&q=80", true));
        p4.addImage(new PropertyImage("https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?auto=format&fit=crop&w=1200&q=80", false));
        Set<Amenity> p4Am = new HashSet<>();
        addAmenityIfPresent(p4Am, aMap, "High-Speed Wi-Fi", "Swimming Pool", "Fitness Gym", "24/7 Security & CCTV", "100% Power Backup", "High-Speed Elevators");
        p4.setAmenities(p4Am);
        propertyRepository.save(p4);

        PropertyVerification v4 = new PropertyVerification(p4);
        v4.setVerificationStatus(VerificationStatus.VERIFIED);
        v4.setAdminNotes("Owner registered lease agreement and electricity bill verified.");
        v4.setReviewedBy(admin);
        v4.setReviewedAt(LocalDateTime.now().minusDays(1));
        verificationRepository.save(v4);

        // Property 5: Bangalore Koramangala 1BHK Rent (Rent, Pending Verification)
        Property p5 = new Property();
        p5.setOwner(owner1);
        p5.setTitle("1 BHK Quiet Studio Apartment in Koramangala 4th Block");
        p5.setDescription("Compact, tranquil 1 BHK with separate kitchenette, high-speed fiber internet, and green balcony. Located in prime Koramangala near Sony World Junction, walking distance to cafes and co-working hubs.");
        p5.setCategory(PropertyCategory.RENT);
        p5.setPropertyType(PropertyType.APARTMENT);
        p5.setPrice(new BigDecimal("24000")); // ₹24,000 / month
        p5.setDepositAmount(new BigDecimal("70000"));
        p5.setMaintenanceCharges(new BigDecimal("1500"));
        p5.setAddress("14th Main, 4th Block, Koramangala");
        p5.setSocietyName("Green Meadows Residency");
        p5.setCity("Bangalore");
        p5.setState("Karnataka");
        p5.setPincode("560034");
        p5.setLandmark("Near Sony Signal & Cult.fit");
        p5.setLatitude(12.9352);
        p5.setLongitude(77.6245);
        p5.setBhk(1);
        p5.setBathrooms(1);
        p5.setBalcony(1);
        p5.setCarpetAreaSqft(620.0);
        p5.setFurnishingStatus(FurnishingStatus.SEMI_FURNISHED);
        p5.setParkingAvailable(ParkingType.TWO_WHEELER);
        p5.setPropertyStatus(PropertyStatus.READY_TO_MOVE);
        p5.setConstructionYear(2020);
        p5.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        p5.setExpiresAt(LocalDateTime.now().plusDays(20));
        p5.addImage(new PropertyImage("https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&w=1200&q=80", true));
        Set<Amenity> p5Am = new HashSet<>();
        addAmenityIfPresent(p5Am, aMap, "High-Speed Wi-Fi", "24/7 Security & CCTV", "24/7 Corporation Water");
        p5.setAmenities(p5Am);
        propertyRepository.save(p5);

        PropertyVerification v5 = new PropertyVerification(p5);
        v5.setVerificationStatus(VerificationStatus.PENDING_VERIFICATION);
        verificationRepository.save(v5);

        // Property 6: Pune Viman Nagar Executive PG (PG, Verified)
        Property p6 = new Property();
        p6.setOwner(owner2);
        p6.setTitle("Executive Single AC PG with Meals in Viman Nagar");
        p6.setDescription("Premium single-occupancy air-conditioned private room in upscale co-living house. Includes 3 daily home-style buffet meals, daily housekeeping, 300 Mbps Wi-Fi, laundry, and power backup. Ideal for IT pros and Symbiosis students.");
        p6.setCategory(PropertyCategory.PG);
        p6.setPropertyType(PropertyType.PG_ROOM);
        p6.setPrice(new BigDecimal("16500")); // ₹16,500 / month (includes meals)
        p6.setDepositAmount(new BigDecimal("25000"));
        p6.setMaintenanceCharges(BigDecimal.ZERO);
        p6.setAddress("Row House 8, Clover Park, Viman Nagar");
        p6.setSocietyName("Clover Park Enclave");
        p6.setCity("Pune");
        p6.setState("Maharashtra");
        p6.setPincode("411014");
        p6.setLandmark("Near Phoenix Marketcity & Symbiosis");
        p6.setLatitude(18.5679);
        p6.setLongitude(73.9143);
        p6.setBhk(1);
        p6.setBathrooms(1);
        p6.setBalcony(1);
        p6.setCarpetAreaSqft(320.0);
        p6.setFurnishingStatus(FurnishingStatus.FULLY_FURNISHED);
        p6.setParkingAvailable(ParkingType.TWO_WHEELER);
        p6.setPropertyStatus(PropertyStatus.READY_TO_MOVE);
        p6.setConstructionYear(2021);
        p6.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        p6.setFeatured(true);
        p6.setExpiresAt(LocalDateTime.now().plusDays(27));
        p6.addImage(new PropertyImage("https://images.unsplash.com/photo-1598928506311-c55ded91a20c?auto=format&fit=crop&w=1200&q=80", true));
        p6.addImage(new PropertyImage("https://images.unsplash.com/photo-1554995207-c18c203602cb?auto=format&fit=crop&w=1200&q=80", false));
        Set<Amenity> p6Am = new HashSet<>();
        addAmenityIfPresent(p6Am, aMap, "High-Speed Wi-Fi", "Daily Housekeeping", "Homely Meals / Mess", "Central Air Conditioning", "24/7 Security & CCTV", "100% Power Backup", "Biometric Access");
        p6.setAmenities(p6Am);
        propertyRepository.save(p6);

        PropertyVerification v6 = new PropertyVerification(p6);
        v6.setVerificationStatus(VerificationStatus.VERIFIED);
        v6.setAdminNotes("Premises lease, commercial tax permit, and local police verification cleared.");
        v6.setReviewedBy(admin);
        v6.setReviewedAt(LocalDateTime.now().minusDays(4));
        verificationRepository.save(v6);

        // Property 7: Bangalore Indiranagar Co-Living PG (PG, Verified)
        Property p7 = new Property();
        p7.setOwner(owner1);
        p7.setTitle("Urban Co-Living Twin Suite in Indiranagar 100ft Road");
        p7.setDescription("High-energy co-living suite on 100ft Road, Indiranagar. Includes twin beds with memory foam mattresses, attached modern washroom, community gaming zone, PlayStation 5 lounge, and rooftop cafeteria.");
        p7.setCategory(PropertyCategory.PG);
        p7.setPropertyType(PropertyType.PG_ROOM);
        p7.setPrice(new BigDecimal("12000")); // ₹12,000 / month
        p7.setDepositAmount(new BigDecimal("20000"));
        p7.setMaintenanceCharges(BigDecimal.ZERO);
        p7.setAddress("12th Main, Near 100 Feet Road, HAL 2nd Stage, Indiranagar");
        p7.setSocietyName("Indiranagar Urban Living");
        p7.setCity("Bangalore");
        p7.setState("Karnataka");
        p7.setPincode("560038");
        p7.setLandmark("Near Toit Brewpub");
        p7.setLatitude(12.9784);
        p7.setLongitude(77.6408);
        p7.setBhk(1);
        p7.setBathrooms(1);
        p7.setBalcony(1);
        p7.setCarpetAreaSqft(360.0);
        p7.setFurnishingStatus(FurnishingStatus.FULLY_FURNISHED);
        p7.setParkingAvailable(ParkingType.TWO_WHEELER);
        p7.setPropertyStatus(PropertyStatus.READY_TO_MOVE);
        p7.setConstructionYear(2022);
        p7.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        p7.setExpiresAt(LocalDateTime.now().plusDays(26));
        p7.addImage(new PropertyImage("https://images.unsplash.com/photo-1586023492125-27b2c045efd7?auto=format&fit=crop&w=1200&q=80", true));
        Set<Amenity> p7Am = new HashSet<>();
        addAmenityIfPresent(p7Am, aMap, "High-Speed Wi-Fi", "Daily Housekeeping", "Homely Meals / Mess", "Rooftop Terrace Lounge", "24/7 Security & CCTV");
        p7.setAmenities(p7Am);
        propertyRepository.save(p7);

        PropertyVerification v7 = new PropertyVerification(p7);
        v7.setVerificationStatus(VerificationStatus.VERIFIED);
        v7.setAdminNotes("Owner identity proof and municipal registration validated.");
        v7.setReviewedBy(admin);
        v7.setReviewedAt(LocalDateTime.now().minusDays(2));
        verificationRepository.save(v7);

        log.info("Seeded demo properties with high-resolution images, verification status, and amenities");
    }

    private void addAmenityIfPresent(Set<Amenity> target, Map<String, Amenity> source, String... names) {
        for (String name : names) {
            Amenity a = source.get(name);
            if (a != null) {
                target.add(a);
            }
        }
    }
}
