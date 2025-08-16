package gestion_academico.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteCursoId implements Serializable {

    @Column(name = "id_estudiante")
    private Integer idEstudiante;

    @Column(name = "id_curso")
    private Integer idCurso;
}
