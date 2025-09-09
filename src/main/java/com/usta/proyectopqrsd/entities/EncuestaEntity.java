package com.usta.proyectopqrsd.entities;

import com.usta.proyectopqrsd.enums.CalificacionEncuesta;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "idEncuesta")
@Entity
@Table(name = "encuestas")
public class EncuestaEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_encuesta")
    private Long idEncuesta;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pqrsd", nullable = false)
    private PqrsdEntity pqrsd;

    @Enumerated(EnumType.STRING)
    @Column(name = "oportunidad", nullable = false, length = 50)
    private CalificacionEncuesta oportunidad;

    @Enumerated(EnumType.STRING)
    @Column(name = "claridad", nullable = false, length = 50)
    private CalificacionEncuesta claridad;

    @Enumerated(EnumType.STRING)
    @Column(name = "pertinencia", nullable = false, length = 50)
    private CalificacionEncuesta pertinencia;

    @Column(name = "fecha_respuesta", nullable = false)
    private LocalDateTime fechaRespuesta;

    @PrePersist
    public void prePersist() {
        if (this.fechaRespuesta == null) {
            this.fechaRespuesta = LocalDateTime.now();
        }
    }
}
