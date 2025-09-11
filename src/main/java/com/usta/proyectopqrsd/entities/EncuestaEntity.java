package com.usta.proyectopqrsd.entities; 

import com.usta.proyectopqrsd.enums.CalificacionEncuesta;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * EncuestaEntity
 *
 * This class represents the "encuestas" table in the database.
 * It is responsible for storing survey results provided by users 
 * regarding a specific PQRSD (Petición, Queja, Reclamo, Sugerencia, Denuncia).
 *
 * Key Notes:
 * - Implements Serializable for persistence and object transfer.
 * - Uses JPA annotations to define entity mapping and relationships.
 * - Lombok annotations are used to reduce boilerplate code (getters, setters, constructors, etc.).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idEncuesta")
@Entity
@Table(name = "encuestas")
public class EncuestaEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Primary key for the "encuestas" table.
     * Automatically generated using IDENTITY strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_encuesta")
    private Long idEncuesta;

    /**
     * Many-to-one relationship with PqrsdEntity.
     * - Each survey belongs to exactly one PQRSD.
     * - Lazy loading is used to avoid unnecessary data retrieval when accessing survey records.
     * - optional = false ensures that every survey is tied to a PQRSD.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pqrsd", nullable = false)
    private PqrsdEntity pqrsd;

    /**
     * Survey rating for "timeliness" (oportunidad).
     * Uses CalificacionEncuesta enum to standardize values (e.g., GOOD, FAIR, POOR).
     * Stored as a STRING in the database for readability.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "oportunidad", nullable = false, length = 50)
    private CalificacionEncuesta oportunidad;

    /**
     * Survey rating for "clarity" (claridad).
     * Also uses the CalificacionEncuesta enum.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "claridad", nullable = false, length = 50)
    private CalificacionEncuesta claridad;

    /**
     * Survey rating for "relevance" (pertinencia).
     * Also uses the CalificacionEncuesta enum.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "pertinencia", nullable = false, length = 50)
    private CalificacionEncuesta pertinencia;

    /**
     * Date and time when the survey was answered.
     * Cannot be null.
     */
    @Column(name = "fecha_respuesta", nullable = false)
    private LocalDateTime fechaRespuesta;

    /**
     * JPA lifecycle callback executed before persisting a new entity.
     * Ensures that "fechaRespuesta" is automatically set to the current timestamp 
     * if it has not been manually assigned.
     */
    @PrePersist
    public void prePersist() {
        if (this.fechaRespuesta == null) {
            this.fechaRespuesta = LocalDateTime.now();
        }
    }
}

/**
 * === Technical Summary ===
 * The EncuestaEntity class maps the "encuestas" table, which stores survey responses 
 * related to a PQRSD process. 
 *
 * Each record includes:
 * - A unique identifier (idEncuesta).
 * - A reference to the related PQRSD (pqrsd).
 * - Ratings for timeliness, clarity, and relevance, using the CalificacionEncuesta enum.
 * - The date the survey was answered (fechaRespuesta), auto-populated if not provided.
 *
 * This entity supports quality monitoring of PQRSD handling by collecting user feedback.
 */
