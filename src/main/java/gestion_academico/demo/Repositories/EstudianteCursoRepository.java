package gestion_academico.demo.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import gestion_academico.demo.Entity.EstudianteCurso;
import gestion_academico.demo.Entity.EstudianteCursoId;

public interface EstudianteCursoRepository extends JpaRepository<EstudianteCurso, EstudianteCursoId> {
}