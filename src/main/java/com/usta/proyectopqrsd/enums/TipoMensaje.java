package com.usta.proyectopqrsd.enums;

// This file defines the "TipoMensaje" enumeration, which represents the type of a message 
// exchanged within the PQRSD (Petitions, Complaints, Claims, Suggestions, Reports) system.
//
// Purpose:
// The enum restricts message classification to a predefined set of values, ensuring data consistency 
// and preventing arbitrary or invalid message types from being stored in the database or processed 
// in the application.

public enum TipoMensaje {
    TEXTO,   // Represents a text-based message (written communication only).
    ADJUNTO  // Represents a message that includes an attachment (e.g., documents, images, files).
}

/*
 * ===== Technical Summary =====
 * The TipoMensaje enum defines two valid message categories in the PQRSD system:
 * - TEXTO: simple text messages.
 * - ADJUNTO: messages containing additional attachments.
 *
 * Key Points:
 * - Enforces strict typing of message categories to maintain integrity.
 * - Facilitates logic branching (e.g., handling file storage vs. plain text).
 * - Can be used in persistence annotations (@Enumerated) for mapping to the database.
 *
 * Limitations:
 * - Currently limited to two types; adding more message classifications requires 
 *   modifying the enum and redeploying the application.
 * - No metadata is stored about the attachment (e.g., size, type), only the classification.
 */
