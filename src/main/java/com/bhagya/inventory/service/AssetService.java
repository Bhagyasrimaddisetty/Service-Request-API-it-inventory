package com.bhagya.inventory.service;

import com.bhagya.inventory.model.Asset;
import com.bhagya.inventory.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssetService {

    @Autowired
    private AssetRepository assetRepository;

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Optional<Asset> getAssetById(Long id) {
        return assetRepository.findById(id);
    }

    public Asset createAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    public Optional<Asset> updateAsset(Long id, Asset updatedAsset) {
        return assetRepository.findById(id).map(existing -> {
            existing.setName(updatedAsset.getName());
            existing.setType(updatedAsset.getType());
            existing.setStatus(updatedAsset.getStatus());
            existing.setAssignedTo(updatedAsset.getAssignedTo());
            existing.setLocation(updatedAsset.getLocation());
            return assetRepository.save(existing);
        });
    }

    public boolean deleteAsset(Long id) {
        if (assetRepository.existsById(id)) {
            assetRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Asset> getAssetsByStatus(Asset.AssetStatus status) {
        return assetRepository.findByStatus(status);
    }

    public List<Asset> getAssetsByType(String type) {
        return assetRepository.findByType(type);
    }

    public List<Asset> getAssetsByEmployee(String employeeName) {
        return assetRepository.findByAssignedTo(employeeName);
    }
}
