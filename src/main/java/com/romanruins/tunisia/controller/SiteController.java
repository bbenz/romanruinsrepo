package com.romanruins.tunisia.controller;

import com.romanruins.tunisia.model.RomanSite;
import com.romanruins.tunisia.service.RomanSiteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Controller for site-related pages and operations.
 */
@Controller
public class SiteController {
    
    private final RomanSiteService siteService;
    
    public SiteController(RomanSiteService siteService) {
        this.siteService = siteService;
    }
    
    /**
     * Display all sites (could be used for JSON API in future)
     */
    @GetMapping("/sites")
    public String listSites(Model model) {
        model.addAttribute("sites", siteService.getAllSites());
        return "sites-list";
    }
    
    /**
     * Display details for a specific site
     */
    @GetMapping("/site/{siteId}")
    public String siteDetail(@PathVariable String siteId, Model model) {
        return siteService.getSiteById(siteId)
                .map(site -> {
                    model.addAttribute("site", site);
                    // Get related sites from same province
                    List<RomanSite> relatedSites = siteService.getSitesByProvince(site.getProvince())
                            .stream()
                            .filter(s -> !s.getId().equals(siteId))
                            .limit(3)
                            .toList();
                    model.addAttribute("relatedSites", relatedSites);
                    return "site-detail";
                })
                .orElse("error/404");
    }
    
    /**
     * Search for sites
     */
    @GetMapping("/sites/search")
    public String searchSites(@RequestParam(required = false) String q, Model model) {
        List<RomanSite> results = siteService.searchSites(q);
        model.addAttribute("sites", results);
        model.addAttribute("query", q);
        model.addAttribute("resultCount", results.size());
        return "search-results";
    }
}
