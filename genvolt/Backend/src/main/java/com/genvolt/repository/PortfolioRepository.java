package com.genvolt.repository;

import com.genvolt.model.Portfolio;
import com.genvolt.model.Portfolio.PortfolioStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Portfolio Repository
 * Data access layer for Portfolio entity
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

    /**
     * Find portfolios by status
     */
    List<Portfolio> findByStatus(PortfolioStatus status);

    /**
     * Find portfolios by category
     */
    List<Portfolio> findByCategory(String category);

    /**
     * Find portfolios by category and status
     */
    List<Portfolio> findByCategoryAndStatus(String category, PortfolioStatus status);

    /**
     * Find featured portfolios
     */
    @Query("SELECT p FROM Portfolio p WHERE p.status = 'PUBLISHED' ORDER BY p.createdAt DESC")
    List<Portfolio> findPublishedPortfolios();

    /**
     * Search portfolios by title or description
     */
    @Query("SELECT p FROM Portfolio p WHERE p.title LIKE %:keyword% OR p.description LIKE %:keyword%")
    List<Portfolio> searchPortfolios(@Param("keyword") String keyword);

    /**
     * Find portfolios by client name
     */
    List<Portfolio> findByClientName(String clientName);

    /**
     * Count portfolios by status
     */
    long countByStatus(PortfolioStatus status);
}
