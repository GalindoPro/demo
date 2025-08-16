package gestion_academico.demo.DTOs;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CursoDTO {
    private Integer idCurso;
    private String nombre;
    private String descripcion;
    private Integer creditos;
}
