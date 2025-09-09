package com.usta.proyectopqrsd.entities;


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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_respuesta")
    private Long idRespuesta;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pqrsd", nullable = false)
    private PqrsdEntity pqrsd;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_funcionario", nullable = false)
    private FuncionarioEntity funcionario;

    @Size(max = 1000)
    @Column(name = "texto_respuesta", length = 1000)
    private String textoRespuesta;

    @Column(name = "fecha_respuesta", nullable = false)
    private LocalDateTime fechaRespuesta;

    @NotNull
    @Column(name = "cant_respuesta", nullable = false)
    private Long cantRespuesta;

    @Size(max = 500)
    @Column(name = "adjunto_respuesta", length = 500)
    private String adjuntoRespuesta;

    @NotNull
    @Column(name = "es_final", nullable = false)
    private Boolean esFinal = Boolean.FALSE;

    @OneToMany(mappedBy = "respuesta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AdjuntoRespuestaEntity> adjuntos = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (this.fechaRespuesta == null) {
            this.fechaRespuesta = LocalDateTime.now();
        }
    }
}