package com.romanruins.tunisia.model;

import lombok.Getter;

/**
 * Enum representing Roman provinces in North Africa (modern-day Tunisia).
 */
@Getter
public enum Province {
    AFRICA_PROCONSULARIS("Africa Proconsularis"),
    BYZACENA("Byzacena"),
    NUMIDIA("Numidia");
    
    private final String displayName;
    
    Province(String displayName) {
        this.displayName = displayName;
    }
}
