package com.usta.proyectopqrsd.entities; 

// This file defines the JPA entity for system officials (Funcionarios).
// It represents staff members who manage and interact with PQRSD (Petitions, Complaints, Claims, Suggestions, and Denunciations).
// The entity includes personal information, role, organizational unit, authentication details, 
// and establishes relationships with other entities such as PQRSD cases, messages, status history, and responses.

import com.usta.proyectopqrsd.enums.RolFuncionario;
import com.usta.proyectopqrsd.enums.TipoDependencia;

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
@EqualsAndHashCode(of = "idFuncionario")
@ToString(exclude = {"pqrsdsAsignados", "mensajes", "historialEstados", "respuestas"})
@Entity
@Table(name = "funcionarios")
public class FuncionarioEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    // ===== Primary Key =====
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_funcionario")
    private Long idFuncionario; // Unique identifier for the official

    // ===== Basic Information =====
    @NotNull
    @Size(max = 200)
    @Column(name = "nombre", length = 200, nullable = false)
    private String nombre; // Full name of the official

    @NotNull
    @Email
    @Size(max = 150)
    @Column(name = "correo", length = 150, nullable = false, unique = true)
    private String correo; // Official's email address (must be unique)

    @NotNull
    @Size(max = 200)
    @Column(name = "password", length = 200, nullable = false)
    private String password; // Encrypted password for authentication

    // ===== Role & Organization =====
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "rol", nullable = false, length = 50)
    private RolFuncionario rol; // Role of the official (e.g., ADMIN, ANALYST)

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "dependencia", nullable = false, length = 50)
    private TipoDependencia dependencia; // Department or organizational unit the official belongs to

    @Size(max = 500)
    @Column(name = "foto_perfil", length = 500)
    private String fotoPerfil; // Optional URL/path to profile picture

    // ===== Relationships with other entities =====
    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL)
    private List<PqrsdEntity> pqrsdsAsignados = new ArrayList<>();
    // List of PQRSD cases assigned to this official

    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdMensajeEntity> mensajes = new ArrayList<>();
    // Messages exchanged by this official in the PQRSD context

    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdHistorialEstadoEntity> historialEstados = new ArrayList<>();
    // Records of PQRSD status changes made by this official

    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RespuestaEntity> respuestas = new ArrayList<>();
    // Responses issued by this official to citizens’ PQRSD submissions

    // ===== Getters and Setters (explicitly defined despite Lombok) =====
    // These methods provide access to key attributes and may serve
    // for customization, API contracts, or framework compatibility.

    public Long getId() { return idFuncionario; }
    public void setId(Long id) { this.idFuncionario = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public RolFuncionario getRol() { return rol; }
    public void setRol(RolFuncionario rol) { this.rol = rol; }

    public TipoDependencia getDependencia() { return dependencia; }
    public void setDependencia(TipoDependencia dependencia) { this.dependencia = dependencia; }

    public String getFotoPerfil() { return fotoPerfil; }
    public void setFotoPerfil(String fotoPerfil) { this.fotoPerfil = fotoPerfil; }
}

/*
 * ===== Technical Summary =====
 * The FuncionarioEntity class models a system official (Funcionario) in the PQRSD system.
 * It stores personal details, authentication credentials, organizational information, 
 * and links the official to their assigned PQRSD cases, messages, status change logs, and responses.
 * This entity ensures proper relational mapping for tracking accountability and responsibilities
 * of officials within the complaint/request management process.
 */
