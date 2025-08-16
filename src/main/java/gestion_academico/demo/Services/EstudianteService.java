package gestion_academico.demo.Services;

import gestion_academico.demo.DTOs.EstudianteDTO;
import gestion_academico.demo.Entity.Estudiante;
import gestion_academico.demo.Repositories.EstudianteRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EstudianteService {
    private final EstudianteRepository estudianteRepository;
    private final ModelMapper modelMapper;  // Corregido: usa ModelMapper correcto

    public EstudianteDTO createEstudiante(EstudianteDTO estudianteDTO) {
        // Corregido: usa la entidad Estudiante en lugar de EstudianteController
        Estudiante estudiante = modelMapper.map(estudianteDTO, Estudiante.class);
        Estudiante savedEstudiante = estudianteRepository.save(estudiante);
        return modelMapper.map(savedEstudiante, EstudianteDTO.class);
    }

    public List<EstudianteDTO> getAllEstudiantes() {
        return estudianteRepository.findAll().stream()
                .map(estudiante -> modelMapper.map(estudiante, EstudianteDTO.class))
                .collect(Collectors.toList());
    }
}