package tdn.examen.demo.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import tdn.examen.demo.modelos.Pago;

public interface PagoRepository extends JpaRepository<Pago, Long> {
}