package com.romanruins.tunisia.controller;

import com.romanruins.tunisia.service.RomanSiteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for home page, about page, and timeline page.
 */
@Controller
public class HomeController {
    
    private final RomanSiteService siteService;
    
    public HomeController(RomanSiteService siteService) {
        this.siteService = siteService;
    }
    
    /**
     * Display the home page with all Roman sites
     */
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("sites", siteService.getAllSites());
        model.addAttribute("unescoSites", siteService.getUnescoSites());
        model.addAttribute("totalSites", siteService.getAllSites().size());
        model.addAttribute("unescoCount", siteService.getUnescoSites().size());
        return "home";
    }
    
    /**
     * Display the about page
     */
    @GetMapping("/about")
    public String about() {
        return "about";
    }
    
    /**
     * Display the timeline page
     */
    @GetMapping("/timeline")
    public String timeline() {
        return "timeline";
    }
}
