package com.bhagya.inventory.service;

import com.bhagya.inventory.model.ServiceRequest;
import com.bhagya.inventory.repository.ServiceRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ServiceRequestService {

    @Autowired
    private ServiceRequestRepository serviceRequestRepository;

    public List<ServiceRequest> getAllRequests() {
        return serviceRequestRepository.findAll();
    }

    public Optional<ServiceRequest> getRequestById(Long id) {
        return serviceRequestRepository.findById(id);
    }

    public ServiceRequest createRequest(ServiceRequest request) {
        return serviceRequestRepository.save(request);
    }

    public Optional<ServiceRequest> updateRequest(Long id, ServiceRequest updated) {
        return serviceRequestRepository.findById(id).map(existing -> {
            existing.setTitle(updated.getTitle());
            existing.setDescription(updated.getDescription());
            existing.setPriority(updated.getPriority());
            existing.setStatus(updated.getStatus());
            existing.setResolvedBy(updated.getResolvedBy());
            existing.setResolutionNotes(updated.getResolutionNotes());
            if (updated.getStatus() == ServiceRequest.RequestStatus.RESOLVED) {
                existing.setResolvedAt(LocalDateTime.now());
            }
            return serviceRequestRepository.save(existing);
        });
    }

    public boolean deleteRequest(Long id) {
        if (serviceRequestRepository.existsById(id)) {
            serviceRequestRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<ServiceRequest> getRequestsByStatus(ServiceRequest.RequestStatus status) {
        return serviceRequestRepository.findByStatus(status);
    }

    public List<ServiceRequest> getRequestsByPriority(ServiceRequest.Priority priority) {
        return serviceRequestRepository.findByPriority(priority);
    }
}
