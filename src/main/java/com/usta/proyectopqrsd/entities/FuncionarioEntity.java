package com.usta.proyectopqrsd.entities;


import com.usta.proyectopqrsd.enums.RolFuncionario;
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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_funcionario")
    private Long idFuncionario;

    @NotNull
    @Size(max = 200)
    @Column(name = "nombre", length = 200, nullable = false)
    private String nombre;

    @NotNull
    @Email
    @Size(max = 150)
    @Column(name = "correo", length = 150, nullable = false, unique = true)
    private String correo;

    @NotNull
    @Size(max = 200)
    @Column(name = "password", length = 200, nullable = false)
    private String password;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "rol", nullable = false, length = 50)
    private RolFuncionario rol;

    @Size(max = 150)
    @Column(name = "dependencia", length = 150)
    private String dependencia;

    @Size(max = 500)
    @Column(name = "foto_perfil", length = 500)
    private String fotoPerfil;

    // Relaciones inversas
    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL)
    private List<PqrsdEntity> pqrsdsAsignados = new ArrayList<>();

    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdMensajeEntity> mensajes = new ArrayList<>();

    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdHistorialEstadoEntity> historialEstados = new ArrayList<>();

    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RespuestaEntity> respuestas = new ArrayList<>();

    // ===== GETTERS Y SETTERS =====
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

    public String getDependencia() { return dependencia; }
    public void setDependencia(String dependencia) { this.dependencia = dependencia; }

    public String getFotoPerfil() { return fotoPerfil; }
    public void setFotoPerfil(String fotoPerfil) { this.fotoPerfil = fotoPerfil; }
}
