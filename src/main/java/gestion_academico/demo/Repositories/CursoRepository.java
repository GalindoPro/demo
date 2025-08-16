package gestion_academico.demo.Repositories;

import gestion_academico.demo.Entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Integer> {
    // Puedes agregar métodos personalizados si lo necesitas
}
