package com.usta.proyectopqrsd.enums;

import java.util.LinkedHashMap;
import java.util.Map;

// This file defines the enumeration "EstadoPqrsd", which represents
// the possible states of a PQRSD (Petitions, Complaints, Claims, 
// Suggestions, and Compliments) within the system workflow.
// The enum provides both technical identifiers (enum constants) 
// and human-readable labels (displayName) for UI display and reporting.

public enum EstadoPqrsd {
    RADICADO("Radicado"),           // Case has been formally registered
    EN_TRAMITE("En trámite"),       // Case is being processed
    RESPONDIDO("Respondido"),       // Case has been answered
    EXTEMPORANEO("Extemporáneo"),   // Case was filed/answered late or out of time
    CERRADO("Cerrado"),             // Case is closed and finalized
    ASIGNANDO("Asignando"),         // Case is in the process of being assigned
    PAUSA("Pausa"),                 // Case is temporarily on hold
    REASIGNANDO("Reasignando");     // Case is being reassigned to another agent/department

    // Human-readable label for each state (used in UIs and reports).
    private final String displayName;

    // Constructor that binds the enum constant with its display name.
    EstadoPqrsd(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns the human-readable label of the current PQRSD state.
     *
     * @return displayName (String) - the friendly name of the state.
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Builds a map containing all enum constants and their human-readable names.
     * This is useful when populating dropdown lists, forms, or UI components.
     *
     * @return Map<String, String> - keys are enum constant names,
     *                               values are display names.
     */
    public static Map<String, String> getDisplayNames() {
        Map<String, String> map = new LinkedHashMap<>();
        for (EstadoPqrsd estado : EstadoPqrsd.values()) {
            map.put(estado.name(), estado.getDisplayName());
        }
        return map;
    }
}

/*
 * ===== Technical Summary =====
 * The EstadoPqrsd enum defines the lifecycle states that a PQRSD case 
 * can have (e.g., RADICADO, EN_TRAMITE, RESPONDIDO, etc.). 
 * Each state has a technical identifier (enum constant) and a 
 * user-friendly label (displayName) for UI presentation. 
 * 
 * Additionally, a utility method getDisplayNames() provides a 
 * mapping of all constants to their display names, making it 
 * easier to dynamically populate selection lists or generate reports. 
 * 
 * This enum is critical for maintaining consistency in business 
 * logic and presentation when handling PQRSD workflows.
 */
