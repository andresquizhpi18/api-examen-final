package tdn.examen.demo.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import tdn.examen.demo.modelos.Membresia;

public interface MembresiaRepository extends JpaRepository<Membresia, Long> {
}