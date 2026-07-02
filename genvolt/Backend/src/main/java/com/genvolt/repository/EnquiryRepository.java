package com.genvolt.repository;

import com.genvolt.model.Enquiry;
import com.genvolt.model.Enquiry.EnquiryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Enquiry Repository
 * Data access layer for Enquiry entity
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@Repository
public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {

    /**
     * Find enquiries by status
     */
    List<Enquiry> findByStatus(EnquiryStatus status);

    /**
     * Find enquiries by email
     */
    Enquiry findByEmail(String email);

    /**
     * Find enquiries created between dates
     */
    List<Enquiry> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Find enquiries by service
     */
    List<Enquiry> findByService(String service);

    /**
     * Count enquiries by status
     */
    long countByStatus(EnquiryStatus status);

    /**
     * Search enquiries by name or email
     */
    @Query("SELECT e FROM Enquiry e WHERE e.name LIKE %:keyword% OR e.email LIKE %:keyword%")
    List<Enquiry> searchEnquiries(@Param("keyword") String keyword);

    /**
     * Find recent enquiries
     */
    @Query("SELECT e FROM Enquiry e ORDER BY e.createdAt DESC")
    List<Enquiry> findRecentEnquiries();
}
