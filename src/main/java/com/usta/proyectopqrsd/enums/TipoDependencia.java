package com.usta.proyectopqrsd.enums;

import java.util.LinkedHashMap;
import java.util.Map;

// This file defines the enumeration "TipoDependencia", which represents
// the different administrative departments or offices that can handle
// PQRSD (Petitions, Complaints, Claims, Suggestions, and Reports).
// Each enum constant has an associated human-readable display name.
// 
// This enum is useful for ensuring standardized references to dependencies
// throughout the system (e.g., database storage, assignment logic, UI display).

public enum TipoDependencia {
    ESPACHO_ALCALDE("Despacho Alcalde"), // Mayor's office
    SECRETARIO_PLANEACION_OBRAS_PUBLICAS("Secretario Planeación y Obras Públicas"), // Planning and Public Works Secretary
    SECRETARIO_GOBIERNO("Secretario de Gobierno"), // Government Secretary
    SECRETARIO_HACIENDA("Secretario de Hacienda"), // Finance Secretary
    SECRETARIO_CULTURA_DEPORTE("Secretario de Cultura y Deporte"); // Culture and Sports Secretary

    // Human-readable label for the dependency
    private final String displayName;

    /**
     * Constructor to associate a display name with each enum constant.
     * 
     * @param displayName A string that represents the readable name of the department.
     */
    TipoDependencia(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Getter for the display name of the dependency.
     * 
     * @return The human-readable label associated with the enum constant.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Utility method to return all dependencies in a Map structure.
     * The map contains the enum constant name as the key and its display name as the value.
     *
     * @return Map<String, String> where key = enum.name() and value = displayName
     */
    public static Map<String, String> getDisplayNames() {
        Map<String, String> map = new LinkedHashMap<>();
        for (TipoDependencia dep : TipoDependencia.values()) {
            map.put(dep.name(), dep.getDisplayName());
        }
        return map;
    }
}

/*
 * ===== Technical Summary =====
 * The TipoDependencia enum defines a set of dependencies (administrative offices)
 * relevant to handling PQRSD cases. Each dependency has a machine-friendly name
 * (enum constant) and a human-friendly display name.
 *
 * Key Points:
 * - Provides a centralized definition of available dependencies, ensuring consistency.
 * - Includes a method (getDisplayNames) to easily map enum names to display labels,
 *   which is useful for populating UI elements such as dropdown lists or selection forms.
 * - Helps enforce data integrity by preventing free-text input for dependencies.
 *
 * Limitation:
 * - The display names are hardcoded in Spanish. If multilingual support is required,
 *   integration with a translation system or external resource would be needed.
 */

