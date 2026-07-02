package com.genvolt.repository;

import com.genvolt.model.Service;
import com.genvolt.model.Service.ServiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Service Repository
 * Data access layer for Service entity
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {

    /**
     * Find services by status
     */
    List<Service> findByStatus(ServiceStatus status);

    /**
     * Find featured services
     */
    List<Service> findByFeaturedTrueAndStatus(ServiceStatus status);

    /**
     * Find services ordered by display order
     */
    @Query("SELECT s FROM Service s WHERE s.status = 'ACTIVE' ORDER BY s.displayOrder ASC")
    List<Service> findActiveServicesOrdered();

    /**
     * Search services by name or description
     */
    @Query("SELECT s FROM Service s WHERE s.name LIKE %:keyword% OR s.description LIKE %:keyword%")
    List<Service> searchServices(@Param("keyword") String keyword);

    /**
     * Count services by status
     */
    long countByStatus(ServiceStatus status);

    /**
     * Find services by display order
     */
    List<Service> findByDisplayOrder(Integer displayOrder);
}
