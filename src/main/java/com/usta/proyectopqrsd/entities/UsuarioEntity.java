package com.usta.proyectopqrsd.entities; 

// This file defines the JPA entity "UsuarioEntity", which represents the requester or citizen 
// interacting with the PQRSD (Petitions, Complaints, Claims, Suggestions, and Reports) system. 
// A user can be an individual, company, journalist, council member, or authority. 
// The entity stores personal, legal, and contact information, and manages relationships 
// with submitted PQRSD records and associated messages.

import com.usta.proyectopqrsd.enums.TipoSolicitante;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idUsuario")
@ToString(exclude = {"pqrsds", "mensajes"})
@Entity
@Table(name = "usuarios")
public class UsuarioEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    // ===== Primary Key =====
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;
    // Unique identifier for each user in the system.

    // ===== Core User Attributes =====
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_solicitante", nullable = false, length = 50)
    private TipoSolicitante tipoSolicitante;
    // Defines the type of requester (e.g., individual, company, journalist, council member, authority).

    @Size(max = 200)
    @Column(name = "nombre", length = 200)
    private String nombre;
    // Full name of the requester.

    @Size(max = 50)
    @Column(name = "identificacion", length = 50)
    private String identificacion;
    // National ID, passport, or identification document.

    @NotNull
    @Email
    @Size(max = 150)
    @Column(name = "correo", length = 150, nullable = false)
    private String correo;
    // Email address of the requester. Used as a mandatory contact field.

    @Size(max = 50)
    @Column(name = "telefono", length = 50)
    private String telefono;
    // Contact phone number (optional).

    @Size(max = 250)
    @Column(name = "direccion", length = 250)
    private String direccion;
    // Physical address (optional).

    // ===== Specific Fields by User Type =====
    @Size(max = 250)
    @Column(name = "razon_social", length = 250)
    private String razonSocial;
    // Legal name (only applicable for companies).

    @Size(max = 50)
    @Column(name = "nit", length = 50)
    private String nit;
    // Tax identification number (only for companies).

    @Size(max = 200)
    @Column(name = "medio_comunicacion", length = 200)
    private String medioComunicacion;
    // Media outlet (only for journalists).

    @Size(max = 200)
    @Column(name = "corporacion", length = 200)
    private String corporacion;
    // Corporation or council (only for council members).

    @Size(max = 200)
    @Column(name = "cargo", length = 200)
    private String cargo;
    // Position or title (only for authorities).

    // ===== Consent Information =====
    @NotNull
    @Column(name = "acepto_tratamiento", nullable = false)
    private Boolean aceptoTratamiento = Boolean.TRUE;
    // Indicates if the user accepted data protection and processing policies. Defaults to TRUE.

    // ===== Relationships =====
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdEntity> pqrsds = new ArrayList<>();
    // All PQRSD cases initiated by this user. Cascade ensures that if the user is deleted, 
    // their related cases are also removed.

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdMensajeEntity> mensajes = new ArrayList<>();
    // All messages (communications) submitted by the user related to PQRSD cases.
}

/*
 * ===== Technical Summary =====
 * The UsuarioEntity class represents a requester (citizen, company, journalist, council member, or authority) 
 * in the PQRSD system. It stores personal, contact, and contextual information depending on the user type. 
 * It maintains one-to-many relationships with PQRSD cases (PqrsdEntity) and messages (PqrsdMensajeEntity). 
 * The entity enforces mandatory email and consent for data processing, while providing optional fields 
 * depending on the requester's category.
 */
