package com.bhagya.inventory.repository;

import com.bhagya.inventory.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByStatus(Asset.AssetStatus status);

    List<Asset> findByType(String type);

    Optional<Asset> findBySerialNumber(String serialNumber);

    List<Asset> findByAssignedTo(String assignedTo);
}
