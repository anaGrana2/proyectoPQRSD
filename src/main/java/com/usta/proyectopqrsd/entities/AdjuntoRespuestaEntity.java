package com.usta.proyectopqrsd.entities; 

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * AdjuntoRespuestaEntity
 *
 * This class represents the "adjuntos_respuesta" table in the database.
 * It is responsible for storing metadata about file attachments that are linked 
 * to a specific response (RespuestaEntity).
 *
 * Key Notes:
 * - Implements Serializable for persistence and object transfer.
 * - Uses JPA annotations to define entity mapping and relationships.
 * - Lombok is used to reduce boilerplate code (getters, setters, constructors, etc.).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idAdjunto")
@Entity
@Table(name = "adjuntos_respuesta")
public class AdjuntoRespuestaEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Primary key for the "adjuntos_respuesta" table.
     * Automatically generated using IDENTITY strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_adjunto")
    private Long idAdjunto;

    /**
     * Many-to-one relationship with RespuestaEntity.
     * - Each attachment belongs to exactly one response.
     * - Lazy loading is used to avoid unnecessary queries when 
     *   attachments are retrieved without response details.
     * - optional = false ensures the relationship is mandatory.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_respuesta", nullable = false)
    private RespuestaEntity respuesta;

    /**
     * File name of the attachment.
     * Maximum length: 200 characters.
     */
    @Size(max = 200)
    @Column(name = "nombre", length = 200)
    private String nombre;

    /**
     * File storage path or external URL.
     * Maximum length: 500 characters.
     */
    @Size(max = 500)
    @Column(name = "ruta_archivo", length = 500)
    private String rutaArchivo;

    /**
     * MIME type of the file (e.g., "application/pdf", "image/jpeg").
     * Maximum length: 50 characters.
     */
    @Size(max = 50)
    @Column(name = "tipo_mime", length = 50)
    private String tipoMime;

    /**
     * Timestamp indicating when the file was uploaded.
     * Cannot be null.
     */
    @Column(name = "fecha_subida", nullable = false)
    private LocalDateTime fechaSubida;

    /**
     * JPA lifecycle callback executed before persisting a new entity.
     * Ensures that "fechaSubida" is automatically set to the current timestamp 
     * if it has not been manually assigned.
     */
    @PrePersist
    public void prePersist() {
        if (this.fechaSubida == null) {
            this.fechaSubida = LocalDateTime.now();
        }
    }
}

/**
 * === Technical Summary ===
 * The AdjuntoRespuestaEntity class maps the "adjuntos_respuesta" table that stores 
 * metadata about file attachments associated with specific responses (RespuestaEntity).
 *
 * Each record includes:
 * - A unique identifier (idAdjunto).
 * - A reference to the response it belongs to (respuesta).
 * - File metadata (name, path, MIME type).
 * - Upload date (fechaSubida), which is auto-set if not provided.
 *
 * This entity is essential for managing attachments uploaded as part of responses 
 * within the PQRSD system.
 */
