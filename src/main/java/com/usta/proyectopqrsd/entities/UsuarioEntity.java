package com.usta.proyectopqrsd.entities;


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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_solicitante", nullable = false, length = 50)
    private TipoSolicitante tipoSolicitante;

    @Size(max = 200)
    @Column(name = "nombre", length = 200)
    private String nombre;

    @Size(max = 50)
    @Column(name = "identificacion", length = 50)
    private String identificacion;

    @NotNull
    @Email
    @Size(max = 150)
    @Column(name = "correo", length = 150, nullable = false)
    private String correo;

    @Size(max = 50)
    @Column(name = "telefono", length = 50)
    private String telefono;

    @Size(max = 250)
    @Column(name = "direccion", length = 250)
    private String direccion;

    // Solo jurídicas
    @Size(max = 250)
    @Column(name = "razon_social", length = 250)
    private String razonSocial;

    @Size(max = 50)
    @Column(name = "nit", length = 50)
    private String nit;

    // Solo periodistas
    @Size(max = 200)
    @Column(name = "medio_comunicacion", length = 200)
    private String medioComunicacion;

    // Solo concejal
    @Size(max = 200)
    @Column(name = "corporacion", length = 200)
    private String corporacion;

    // Solo autoridades
    @Size(max = 200)
    @Column(name = "cargo", length = 200)
    private String cargo;

    @NotNull
    @Column(name = "acepto_tratamiento", nullable = false)
    private Boolean aceptoTratamiento = Boolean.TRUE;

    // Relaciones
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdEntity> pqrsds = new ArrayList<>();

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdMensajeEntity> mensajes = new ArrayList<>();
}