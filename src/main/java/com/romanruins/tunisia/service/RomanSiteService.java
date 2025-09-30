package com.romanruins.tunisia.service;

import com.romanruins.tunisia.model.Period;
import com.romanruins.tunisia.model.Province;
import com.romanruins.tunisia.model.RomanSite;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing Roman archaeological sites.
 * Provides business logic for querying and retrieving site information.
 */
public interface RomanSiteService {
    
    /**
     * Get all Roman sites in Tunisia
     * @return List of all sites
     */
    List<RomanSite> getAllSites();
    
    /**
     * Get a specific site by its ID
     * @param id Site identifier
     * @return Optional containing the site if found
     */
    Optional<RomanSite> getSiteById(String id);
    
    /**
     * Get all sites from a specific historical period
     * @param period Roman period
     * @return List of sites from that period
     */
    List<RomanSite> getSitesByPeriod(Period period);
    
    /**
     * Get all sites from a specific Roman province
     * @param province Roman province
     * @return List of sites in that province
     */
    List<RomanSite> getSitesByProvince(Province province);
    
    /**
     * Get all UNESCO World Heritage sites
     * @return List of UNESCO sites
     */
    List<RomanSite> getUnescoSites();
    
    /**
     * Search for sites by name, location, or description
     * @param query Search query string
     * @return List of matching sites
     */
    List<RomanSite> searchSites(String query);
}
