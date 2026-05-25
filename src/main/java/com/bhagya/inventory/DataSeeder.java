package com.bhagya.inventory;

import com.bhagya.inventory.model.Asset;
import com.bhagya.inventory.model.ServiceRequest;
import com.bhagya.inventory.repository.AssetRepository;
import com.bhagya.inventory.repository.ServiceRequestRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(AssetRepository assetRepo, ServiceRequestRepository srRepo) {
        return args -> {
            // Seed Assets
            Asset a1 = new Asset(null, "Dell Latitude 5540", "LAPTOP", "SN-DL-001",
                    Asset.AssetStatus.ASSIGNED, "Bhagya Sri", "Pune Office - Floor 2",
                    LocalDateTime.of(2023, 6, 1, 0, 0), null, null);

            Asset a2 = new Asset(null, "HP ProLiant DL380", "SERVER", "SN-HP-002",
                    Asset.AssetStatus.AVAILABLE, null, "Data Center - Rack 4",
                    LocalDateTime.of(2022, 3, 15, 0, 0), null, null);

            Asset a3 = new Asset(null, "LG UltraWide Monitor 34\"", "MONITOR", "SN-LG-003",
                    Asset.AssetStatus.UNDER_MAINTENANCE, "IT Dept", "Storage Room",
                    LocalDateTime.of(2021, 11, 20, 0, 0), null, null);

            Asset a4 = new Asset(null, "Cisco Catalyst Switch", "NETWORK_DEVICE", "SN-CS-004",
                    Asset.AssetStatus.AVAILABLE, null, "Server Room",
                    LocalDateTime.of(2023, 1, 10, 0, 0), null, null);

            assetRepo.save(a1);
            assetRepo.save(a2);
            assetRepo.save(a3);
            assetRepo.save(a4);

            // Seed Service Requests
            ServiceRequest sr1 = new ServiceRequest(null, "Laptop screen flickering",
                    "The screen on Dell Latitude SN-DL-001 flickers intermittently during use.",
                    "Bhagya Sri", ServiceRequest.Priority.HIGH,
                    ServiceRequest.RequestStatus.OPEN, 1L, null, null, null, null, null);

            ServiceRequest sr2 = new ServiceRequest(null, "Request new laptop",
                    "Need a new laptop for onboarding of new team member joining next week.",
                    "HR Department", ServiceRequest.Priority.MEDIUM,
                    ServiceRequest.RequestStatus.IN_PROGRESS, null, "IT Admin", null, null, null, null);

            ServiceRequest sr3 = new ServiceRequest(null, "Monitor not displaying",
                    "LG monitor SN-LG-003 stopped working after power outage.",
                    "IT Dept", ServiceRequest.Priority.CRITICAL,
                    ServiceRequest.RequestStatus.RESOLVED, 3L, "Technician Ravi",
                    "Replaced power adapter. Monitor is functional.", null, null, null);

            srRepo.save(sr1);
            srRepo.save(sr2);
            srRepo.save(sr3);

            System.out.println("✅ Sample data seeded: 4 assets, 3 service requests");
        };
    }
}
