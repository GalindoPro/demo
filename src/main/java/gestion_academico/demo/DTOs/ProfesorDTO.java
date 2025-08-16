package gestion_academico.demo.DTOs;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProfesorDTO {
    private Long idProfesor;
    private String nombre;
    private String email;
    private String especialidad;
    private String telefono;
    private LocalDate fechaContratacion;
}