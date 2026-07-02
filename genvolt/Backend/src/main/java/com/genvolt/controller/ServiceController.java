package com.genvolt.controller;

import com.genvolt.model.Service;
import com.genvolt.model.Service.ServiceStatus;
import com.genvolt.service.ServiceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Service Controller
 * REST API endpoints for Service management
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@RestController
@RequestMapping("/services")
@CrossOrigin(origins = "*")
public class ServiceController {

    @Autowired
    private ServiceService serviceService;

    /**
     * Get all services
     * GET /api/services
     */
    @GetMapping
    public ResponseEntity<List<Service>> getAllServices() {
        List<Service> services = serviceService.getAllServices();
        return ResponseEntity.ok(services);
    }

    /**
     * Get service by ID
     * GET /api/services/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Service> getServiceById(@PathVariable Long id) {
        return serviceService.getServiceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Create new service
     * POST /api/services
     */
    @PostMapping
    public ResponseEntity<Service> createService(@Valid @RequestBody Service service) {
        Service createdService = serviceService.createService(service);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdService);
    }

    /**
     * Update service
     * PUT /api/services/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Service> updateService(
            @PathVariable Long id,
            @Valid @RequestBody Service service) {
        Service updatedService = serviceService.updateService(id, service);
        if (updatedService != null) {
            return ResponseEntity.ok(updatedService);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Delete service
     * DELETE /api/services/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        boolean deleted = serviceService.deleteService(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Get services by status
     * GET /api/services/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Service>> getServicesByStatus(@PathVariable ServiceStatus status) {
        List<Service> services = serviceService.getServicesByStatus(status);
        return ResponseEntity.ok(services);
    }

    /**
     * Get active services ordered
     * GET /api/services/active
     */
    @GetMapping("/active")
    public ResponseEntity<List<Service>> getActiveServicesOrdered() {
        List<Service> services = serviceService.getActiveServicesOrdered();
        return ResponseEntity.ok(services);
    }

    /**
     * Get featured services
     * GET /api/services/featured
     */
    @GetMapping("/featured")
    public ResponseEntity<List<Service>> getFeaturedServices() {
        List<Service> services = serviceService.getFeaturedServices();
        return ResponseEntity.ok(services);
    }

    /**
     * Search services
     * GET /api/services/search?keyword={keyword}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Service>> searchServices(@RequestParam String keyword) {
        List<Service> services = serviceService.searchServices(keyword);
        return ResponseEntity.ok(services);
    }

    /**
     * Update service status
     * PATCH /api/services/{id}/status
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Service> updateServiceStatus(
            @PathVariable Long id,
            @RequestParam ServiceStatus status) {
        Service updatedService = serviceService.updateServiceStatus(id, status);
        if (updatedService != null) {
            return ResponseEntity.ok(updatedService);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Toggle featured status
     * PATCH /api/services/{id}/featured
     */
    @PatchMapping("/{id}/featured")
    public ResponseEntity<Service> toggleFeatured(@PathVariable Long id) {
        Service updatedService = serviceService.toggleFeatured(id);
        if (updatedService != null) {
            return ResponseEntity.ok(updatedService);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Get service statistics
     * GET /api/services/statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<ServiceStatistics> getStatistics() {
        ServiceStatistics stats = new ServiceStatistics(
                serviceService.getTotalServices(),
                serviceService.getActiveServicesCount(),
                serviceService.getFeaturedServicesCount()
        );
        return ResponseEntity.ok(stats);
    }

    /**
     * Statistics DTO
     */
    record ServiceStatistics(
            long total,
            long active,
            long featured
    ) {}
}
