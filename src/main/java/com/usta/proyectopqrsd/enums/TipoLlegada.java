package com.usta.proyectopqrsd.enums;

// This file defines the enumeration "TipoLlegada", which represents the different
// channels through which a PQRSD (Petitions, Complaints, Claims, Suggestions, Reports)
// can be submitted by a citizen. 
// 
// Each enum constant corresponds to a method of submission, ensuring that the system 
// handles standardized values rather than free-text input. This prevents data 
// inconsistencies and facilitates reporting and filtering.

public enum TipoLlegada {
    PRESENCIAL, // Submission made in person (face-to-face at the office)
    TELEFONO,   // Submission made via phone call
    CORREO,     // Submission made through traditional mail
    WEB,        // Submission made through the web platform
    APP         // Submission made through the mobile application
}

/*
 * ===== Technical Summary =====
 * The TipoLlegada enum defines the valid input channels for PQRSD submissions.
 * By using an enumeration, the system enforces consistent values across the
 * database, business logic, and user interfaces.
 *
 * Key Points:
 * - Provides a fixed set of arrival methods (in person, phone, mail, web, app).
 * - Improves data integrity by restricting values to predefined options.
 * - Useful for generating statistics and reports about the most used channels.
 *
 * Limitations:
 * - The set of values is static. Adding new submission channels requires modifying
 *   the code and redeploying the system.
 * - Enum values are stored as plain text (default Java enum behavior) unless
 *   explicitly mapped otherwise in persistence logic.
 */
