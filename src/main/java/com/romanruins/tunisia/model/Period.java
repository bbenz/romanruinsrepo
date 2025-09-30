package com.romanruins.tunisia.model;

import lombok.Getter;

/**
 * Enum representing different periods of Roman rule in Tunisia.
 * Each period has a display name and date range for historical context.
 */
@Getter
public enum Period {
    PUNIC_ROMAN("Punic-Roman Transition", "146 BC - 27 BC"),
    EARLY_EMPIRE("Early Roman Empire", "27 BC - 193 AD"),
    HIGH_EMPIRE("High Empire", "193 AD - 284 AD"),
    LATE_EMPIRE("Late Empire", "284 AD - 439 AD"),
    BYZANTINE("Byzantine Period", "533 AD - 698 AD");
    
    private final String displayName;
    private final String dateRange;
    
    Period(String displayName, String dateRange) {
        this.displayName = displayName;
        this.dateRange = dateRange;
    }
}
