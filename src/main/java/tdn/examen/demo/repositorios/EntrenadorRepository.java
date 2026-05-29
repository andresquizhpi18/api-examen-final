package tdn.examen.demo.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import tdn.examen.demo.modelos.Entrenador;

public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
}