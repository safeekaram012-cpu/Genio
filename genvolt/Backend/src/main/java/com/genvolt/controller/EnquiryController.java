package com.genvolt.controller;

import com.genvolt.model.Enquiry;
import com.genvolt.model.Enquiry.EnquiryStatus;
import com.genvolt.service.EnquiryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Enquiry Controller
 * REST API endpoints for Enquiry management
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@RestController
@RequestMapping("/enquiries")
@CrossOrigin(origins = "*")
public class EnquiryController {

    @Autowired
    private EnquiryService enquiryService;

    /**
     * Get all enquiries
     * GET /api/enquiries
     */
    @GetMapping
    public ResponseEntity<List<Enquiry>> getAllEnquiries() {
        List<Enquiry> enquiries = enquiryService.getAllEnquiries();
        return ResponseEntity.ok(enquiries);
    }

    /**
     * Get enquiry by ID
     * GET /api/enquiries/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Enquiry> getEnquiryById(@PathVariable Long id) {
        return enquiryService.getEnquiryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Create new enquiry
     * POST /api/enquiries
     */
    @PostMapping
    public ResponseEntity<Enquiry> createEnquiry(@Valid @RequestBody Enquiry enquiry) {
        Enquiry createdEnquiry = enquiryService.createEnquiry(enquiry);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEnquiry);
    }

    /**
     * Update enquiry
     * PUT /api/enquiries/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Enquiry> updateEnquiry(
            @PathVariable Long id,
            @Valid @RequestBody Enquiry enquiry) {
        Enquiry updatedEnquiry = enquiryService.updateEnquiry(id, enquiry);
        if (updatedEnquiry != null) {
            return ResponseEntity.ok(updatedEnquiry);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Delete enquiry
     * DELETE /api/enquiries/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnquiry(@PathVariable Long id) {
        boolean deleted = enquiryService.deleteEnquiry(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Get enquiries by status
     * GET /api/enquiries/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Enquiry>> getEnquiriesByStatus(@PathVariable EnquiryStatus status) {
        List<Enquiry> enquiries = enquiryService.getEnquiriesByStatus(status);
        return ResponseEntity.ok(enquiries);
    }

    /**
     * Update enquiry status
     * PATCH /api/enquiries/{id}/status
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Enquiry> updateEnquiryStatus(
            @PathVariable Long id,
            @RequestParam EnquiryStatus status) {
        Enquiry updatedEnquiry = enquiryService.updateEnquiryStatus(id, status);
        if (updatedEnquiry != null) {
            return ResponseEntity.ok(updatedEnquiry);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Search enquiries
     * GET /api/enquiries/search?keyword={keyword}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Enquiry>> searchEnquiries(@RequestParam String keyword) {
        List<Enquiry> enquiries = enquiryService.searchEnquiries(keyword);
        return ResponseEntity.ok(enquiries);
    }

    /**
     * Get recent enquiries
     * GET /api/enquiries/recent
     */
    @GetMapping("/recent")
    public ResponseEntity<List<Enquiry>> getRecentEnquiries() {
        List<Enquiry> enquiries = enquiryService.getRecentEnquiries();
        return ResponseEntity.ok(enquiries);
    }

    /**
     * Get enquiries by service
     * GET /api/enquiries/service/{service}
     */
    @GetMapping("/service/{service}")
    public ResponseEntity<List<Enquiry>> getEnquiriesByService(@PathVariable String service) {
        List<Enquiry> enquiries = enquiryService.getEnquiriesByService(service);
        return ResponseEntity.ok(enquiries);
    }

    /**
     * Get enquiry statistics
     * GET /api/enquiries/statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<EnquiryStatistics> getStatistics() {
        EnquiryStatistics stats = new EnquiryStatistics(
                enquiryService.getTotalEnquiries(),
                enquiryService.getPendingEnquiries(),
                enquiryService.getInProgressEnquiries(),
                enquiryService.getCompletedEnquiries()
        );
        return ResponseEntity.ok(stats);
    }

    /**
     * Statistics DTO
     */
    record EnquiryStatistics(
            long total,
            long pending,
            long inProgress,
            long completed
    ) {}
}
