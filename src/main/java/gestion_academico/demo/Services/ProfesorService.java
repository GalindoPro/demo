package gestion_academico.demo.Services;

import gestion_academico.demo.DTOs.ProfesorDTO;
import gestion_academico.demo.Entity.Profesor;
import gestion_academico.demo.Repositories.ProfesorRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProfesorService {
    private final ProfesorRepository profesorRepository;
    private final ModelMapper modelMapper;

    public ProfesorDTO createProfesor(ProfesorDTO profesorDTO) {
        Profesor profesor = modelMapper.map(profesorDTO, Profesor.class);
        Profesor savedProfesor = profesorRepository.save(profesor);
        return modelMapper.map(savedProfesor, ProfesorDTO.class);
    }

    public List<ProfesorDTO> getAllProfesores() {
        return profesorRepository.findAll().stream()
                .map(profesor -> modelMapper.map(profesor, ProfesorDTO.class))
                .collect(Collectors.toList());
    }
}