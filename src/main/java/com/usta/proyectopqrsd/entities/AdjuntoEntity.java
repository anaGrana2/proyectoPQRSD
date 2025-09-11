package com.usta.proyectopqrsd.entities; 

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * AdjuntoEntity
 *
 * This class represents the "adjuntos" table in the database,
 * which stores file attachments related to a PQRSD (petición, queja,
 * reclamo, sugerencia, denuncia).
 *
 * Key Notes:
 * - Uses JPA annotations for ORM mapping.
 * - Implements Serializable for object persistence and transfer.
 * - Lombok annotations reduce boilerplate code (getters, setters, constructors, etc.).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idAdjunto")
@Entity
@Table(name = "adjuntos")
public class AdjuntoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Primary key for the "adjuntos" table.
     * Auto-generated using IDENTITY strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_adjunto")
    private Long idAdjunto;

    /**
     * Relationship with the PqrsdEntity (many attachments can belong to one PQRSD).
     * - FetchType.LAZY: PQRSD data will only be fetched when accessed.
     * - optional = false: Attachment must always be linked to a PQRSD.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pqrsd", nullable = false)
    private PqrsdEntity pqrsd;

    /**
     * File name of the attachment.
     * Limited to 200 characters.
     */
    @Size(max = 200)
    @Column(name = "nombre", length = 200)
    private String nombre;

    /**
     * File storage path or URL for accessing the attachment.
     * Limited to 500 characters.
     */
    @Size(max = 500)
    @Column(name = "ruta_archivo", length = 500)
    private String rutaArchivo;

    /**
     * MIME type of the file (e.g., "application/pdf", "image/png").
     * Limited to 50 characters.
     */
    @Size(max = 50)
    @Column(name = "tipo_mime", length = 50)
    private String tipoMime;

    /**
     * Date and time when the file was uploaded.
     * This field is mandatory.
     */
    @Column(name = "fecha_subida", nullable = false)
    private LocalDateTime fechaSubida;

    /**
     * Lifecycle callback executed before inserting a new record.
     * Ensures that the upload date is set to the current time if not provided.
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
 * The AdjuntoEntity maps the "adjuntos" table that stores file attachments linked to PQRSD records.
 * Each attachment has:
 * - A unique ID (idAdjunto).
 * - A reference to a PqrsdEntity.
 * - Metadata such as file name, path, MIME type, and upload timestamp.
 *
 * The entity automatically sets the upload date (fechaSubida) before persisting if not already defined.
 * This class is essential for managing uploaded files in the PQRSD system.
 */
