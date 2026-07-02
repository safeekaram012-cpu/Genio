package com.genvolt.service;

import com.genvolt.model.Service;
import com.genvolt.model.Service.ServiceStatus;
import com.genvolt.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service Service
 * Business logic layer for Service operations
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@Service
public class ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    /**
     * Get all services
     */
    public List<Service> getAllServices() {
        return serviceRepository.findAll();
    }

    /**
     * Get service by ID
     */
    public Optional<Service> getServiceById(Long id) {
        return serviceRepository.findById(id);
    }

    /**
     * Create new service
     */
    public Service createService(Service service) {
        service.setCreatedAt(LocalDateTime.now());
        service.setUpdatedAt(LocalDateTime.now());
        if (service.getDisplayOrder() == null) {
            service.setDisplayOrder((int) serviceRepository.count() + 1);
        }
        return serviceRepository.save(service);
    }

    /**
     * Update service
     */
    public Service updateService(Long id, Service serviceDetails) {
        Optional<Service> optionalService = serviceRepository.findById(id);
        if (optionalService.isPresent()) {
            Service service = optionalService.get();
            service.setName(serviceDetails.getName());
            service.setDescription(serviceDetails.getDescription());
            service.setDetailedDescription(serviceDetails.getDetailedDescription());
            service.setIcon(serviceDetails.getIcon());
            service.setDisplayOrder(serviceDetails.getDisplayOrder());
            service.setFeatured(serviceDetails.getFeatured());
            service.setStatus(serviceDetails.getStatus());
            service.setUpdatedAt(LocalDateTime.now());
            return serviceRepository.save(service);
        }
        return null;
    }

    /**
     * Delete service
     */
    public boolean deleteService(Long id) {
        if (serviceRepository.existsById(id)) {
            serviceRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Get services by status
     */
    public List<Service> getServicesByStatus(ServiceStatus status) {
        return serviceRepository.findByStatus(status);
    }

    /**
     * Get active services ordered
     */
    public List<Service> getActiveServicesOrdered() {
        return serviceRepository.findActiveServicesOrdered();
    }

    /**
     * Get featured services
     */
    public List<Service> getFeaturedServices() {
        return serviceRepository.findByFeaturedTrueAndStatus(ServiceStatus.ACTIVE);
    }

    /**
     * Search services
     */
    public List<Service> searchServices(String keyword) {
        return serviceRepository.searchServices(keyword);
    }

    /**
     * Update service status
     */
    public Service updateServiceStatus(Long id, ServiceStatus status) {
        Optional<Service> optionalService = serviceRepository.findById(id);
        if (optionalService.isPresent()) {
            Service service = optionalService.get();
            service.setStatus(status);
            service.setUpdatedAt(LocalDateTime.now());
            return serviceRepository.save(service);
        }
        return null;
    }

    /**
     * Toggle featured status
     */
    public Service toggleFeatured(Long id) {
        Optional<Service> optionalService = serviceRepository.findById(id);
        if (optionalService.isPresent()) {
            Service service = optionalService.get();
            service.setFeatured(!service.getFeatured());
            service.setUpdatedAt(LocalDateTime.now());
            return serviceRepository.save(service);
        }
        return null;
    }

    /**
     * Get service statistics
     */
    public long getTotalServices() {
        return serviceRepository.count();
    }

    public long getActiveServicesCount() {
        return serviceRepository.countByStatus(ServiceStatus.ACTIVE);
    }

    public long getFeaturedServicesCount() {
        return serviceRepository.findByFeaturedTrueAndStatus(ServiceStatus.ACTIVE).size();
    }
}
