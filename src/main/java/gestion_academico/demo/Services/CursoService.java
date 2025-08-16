package gestion_academico.demo.Services;

import gestion_academico.demo.Entity.Curso;
import gestion_academico.demo.Repositories.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    // Crear o actualizar un curso
    public Curso guardarCurso(Curso curso) {
        if (curso.getNombre() == null || curso.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del curso no puede estar vacío");
        }
        return cursoRepository.save(curso);
    }

    // Obtener todos los cursos
    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }

    // Buscar curso por ID
    public Curso obtenerCursoPorId(Integer idCurso) {
        return cursoRepository.findById(idCurso)
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado con ID: " + idCurso));
    }

    // Eliminar curso por ID
    public void eliminarCurso(Integer idCurso) {
        if (!cursoRepository.existsById(idCurso)) {
            throw new IllegalArgumentException("No se puede eliminar. Curso no existe con ID: " + idCurso);
        }
        cursoRepository.deleteById(idCurso);
    }

    // Verificar si existe un curso
    public boolean existeCurso(Integer idCurso) {
        return cursoRepository.existsById(idCurso);
    }
}
