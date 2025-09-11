package com.usta.proyectopqrsd.enums; 

// This file defines the enumeration "CalificacionEncuesta", which represents 
// the possible rating values that a user can assign in a survey (Encuesta).
// It is used as a standardized way to capture qualitative feedback on the 
// quality of service or process within the PQRSD system.

public enum CalificacionEncuesta {
    EXCELENTE,  // Excellent rating (highest satisfaction level)
    BUENA,      // Good rating (above average satisfaction)
    REGULAR,    // Regular rating (neutral or average experience)
    MALA,       // Bad rating (below average experience)
    PESIMA      // Terrible rating (lowest satisfaction level)
}

/*
 * ===== Technical Summary =====
 * The CalificacionEncuesta enum provides a predefined set of possible 
 * ratings (from EXCELENTE to PESIMA) for surveys in the PQRSD system. 
 * It ensures consistency when capturing user satisfaction feedback, 
 * avoiding free-text values and enabling easier processing, reporting, 
 * and analysis of survey responses.
 */

