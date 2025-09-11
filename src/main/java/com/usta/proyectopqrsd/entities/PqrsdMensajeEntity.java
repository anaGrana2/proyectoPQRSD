package com.usta.proyectopqrsd.entities; 

// This file defines the JPA entity for "Messages" (PqrsdMensajeEntity) 
// associated with PQRSD requests. It represents communication exchanges 
// between citizens and officials, including message type, content, 
// attachments, and creation timestamp. 
// This entity supports transparency, traceability, and documentation 
// of interactions related to PQRSD cases.

import com.usta.proyectopqrsd.enums.TipoMensaje;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idMensaje")
@Entity
@Table(name = "pqrsd_mensajes")
public class PqrsdMensajeEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    // ===== Primary Key =====
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mensaje")
    private Long idMensaje; 
    // Unique identifier for each message record

    // ===== Relationship to PQRSD Case =====
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pqrsd", nullable = false)
    private PqrsdEntity pqrsd; 
    // Reference to the PQRSD case this message belongs to

    // ===== Relationship to Users =====
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioEntity usuario; 
    // The citizen or user who created the message

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_funcionario")
    private FuncionarioEntity funcionario; 
    // The official who may be linked to the message (optional, depending on the message type)

    // ===== Message Metadata =====
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_mensaje", nullable = false, length = 50)
    private TipoMensaje tipoMensaje; 
    // Defines the type of message (e.g., response, clarification, notification)

    @Size(max = 1000)
    @Column(name = "contenido", length = 1000)
    private String contenido; 
    // Text content of the message (limited to 1000 characters)

    @Size(max = 500)
    @Column(name = "ruta_archivo", length = 500)
    private String rutaArchivo; 
    // Optional path to an attached file (if any)

    @Size(max = 50)
    @Column(name = "tipo_mime", length = 50)
    private String tipoMime; 
    // MIME type of the attached file (if present), used for content validation

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion; 
    // Timestamp of when the message was created

    // ===== Lifecycle Callback =====
    @PrePersist
    public void prePersist() {
        // Automatically assigns the creation timestamp if not provided
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDateTime.now();
        }
    }
}

/*
 * ===== Technical Summary =====
 * The PqrsdMensajeEntity class represents messages linked to PQRSD cases. 
 * It captures information about the user or official involved, the type of message, 
 * textual content, optional file attachments, and the creation date. 
 * This entity is essential for tracking communication between stakeholders 
 * in the PQRSD process, ensuring proper documentation and supporting 
 * auditing requirements.
 */
