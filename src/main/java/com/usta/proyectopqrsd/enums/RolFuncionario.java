package com.usta.proyectopqrsd.enums;

// This file defines the enumeration "RolFuncionario", which represents
// the different roles a staff member (Funcionario) can have in the system.
// These roles are used to manage permissions, responsibilities, and 
// access control across the application.

public enum RolFuncionario {
    ADMINISTRADOR,   // Standard administrator role with typical management privileges
    FUNCIONARIO,     // Regular staff member, likely with restricted permissions
    SUPER_ADMIN      // Higher-level administrator with elevated or unrestricted privileges
}

/*
 * ===== Technical Summary =====
 * The RolFuncionario enum defines the available roles for staff members 
 * in the system: ADMINISTRADOR, FUNCIONARIO, and SUPER_ADMIN. 
 * These constants are primarily used for role-based access control (RBAC), 
 * ensuring that each user has permissions aligned with their responsibilities. 
 * 
 * Key Notes:
 * - The enum provides a fixed set of roles, making access control logic 
 *   more predictable and maintainable.
 * - No custom labels or mapping functions are included; if human-readable 
 *   names are needed, additional methods or external mapping may be required.
 * - Roles can be extended in the future if the system introduces new 
 *   permission levels.
 */
