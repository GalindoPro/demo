package gestion_academico.demo.DTOs;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteDTO {
    private Integer idEstudiante;
    private String nombre;
    private String email;
    private LocalDate fechaNacimiento;
    private String carrera;
    private Integer añoIngreso;
}
