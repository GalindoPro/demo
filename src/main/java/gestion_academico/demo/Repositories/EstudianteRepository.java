package gestion_academico.demo.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import gestion_academico.demo.Entity.Estudiante;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
}