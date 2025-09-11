package com.usta.proyectopqrsd.entities; 

// This file defines the JPA entity for the "PQRSD Status History" records.
// It stores information about changes in the lifecycle of a PQRSD request,
// including the previous state, the new state, the official who performed the change,
// the timestamp of the change, and optional comments. 
// This entity is crucial for auditing, traceability, and accountability
// within the case management system.

import com.usta.proyectopqrsd.enums.EstadoPqrsd;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idHistorial")
@Entity
@Table(name = "pqrsd_historial_estado")
public class PqrsdHistorialEstadoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    // ===== Primary Key =====
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historial")
    private Long idHistorial; 
    // Unique identifier for the status history record

    // ===== Relationship to main PQRSD =====
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pqrsd", nullable = false)
    private PqrsdEntity pqrsd; 
    // The PQRSD case for which this status change was recorded

    // ===== Status Transition =====
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_anterior", length = 50)
    private EstadoPqrsd estadoAnterior; 
    // Previous state of the PQRSD (nullable in case of first assignment)

    @Enumerated(EnumType.STRING)
    @Column(name = "nuevo_estado", nullable = false, length = 50)
    private EstadoPqrsd nuevoEstado; 
    // New state after the change (cannot be null)

    // ===== Responsible Official =====
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_funcionario")
    private FuncionarioEntity funcionario; 
    // The official who made the status change (may be null in some automated transitions)

    // ===== Metadata =====
    @Column(name = "fecha_cambio", nullable = false)
    private LocalDateTime fechaCambio; 
    // Date and time when the state change occurred

    @Size(max = 1000)
    @Column(name = "comentario", length = 1000)
    private String comentario; 
    // Optional comments explaining the reason for the status change

    // ===== Lifecycle Callback =====
    @PrePersist
    public void prePersist() {
        // Automatically set the change timestamp if not explicitly provided
        if (this.fechaCambio == null) {
            this.fechaCambio = LocalDateTime.now();
        }
    }
}

/*
 * ===== Technical Summary =====
 * The PqrsdHistorialEstadoEntity class models historical records of state changes
 * for PQRSD cases. Each record includes the previous and new state, the responsible official,
 * the date/time of the change, and an optional explanatory comment.
 * This entity supports traceability and audit requirements by keeping
 * a detailed log of transitions in a PQRSD's lifecycle.
 */
