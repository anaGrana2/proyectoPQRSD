package com.usta.proyectopqrsd.entities; 

// This file defines the JPA entity for PQRSD records (Petitions, Complaints, Claims, Suggestions, and Reports).
// It represents the main core object in the system, capturing citizen-submitted requests/issues and their lifecycle.
// The entity includes metadata such as subject, description, filing date, status, associated user, assigned official,
// and specialized fields depending on the PQRSD type. 
// Relationships are established with attachments, messages, status history, responses, and surveys.

import com.usta.proyectopqrsd.enums.EstadoPqrsd;
import com.usta.proyectopqrsd.enums.TipoLlegada;
import com.usta.proyectopqrsd.enums.TipoPqrsd;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idPqrsd")
@ToString(exclude = {"adjuntos", "mensajes", "historialEstados", "respuestas", "encuestas"})
@Entity
@Table(name = "pqrsd")
public class PqrsdEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    // ===== Primary Key =====
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pqrsd")
    private Long idPqrsd; // Unique identifier for the PQRSD case

    // ===== Relationships to users and officials =====
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioEntity usuario; // Citizen (user) who created the request

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_funcionario")
    private FuncionarioEntity funcionario; 
    // Optional: Official assigned to handle this PQRSD (may be null until assignment)

    // ===== Core Metadata =====
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_pqrsd", nullable = false, length = 50)
    private TipoPqrsd tipoPqrsd; // Type of request (petition, complaint, claim, etc.)

    @NotNull
    @Size(max = 200)
    @Column(name = "asunto", length = 200, nullable = false)
    private String asunto; // Subject/title of the request

    @NotNull
    @Size(max = 1000)
    @Column(name = "descripcion", length = 1000, nullable = false)
    private String descripcion; // Detailed description provided by the citizen

    @NotNull
    @Column(name = "fecha_radicado", nullable = false)
    private LocalDateTime fechaRadicado; 
    // Filing date (automatically set on creation if not provided)

    @NotNull
    @Size(max = 20)
    @Column(name = "radicado", length = 20, nullable = false, unique = true)
    private String radicado; // Unique tracking number or filing code

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 50)
    private EstadoPqrsd estado; // Current status of the request (e.g., OPEN, CLOSED)

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_llegada", nullable = false, length = 50)
    private TipoLlegada tipoLlegada; // Channel used to submit the request (e.g., email, web form)

    @Column(name = "canti_dias")
    private Integer cantiDias; 
    // Number of days used for tracking resolution deadlines (nullable)

    // ===== Specific fields depending on PQRSD type =====
    @Size(max = 250)
    @Column(name = "documento_solicitado", length = 250)
    private String documentoSolicitado; // If a specific document was requested

    @Size(max = 250)
    @Column(name = "tema_consulta", length = 250)
    private String temaConsulta; // Topic of consultation

    @Size(max = 250)
    @Column(name = "entidad_remitente", length = 250)
    private String entidadRemitente; // Referring institution/entity

    @Size(max = 150)
    @Column(name = "cargo_autoridad", length = 150)
    private String cargoAutoridad; // Role/position of the authority involved

    @Size(max = 300)
    @Column(name = "personas_involucradas", length = 300)
    private String personasInvolucradas; // Names of individuals involved in the case

    @Column(name = "fecha_hecho")
    private LocalDate fechaHecho; // Date of the incident (if applicable)

    @Size(max = 250)
    @Column(name = "lugar_hecho", length = 250)
    private String lugarHecho; // Place of the incident

    @Size(max = 250)
    @Column(name = "ubicacion_riesgo", length = 250)
    private String ubicacionRiesgo; // Location with potential risk involved

    @Size(max = 150)
    @Column(name = "contacto_inmediato", length = 150)
    private String contactoInmediato; // Immediate contact person in emergencies

    // ===== Child Relationships =====
    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AdjuntoEntity> adjuntos = new ArrayList<>();
    // Files attached by the user or the official related to this request

    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdMensajeEntity> mensajes = new ArrayList<>();
    // Messages or communications exchanged within the handling of this PQRSD

    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdHistorialEstadoEntity> historialEstados = new ArrayList<>();
    // Log of status changes (tracks lifecycle history)

    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RespuestaEntity> respuestas = new ArrayList<>();
    // Responses generated by officials regarding this PQRSD

    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EncuestaEntity> encuestas = new ArrayList<>();
    // Surveys provided to the citizen for evaluating the service received

    // ===== Lifecycle Callback =====
    @PrePersist
    public void prePersist() {
        // Automatically set the filing date if not provided explicitly
        if (this.fechaRadicado == null) {
            this.fechaRadicado = LocalDateTime.now();
        }
    }
}

/*
 * ===== Technical Summary =====
 * The PqrsdEntity class models the core record of the PQRSD system,
 * representing citizen-submitted petitions, complaints, claims, suggestions, and reports.
 * It stores identification, description, filing date, status, type, and additional fields depending on the case.
 * The entity also maintains relationships with attachments, messages, state change history, responses, and surveys.
 * This class ensures complete traceability of each request’s lifecycle, from submission to closure.
 */
