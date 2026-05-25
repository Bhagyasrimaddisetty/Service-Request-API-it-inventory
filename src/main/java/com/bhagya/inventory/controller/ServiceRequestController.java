package com.bhagya.inventory.controller;

import com.bhagya.inventory.model.ServiceRequest;
import com.bhagya.inventory.service.ServiceRequestService;
import io.swagger.v3.oas.annotations.Operation;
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
@RequestMapping("/api/service-requests")
@Tag(name = "Service Request Management", description = "Endpoints for IT service request ticketing")
public class ServiceRequestController {

    @Autowired
    private ServiceRequestService serviceRequestService;

    @GetMapping
    @Operation(summary = "Get all service requests")
    public ResponseEntity<List<ServiceRequest>> getAllRequests() {
        return ResponseEntity.ok(serviceRequestService.getAllRequests());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get service request by ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Request found"),
        @ApiResponse(responseCode = "404", description = "Request not found")
    })
    public ResponseEntity<ServiceRequest> getRequestById(@PathVariable Long id) {
        return serviceRequestService.getRequestById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a new service request", description = "Raise a new IT support ticket")
    @ApiResponse(responseCode = "201", description = "Service request created")
    public ResponseEntity<ServiceRequest> createRequest(@Valid @RequestBody ServiceRequest request) {
        ServiceRequest created = serviceRequestService.createRequest(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a service request", description = "Update status, resolution notes, or assignee")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Request updated"),
        @ApiResponse(responseCode = "404", description = "Request not found")
    })
    public ResponseEntity<ServiceRequest> updateRequest(
            @PathVariable Long id,
            @Valid @RequestBody ServiceRequest request) {
        return serviceRequestService.updateRequest(id, request)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a service request")
    public ResponseEntity<Void> deleteRequest(@PathVariable Long id) {
        return serviceRequestService.deleteRequest(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get requests by status", description = "Filter: OPEN, IN_PROGRESS, RESOLVED, CLOSED")
    public ResponseEntity<List<ServiceRequest>> getByStatus(
            @PathVariable ServiceRequest.RequestStatus status) {
        return ResponseEntity.ok(serviceRequestService.getRequestsByStatus(status));
    }

    @GetMapping("/priority/{priority}")
    @Operation(summary = "Get requests by priority", description = "Filter: LOW, MEDIUM, HIGH, CRITICAL")
    public ResponseEntity<List<ServiceRequest>> getByPriority(
            @PathVariable ServiceRequest.Priority priority) {
        return ResponseEntity.ok(serviceRequestService.getRequestsByPriority(priority));
    }
}
