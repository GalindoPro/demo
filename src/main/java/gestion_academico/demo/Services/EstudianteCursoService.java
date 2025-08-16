package gestion_academico.demo.Services;

import gestion_academico.demo.DTOs.EstudianteCursoDTO;
import gestion_academico.demo.Entity.*;
import gestion_academico.demo.Repositories.*;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EstudianteCursoService {

    private final EstudianteRepository estudianteRepository;
    private final CursoRepository cursoRepository;
    private final EstudianteCursoRepository estudianteCursoRepository;
    private final ModelMapper modelMapper;

    public EstudianteCursoDTO asignarCursoAEstudiante(EstudianteCursoDTO dto) {
        // Validar existencia de estudiante
        Estudiante estudiante = estudianteRepository.findById(dto.getIdEstudiante())
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado con ID: " + dto.getIdEstudiante()));

        // Validar existencia de curso
        Curso curso = cursoRepository.findById(dto.getIdCurso())
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado con ID: " + dto.getIdCurso()));

        // Crear clave compuesta
        EstudianteCursoId id = new EstudianteCursoId(dto.getIdEstudiante(), dto.getIdCurso());

        // Verificar si ya existe la inscripción
        if (estudianteCursoRepository.existsById(id)) {
            throw new IllegalArgumentException("El estudiante ya está inscrito en este curso");
        }

        // Crear entidad
        EstudianteCurso inscripcion = new EstudianteCurso();
        inscripcion.setId(id);
        inscripcion.setFechaInscripcion(dto.getFechaInscripcion());
        inscripcion.setNotaFinal(dto.getNotaFinal());

        // Guardar inscripción
        EstudianteCurso guardado = estudianteCursoRepository.save(inscripcion);

        // Retornar DTO
        return modelMapper.map(guardado, EstudianteCursoDTO.class);
    }
}
