package com.genvolt.controller;

import com.genvolt.model.Portfolio;
import com.genvolt.model.Portfolio.PortfolioStatus;
import com.genvolt.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Portfolio Controller
 * REST API endpoints for Portfolio management
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@RestController
@RequestMapping("/portfolios")
@CrossOrigin(origins = "*")
public class PortfolioController {

    @Autowired
    private PortfolioService portfolioService;

    /**
     * Get all portfolios
     * GET /api/portfolios
     */
    @GetMapping
    public ResponseEntity<List<Portfolio>> getAllPortfolios() {
        List<Portfolio> portfolios = portfolioService.getAllPortfolios();
        return ResponseEntity.ok(portfolios);
    }

    /**
     * Get portfolio by ID
     * GET /api/portfolios/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Portfolio> getPortfolioById(@PathVariable Long id) {
        return portfolioService.getPortfolioById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Create new portfolio
     * POST /api/portfolios
     */
    @PostMapping
    public ResponseEntity<Portfolio> createPortfolio(@Valid @RequestBody Portfolio portfolio) {
        Portfolio createdPortfolio = portfolioService.createPortfolio(portfolio);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPortfolio);
    }

    /**
     * Update portfolio
     * PUT /api/portfolios/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Portfolio> updatePortfolio(
            @PathVariable Long id,
            @Valid @RequestBody Portfolio portfolio) {
        Portfolio updatedPortfolio = portfolioService.updatePortfolio(id, portfolio);
        if (updatedPortfolio != null) {
            return ResponseEntity.ok(updatedPortfolio);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Delete portfolio
     * DELETE /api/portfolios/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePortfolio(@PathVariable Long id) {
        boolean deleted = portfolioService.deletePortfolio(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Get portfolios by status
     * GET /api/portfolios/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Portfolio>> getPortfoliosByStatus(@PathVariable PortfolioStatus status) {
        List<Portfolio> portfolios = portfolioService.getPortfoliosByStatus(status);
        return ResponseEntity.ok(portfolios);
    }

    /**
     * Get published portfolios
     * GET /api/portfolios/published
     */
    @GetMapping("/published")
    public ResponseEntity<List<Portfolio>> getPublishedPortfolios() {
        List<Portfolio> portfolios = portfolioService.getPublishedPortfolios();
        return ResponseEntity.ok(portfolios);
    }

    /**
     * Get portfolios by category
     * GET /api/portfolios/category/{category}
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Portfolio>> getPortfoliosByCategory(@PathVariable String category) {
        List<Portfolio> portfolios = portfolioService.getPortfoliosByCategory(category);
        return ResponseEntity.ok(portfolios);
    }

    /**
     * Get portfolios by category and status
     * GET /api/portfolios/category/{category}/status/{status}
     */
    @GetMapping("/category/{category}/status/{status}")
    public ResponseEntity<List<Portfolio>> getPortfoliosByCategoryAndStatus(
            @PathVariable String category,
            @PathVariable PortfolioStatus status) {
        List<Portfolio> portfolios = portfolioService.getPortfoliosByCategoryAndStatus(category, status);
        return ResponseEntity.ok(portfolios);
    }

    /**
     * Search portfolios
     * GET /api/portfolios/search?keyword={keyword}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Portfolio>> searchPortfolios(@RequestParam String keyword) {
        List<Portfolio> portfolios = portfolioService.searchPortfolios(keyword);
        return ResponseEntity.ok(portfolios);
    }

    /**
     * Get portfolios by client
     * GET /api/portfolios/client/{clientName}
     */
    @GetMapping("/client/{clientName}")
    public ResponseEntity<List<Portfolio>> getPortfoliosByClient(@PathVariable String clientName) {
        List<Portfolio> portfolios = portfolioService.getPortfoliosByClient(clientName);
        return ResponseEntity.ok(portfolios);
    }

    /**
     * Update portfolio status
     * PATCH /api/portfolios/{id}/status
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Portfolio> updatePortfolioStatus(
            @PathVariable Long id,
            @RequestParam PortfolioStatus status) {
        Portfolio updatedPortfolio = portfolioService.updatePortfolioStatus(id, status);
        if (updatedPortfolio != null) {
            return ResponseEntity.ok(updatedPortfolio);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Get portfolio statistics
     * GET /api/portfolios/statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<PortfolioStatistics> getStatistics() {
        PortfolioStatistics stats = new PortfolioStatistics(
                portfolioService.getTotalPortfolios(),
                portfolioService.getPublishedPortfoliosCount(),
                portfolioService.getDraftPortfoliosCount()
        );
        return ResponseEntity.ok(stats);
    }

    /**
     * Statistics DTO
     */
    record PortfolioStatistics(
            long total,
            long published,
            long draft
    ) {}
}
