package com.bhagya.inventory.repository;

import com.bhagya.inventory.model.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {

    List<ServiceRequest> findByStatus(ServiceRequest.RequestStatus status);

    List<ServiceRequest> findByRequesterName(String requesterName);

    List<ServiceRequest> findByPriority(ServiceRequest.Priority priority);
}
