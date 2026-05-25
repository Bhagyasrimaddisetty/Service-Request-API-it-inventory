package com.bhagya.inventory;

import com.bhagya.inventory.model.Asset;
import com.bhagya.inventory.repository.AssetRepository;
import com.bhagya.inventory.service.AssetService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AssetServiceTest {

    @Mock
    private AssetRepository assetRepository;

    @InjectMocks
    private AssetService assetService;

    @Test
    void testGetAllAssets_returnsListOfAssets() {
        Asset asset = new Asset();
        asset.setName("Test Laptop");
        asset.setType("LAPTOP");
        asset.setStatus(Asset.AssetStatus.AVAILABLE);

        when(assetRepository.findAll()).thenReturn(List.of(asset));

        List<Asset> result = assetService.getAllAssets();

        assertEquals(1, result.size());
        assertEquals("Test Laptop", result.get(0).getName());
        verify(assetRepository, times(1)).findAll();
    }

    @Test
    void testGetAssetById_found() {
        Asset asset = new Asset();
        asset.setId(1L);
        asset.setName("Server");

        when(assetRepository.findById(1L)).thenReturn(Optional.of(asset));

        Optional<Asset> result = assetService.getAssetById(1L);

        assertTrue(result.isPresent());
        assertEquals("Server", result.get().getName());
    }

    @Test
    void testGetAssetById_notFound() {
        when(assetRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Asset> result = assetService.getAssetById(99L);

        assertFalse(result.isPresent());
    }

    @Test
    void testDeleteAsset_existingId_returnsTrue() {
        when(assetRepository.existsById(1L)).thenReturn(true);
        doNothing().when(assetRepository).deleteById(1L);

        boolean deleted = assetService.deleteAsset(1L);

        assertTrue(deleted);
        verify(assetRepository).deleteById(1L);
    }

    @Test
    void testDeleteAsset_nonExistingId_returnsFalse() {
        when(assetRepository.existsById(99L)).thenReturn(false);

        boolean deleted = assetService.deleteAsset(99L);

        assertFalse(deleted);
        verify(assetRepository, never()).deleteById(any());
    }
}
