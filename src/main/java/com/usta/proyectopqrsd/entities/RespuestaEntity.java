package com.usta.proyectopqrsd.entities; 

// This file defines the JPA entity "RespuestaEntity" which models a response 
// given by an official to a PQRSD (Petitions, Complaints, Claims, Suggestions, and Reports). 
// The entity stores metadata such as the official who responded, 
// the response text, attachments, whether the response is final, and timestamps. 
// It also maintains a one-to-many relationship with attached response files.

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idRespuesta")
@ToString(exclude = {"adjuntos"})
@Entity
@Table(name = "respuestas")
public class RespuestaEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    // ===== Primary Key =====
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_respuesta")
    private Long idRespuesta;
    // Unique identifier for each response.

    // ===== Relationships =====
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pqrsd", nullable = false)
    private PqrsdEntity pqrsd;
    // Reference to the PQRSD case to which this response belongs.

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_funcionario", nullable = false)
    private FuncionarioEntity funcionario;
    // Official (Funcionario) who provided the response.

    // ===== Response Content =====
    @Size(max = 1000)
    @Column(name = "texto_respuesta", length = 1000)
    private String textoRespuesta;
    // Textual content of the response (max 1000 characters).

    @Column(name = "fecha_respuesta", nullable = false)
    private LocalDateTime fechaRespuesta;
    // Date and time when the response was issued.

    @NotNull
    @Column(name = "cant_respuesta", nullable = false)
    private Long cantRespuesta;
    // Represents the response count, possibly used to track 
    // the number of responses linked to a PQRSD case.

    @Size(max = 500)
    @Column(name = "adjunto_respuesta", length = 500)
    private String adjuntoRespuesta;
    // Optional field: path or reference to a directly attached file.

    @NotNull
    @Column(name = "es_final", nullable = false)
    private Boolean esFinal = Boolean.FALSE;
    // Flag to indicate if this response is the final response to close the PQRSD case.

    // ===== One-to-Many Relationship with Attachments =====
    @OneToMany(mappedBy = "respuesta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AdjuntoRespuestaEntity> adjuntos = new ArrayList<>();
    // Collection of associated attachment entities.
    // Attachments are removed if the response is deleted (orphanRemoval = true).

    // ===== Lifecycle Callback =====
    @PrePersist
    public void prePersist() {
        // Automatically sets the response timestamp if not already provided.
        if (this.fechaRespuesta == null) {
            this.fechaRespuesta = LocalDateTime.now();
        }
    }
}

/*
 * ===== Technical Summary =====
 * The RespuestaEntity class models an official's response to a PQRSD case. 
 * It captures the response text, attachments, issuing official, 
 * response count, and whether the response is final. 
 * The entity also supports one-to-many relationships with attachment records. 
 * This class ensures consistent tracking of responses within the PQRSD process 
 * and supports auditing by automatically setting the creation timestamp.
 */
