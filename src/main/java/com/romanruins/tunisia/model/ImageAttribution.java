package com.romanruins.tunisia.model;

import lombok.Builder;
import lombok.Data;

/**
 * Model class for storing image attribution information.
 * All images used in this application are from public domain sources
 * or Creative Commons licensed content from Wikimedia Commons.
 */
@Data
@Builder
public class ImageAttribution {
    private String imageUrl;
    private String title;
    private String author;
    private String license;
    private String sourceUrl;
}
