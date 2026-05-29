package tdn.examen.demo.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import tdn.examen.demo.modelos.Cliente;
import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    // Funcionalidad Adicional Obligatoria: Filtro por estado
    List<Cliente> findByEstado(String estado);
}