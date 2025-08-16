package gestion_academico.demo.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import gestion_academico.demo.DTOs.EstudianteCursoDTO;
import gestion_academico.demo.Services.EstudianteCursoService;

@RestController
@RequestMapping("/api/inscripciones")
@AllArgsConstructor
public class InscripcionController {

    private final EstudianteCursoService inscripcionService;

    @PostMapping
    public ResponseEntity<EstudianteCursoDTO> createInscripcion(@RequestBody EstudianteCursoDTO dto) {
        EstudianteCursoDTO resultado = inscripcionService.asignarCursoAEstudiante(dto);
        return new ResponseEntity<>(resultado, HttpStatus.CREATED);
    }
}
