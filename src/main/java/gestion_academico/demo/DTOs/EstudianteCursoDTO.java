package gestion_academico.demo.DTOs;

import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteCursoDTO {

    private Integer idEstudiante;
    private Integer idCurso;
    private LocalDateTime fechaInscripcion;
    private BigDecimal notaFinal;
}
