package com.genvolt.service;

import com.genvolt.model.Portfolio;
import com.genvolt.model.Portfolio.PortfolioStatus;
import com.genvolt.repository.PortfolioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Portfolio Service
 * Business logic layer for Portfolio operations
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@Service
public class PortfolioService {

    @Autowired
    private PortfolioRepository portfolioRepository;

    /**
     * Get all portfolios
     */
    public List<Portfolio> getAllPortfolios() {
        return portfolioRepository.findAll();
    }

    /**
     * Get portfolio by ID
     */
    public Optional<Portfolio> getPortfolioById(Long id) {
        return portfolioRepository.findById(id);
    }

    /**
     * Create new portfolio
     */
    public Portfolio createPortfolio(Portfolio portfolio) {
        portfolio.setCreatedAt(LocalDateTime.now());
        portfolio.setUpdatedAt(LocalDateTime.now());
        return portfolioRepository.save(portfolio);
    }

    /**
     * Update portfolio
     */
    public Portfolio updatePortfolio(Long id, Portfolio portfolioDetails) {
        Optional<Portfolio> optionalPortfolio = portfolioRepository.findById(id);
        if (optionalPortfolio.isPresent()) {
            Portfolio portfolio = optionalPortfolio.get();
            portfolio.setTitle(portfolioDetails.getTitle());
            portfolio.setCategory(portfolioDetails.getCategory());
            portfolio.setDescription(portfolioDetails.getDescription());
            portfolio.setImageUrl(portfolioDetails.getImageUrl());
            portfolio.setProjectUrl(portfolioDetails.getProjectUrl());
            portfolio.setClientName(portfolioDetails.getClientName());
            portfolio.setCompletionYear(portfolioDetails.getCompletionYear());
            portfolio.setStatus(portfolioDetails.getStatus());
            portfolio.setUpdatedAt(LocalDateTime.now());
            return portfolioRepository.save(portfolio);
        }
        return null;
    }

    /**
     * Delete portfolio
     */
    public boolean deletePortfolio(Long id) {
        if (portfolioRepository.existsById(id)) {
            portfolioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Get portfolios by status
     */
    public List<Portfolio> getPortfoliosByStatus(PortfolioStatus status) {
        return portfolioRepository.findByStatus(status);
    }

    /**
     * Get published portfolios
     */
    public List<Portfolio> getPublishedPortfolios() {
        return portfolioRepository.findPublishedPortfolios();
    }

    /**
     * Get portfolios by category
     */
    public List<Portfolio> getPortfoliosByCategory(String category) {
        return portfolioRepository.findByCategory(category);
    }

    /**
     * Get portfolios by category and status
     */
    public List<Portfolio> getPortfoliosByCategoryAndStatus(String category, PortfolioStatus status) {
        return portfolioRepository.findByCategoryAndStatus(category, status);
    }

    /**
     * Search portfolios
     */
    public List<Portfolio> searchPortfolios(String keyword) {
        return portfolioRepository.searchPortfolios(keyword);
    }

    /**
     * Get portfolios by client
     */
    public List<Portfolio> getPortfoliosByClient(String clientName) {
        return portfolioRepository.findByClientName(clientName);
    }

    /**
     * Update portfolio status
     */
    public Portfolio updatePortfolioStatus(Long id, PortfolioStatus status) {
        Optional<Portfolio> optionalPortfolio = portfolioRepository.findById(id);
        if (optionalPortfolio.isPresent()) {
            Portfolio portfolio = optionalPortfolio.get();
            portfolio.setStatus(status);
            portfolio.setUpdatedAt(LocalDateTime.now());
            return portfolioRepository.save(portfolio);
        }
        return null;
    }

    /**
     * Get portfolio statistics
     */
    public long getTotalPortfolios() {
        return portfolioRepository.count();
    }

    public long getPublishedPortfoliosCount() {
        return portfolioRepository.countByStatus(PortfolioStatus.PUBLISHED);
    }

    public long getDraftPortfoliosCount() {
        return portfolioRepository.countByStatus(PortfolioStatus.DRAFT);
    }
}
