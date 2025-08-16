package gestion_academico.demo.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "estudiante_curso")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteCurso {

    @EmbeddedId
    private EstudianteCursoId id;

    @Column(name = "fecha_inscripcion")
    private LocalDateTime fechaInscripcion;

    @Column(name = "nota_final")
    private BigDecimal notaFinal;

    // Relaciones (opcional, si usas @ManyToOne)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estudiante", insertable = false, updatable = false)
    private Estudiante estudiante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_curso", insertable = false, updatable = false)
    private Curso curso;
}
