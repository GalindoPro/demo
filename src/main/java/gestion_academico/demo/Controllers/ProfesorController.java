package gestion_academico.demo.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import gestion_academico.demo.DTOs.ProfesorDTO;
import gestion_academico.demo.Services.ProfesorService;

import java.util.List;

@RestController
@RequestMapping("/api/profesores")
@AllArgsConstructor
public class ProfesorController {
    private final ProfesorService profesorService;

    @PostMapping
    public ResponseEntity<ProfesorDTO> createProfesor(@RequestBody ProfesorDTO profesorDTO) {
        return new ResponseEntity<>(profesorService.createProfesor(profesorDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProfesorDTO>> getAllProfesores() {
        return ResponseEntity.ok(profesorService.getAllProfesores());
    }
}