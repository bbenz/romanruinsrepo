package com.romanruins.tunisia.controller;

import com.romanruins.tunisia.model.ImageAttribution;
import com.romanruins.tunisia.service.RomanSiteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller for the attribution page.
 * Displays all image credits and content attribution.
 */
@Controller
public class AttributionController {
    
    private final RomanSiteService siteService;
    
    public AttributionController(RomanSiteService siteService) {
        this.siteService = siteService;
    }
    
    /**
     * Display the attribution page with all image credits
     */
    @GetMapping("/attribution")
    public String attribution(Model model) {
        // Collect all image attributions from all sites
        List<ImageAttribution> allAttributions = new ArrayList<>();
        siteService.getAllSites().forEach(site -> {
            if (site.getImageAttributions() != null) {
                allAttributions.addAll(site.getImageAttributions());
            }
        });
        
        model.addAttribute("attributions", allAttributions);
        return "attribution";
    }
}
