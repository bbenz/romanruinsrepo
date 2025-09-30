package com.romanruins.tunisia.service;

import com.romanruins.tunisia.model.Period;
import com.romanruins.tunisia.model.Province;
import com.romanruins.tunisia.model.RomanSite;
import com.romanruins.tunisia.repository.RomanSiteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of RomanSiteService.
 * Delegates to RomanSiteRepository for data access.
 */
@Service
public class RomanSiteServiceImpl implements RomanSiteService {
    
    private final RomanSiteRepository repository;
    
    public RomanSiteServiceImpl(RomanSiteRepository repository) {
        this.repository = repository;
    }
    
    @Override
    public List<RomanSite> getAllSites() {
        return repository.findAll().stream().toList();
    }
    
    @Override
    public Optional<RomanSite> getSiteById(String id) {
        return repository.findById(id);
    }
    
    @Override
    public List<RomanSite> getSitesByPeriod(Period period) {
        return repository.findByPeriod(period);
    }
    
    @Override
    public List<RomanSite> getSitesByProvince(Province province) {
        return repository.findByProvince(province);
    }
    
    @Override
    public List<RomanSite> getUnescoSites() {
        return repository.findUnescoSites();
    }
    
    @Override
    public List<RomanSite> searchSites(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllSites();
        }
        return repository.search(query);
    }
}
