package com.usta.proyectopqrsd.enums;

import java.util.LinkedHashMap;
import java.util.Map;

// This file defines the "TipoPqrsd" enumeration, which represents the different categories
// of requests, complaints, claims, suggestions, or reports (PQRSD) that can be submitted
// by citizens or entities in the system.
//
// Purpose:
// By using an enum, the application enforces standardized classification of PQRSD records,
// ensuring consistency in database storage, reporting, and processing logic.

public enum TipoPqrsd {

    PETICION_INTERES("Petición de interés"),       // Request for information of interest
    PETICION_DOC("Petición de documentos"),        // Request for official documents
    CONSULTA("Consulta"),                          // General inquiry or consultation
    PETICION_AUTORIDAD("Petición a autoridad"),    // Request directed to an authority
    QUEJA("Queja"),                                // Complaint about a service or situation
    RECLAMO("Reclamo"),                            // Claim against an issue, error, or service
    SUGERENCIA("Sugerencia"),                      // Suggestion for improvements
    DENUNCIA_CORRUP("Denuncia de corrupción"),     // Report of corruption
    PETICION_SALUD_SEGURIDAD("Petición salud / seguridad"), // Request related to health/safety
    PETICION_PERIODISTA("Petición periodista"),    // Request submitted by a journalist
    SOLI_INFORME_CONCEJAL("Solicitud de informe concejal"); // Request for report by a council member

    // Human-readable label associated with the enum constant
    private final String displayName;

    // Constructor used to associate a custom display name with each enum value
    TipoPqrsd(String displayName) {
        this.displayName = displayName;
    }

    // Getter method to retrieve the display name
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Static utility method to retrieve all enum values and their associated display names.
     * @return A Map where the key is the enum constant name (String) and the value is the
     *         human-readable display name.
     *
     * Usage:
     * - Facilitates building UI dropdowns or selection lists.
     * - Provides a way to display localized or more descriptive labels to end users.
     */
    public static Map<String, String> getDisplayNames() {
        Map<String, String> map = new LinkedHashMap<>();
        for (TipoPqrsd tipo : TipoPqrsd.values()) {
            map.put(tipo.name(), tipo.getDisplayName());
        }
        return map;
    }
}

/*
 * ===== Technical Summary =====
 * The TipoPqrsd enum defines the valid categories of PQRSD requests in the system 
 * (Petitions, Complaints, Claims, Suggestions, and Reports).
 *
 * Key Points:
 * - Provides a standardized list of request types to ensure consistent classification.
 * - Each enum constant is associated with a human-readable "displayName" string 
 *   for presentation in user interfaces or reports.
 * - Includes a helper method (getDisplayNames) to retrieve all enum values as 
 *   key-value pairs, useful for dropdowns or mappings.
 *
 * Limitations:
 * - Any addition or modification of PQRSD types requires changing the enum code 
 *   and redeploying the application.
 * - Currently, the labels are hardcoded in Spanish; localization support would 
 *   require further adaptation.
 */
