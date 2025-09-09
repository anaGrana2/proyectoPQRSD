package com.usta.proyectopqrsd.entities;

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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pqrsd")
    private Long idPqrsd;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private UsuarioEntity usuario;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_pqrsd", nullable = false, length = 50)
    private TipoPqrsd tipoPqrsd;

    @NotNull
    @Size(max = 200)
    @Column(name = "asunto", length = 200, nullable = false)
    private String asunto;

    @NotNull
    @Size(max = 1000)
    @Column(name = "descripcion", length = 1000, nullable = false)
    private String descripcion;

    //DEPENDENCIA

    @NotNull
    @Column(name = "fecha_radicado", nullable = false)
    private LocalDateTime fechaRadicado;

    @NotNull
    @Size(max = 20)
    @Column(name = "radicado", length = 20, nullable = false, unique = true)
    private String radicado;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 50)
    private EstadoPqrsd estado;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_llegada", nullable = false, length = 50)
    private TipoLlegada tipoLlegada;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_funcionario")
    private FuncionarioEntity funcionario;

    @Column(name = "canti_dias")
    private Integer cantiDias;

    // Campos específicos
    @Size(max = 250)
    @Column(name = "documento_solicitado", length = 250)
    private String documentoSolicitado;

    @Size(max = 250)
    @Column(name = "tema_consulta", length = 250)
    private String temaConsulta;

    @Size(max = 250)
    @Column(name = "entidad_remitente", length = 250)
    private String entidadRemitente;

    @Size(max = 150)
    @Column(name = "cargo_autoridad", length = 150)
    private String cargoAutoridad;

    @Size(max = 300)
    @Column(name = "personas_involucradas", length = 300)
    private String personasInvolucradas;

    @Column(name = "fecha_hecho")
    private LocalDate fechaHecho;

    @Size(max = 250)
    @Column(name = "lugar_hecho", length = 250)
    private String lugarHecho;

    @Size(max = 250)
    @Column(name = "ubicacion_riesgo", length = 250)
    private String ubicacionRiesgo;

    @Size(max = 150)
    @Column(name = "contacto_inmediato", length = 150)
    private String contactoInmediato;

    // Relaciones hijas
    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AdjuntoEntity> adjuntos = new ArrayList<>();

    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdMensajeEntity> mensajes = new ArrayList<>();

    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PqrsdHistorialEstadoEntity> historialEstados = new ArrayList<>();

    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RespuestaEntity> respuestas = new ArrayList<>();

    @OneToMany(mappedBy = "pqrsd", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EncuestaEntity> encuestas = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (this.fechaRadicado == null) {
            this.fechaRadicado = LocalDateTime.now();
        }
    }
}
