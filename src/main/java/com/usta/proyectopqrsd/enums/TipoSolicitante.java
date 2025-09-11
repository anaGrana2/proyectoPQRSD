package com.usta.proyectopqrsd.enums;

// This file defines the "TipoSolicitante" enumeration, which categorizes 
// the type of applicant (solicitante) who submits a PQRSD request in the system.
//
// Purpose:
// Standardizes the classification of requesters (citizens, organizations, or roles) 
// to ensure consistent handling, reporting, and validation of submitted PQRSD cases.

public enum TipoSolicitante {
    NATURAL,     // Natural person (individual citizen)
    JURIDICA,    // Legal entity (e.g., companies, organizations)
    PERIODISTA,  // Journalist acting as a requester
    CONCEJAL,    // Council member making the request
    AUTORIDAD,   // Authority or public official entity
    ANONIMO      // Anonymous requester (no personal identification provided)
}

/*
 * ===== Technical Summary =====
 * The TipoSolicitante enum defines the possible categories of applicants who can 
 * submit PQRSD requests to the system.
 *
 * Key Points:
 * - Ensures consistent classification of users by predefined categories.
 * - Helps in applying business rules (e.g., some fields apply only to 
 *   "JURIDICA" or "PERIODISTA").
 * - Supports reporting and statistical analysis by applicant type.
 *
 * Limitations:
 * - Any new applicant category must be added directly to this enum, requiring 
 *   code changes and redeployment.
 * - Currently, labels are fixed in uppercase and lack user-friendly names; 
 *   localization or display names may be required for front-end usage.
 */
