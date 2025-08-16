package gestion_academico.demo.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import gestion_academico.demo.Entity.Profesor;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
}