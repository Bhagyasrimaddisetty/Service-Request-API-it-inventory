package com.bhagya.inventory.controller;

import com.bhagya.inventory.model.Asset;
import com.bhagya.inventory.service.AssetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
@Tag(name = "Asset Management", description = "Endpoints for managing IT assets (laptops, servers, etc.)")
public class AssetController {

    @Autowired
    private AssetService assetService;

    @GetMapping
    @Operation(summary = "Get all assets", description = "Returns a list of all IT assets in the inventory")
    public ResponseEntity<List<Asset>> getAllAssets() {
        return ResponseEntity.ok(assetService.getAllAssets());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get asset by ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Asset found"),
        @ApiResponse(responseCode = "404", description = "Asset not found")
    })
    public ResponseEntity<Asset> getAssetById(
            @Parameter(description = "Asset ID") @PathVariable Long id) {
        return assetService.getAssetById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a new asset", description = "Adds a new IT asset to the inventory")
    @ApiResponse(responseCode = "201", description = "Asset created successfully")
    public ResponseEntity<Asset> createAsset(@Valid @RequestBody Asset asset) {
        Asset created = assetService.createAsset(asset);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing asset")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Asset updated"),
        @ApiResponse(responseCode = "404", description = "Asset not found")
    })
    public ResponseEntity<Asset> updateAsset(
            @PathVariable Long id,
            @Valid @RequestBody Asset asset) {
        return assetService.updateAsset(id, asset)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an asset")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Asset deleted"),
        @ApiResponse(responseCode = "404", description = "Asset not found")
    })
    public ResponseEntity<Void> deleteAsset(@PathVariable Long id) {
        return assetService.deleteAsset(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get assets by status", description = "Filter assets: AVAILABLE, ASSIGNED, UNDER_MAINTENANCE, DECOMMISSIONED")
    public ResponseEntity<List<Asset>> getByStatus(@PathVariable Asset.AssetStatus status) {
        return ResponseEntity.ok(assetService.getAssetsByStatus(status));
    }

    @GetMapping("/type/{type}")
    @Operation(summary = "Get assets by type", description = "Filter by type: LAPTOP, SERVER, MONITOR, PRINTER etc.")
    public ResponseEntity<List<Asset>> getByType(@PathVariable String type) {
        return ResponseEntity.ok(assetService.getAssetsByType(type));
    }

    @GetMapping("/assigned/{employeeName}")
    @Operation(summary = "Get assets assigned to an employee")
    public ResponseEntity<List<Asset>> getByEmployee(@PathVariable String employeeName) {
        return ResponseEntity.ok(assetService.getAssetsByEmployee(employeeName));
    }
}
