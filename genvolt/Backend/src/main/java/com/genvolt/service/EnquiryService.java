package com.genvolt.service;

import com.genvolt.model.Enquiry;
import com.genvolt.model.Enquiry.EnquiryStatus;
import com.genvolt.repository.EnquiryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Enquiry Service
 * Business logic layer for Enquiry operations
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@Service
public class EnquiryService {

    @Autowired
    private EnquiryRepository enquiryRepository;

    /**
     * Get all enquiries
     */
    public List<Enquiry> getAllEnquiries() {
        return enquiryRepository.findAll();
    }

    /**
     * Get enquiry by ID
     */
    public Optional<Enquiry> getEnquiryById(Long id) {
        return enquiryRepository.findById(id);
    }

    /**
     * Create new enquiry
     */
    public Enquiry createEnquiry(Enquiry enquiry) {
        enquiry.setStatus(EnquiryStatus.PENDING);
        enquiry.setCreatedAt(LocalDateTime.now());
        enquiry.setUpdatedAt(LocalDateTime.now());
        return enquiryRepository.save(enquiry);
    }

    /**
     * Update enquiry
     */
    public Enquiry updateEnquiry(Long id, Enquiry enquiryDetails) {
        Optional<Enquiry> optionalEnquiry = enquiryRepository.findById(id);
        if (optionalEnquiry.isPresent()) {
            Enquiry enquiry = optionalEnquiry.get();
            enquiry.setName(enquiryDetails.getName());
            enquiry.setEmail(enquiryDetails.getEmail());
            enquiry.setPhone(enquiryDetails.getPhone());
            enquiry.setCompany(enquiryDetails.getCompany());
            enquiry.setService(enquiryDetails.getService());
            enquiry.setMessage(enquiryDetails.getMessage());
            enquiry.setStatus(enquiryDetails.getStatus());
            enquiry.setUpdatedAt(LocalDateTime.now());
            return enquiryRepository.save(enquiry);
        }
        return null;
    }

    /**
     * Delete enquiry
     */
    public boolean deleteEnquiry(Long id) {
        if (enquiryRepository.existsById(id)) {
            enquiryRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Get enquiries by status
     */
    public List<Enquiry> getEnquiriesByStatus(EnquiryStatus status) {
        return enquiryRepository.findByStatus(status);
    }

    /**
     * Update enquiry status
     */
    public Enquiry updateEnquiryStatus(Long id, EnquiryStatus status) {
        Optional<Enquiry> optionalEnquiry = enquiryRepository.findById(id);
        if (optionalEnquiry.isPresent()) {
            Enquiry enquiry = optionalEnquiry.get();
            enquiry.setStatus(status);
            enquiry.setUpdatedAt(LocalDateTime.now());
            return enquiryRepository.save(enquiry);
        }
        return null;
    }

    /**
     * Search enquiries
     */
    public List<Enquiry> searchEnquiries(String keyword) {
        return enquiryRepository.searchEnquiries(keyword);
    }

    /**
     * Get recent enquiries
     */
    public List<Enquiry> getRecentEnquiries() {
        return enquiryRepository.findRecentEnquiries();
    }

    /**
     * Get enquiries by service
     */
    public List<Enquiry> getEnquiriesByService(String service) {
        return enquiryRepository.findByService(service);
    }

    /**
     * Get enquiry statistics
     */
    public long getTotalEnquiries() {
        return enquiryRepository.count();
    }

    public long getPendingEnquiries() {
        return enquiryRepository.countByStatus(EnquiryStatus.PENDING);
    }

    public long getInProgressEnquiries() {
        return enquiryRepository.countByStatus(EnquiryStatus.IN_PROGRESS);
    }

    public long getCompletedEnquiries() {
        return enquiryRepository.countByStatus(EnquiryStatus.COMPLETED);
    }
}
