package tdn.examen.demo.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tdn.examen.demo.modelos.Cliente;
import tdn.examen.demo.repositorios.ClienteRepository;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // CRUD: 1. Listar todos
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    // CRUD: 2. Buscar por ID
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    // CRUD: 3. Crear o Actualizar (Con Regla de Negocio)
    public Cliente guardar(Cliente cliente) {
        // Regla de Negocio: Validar que la membresía no venza antes de iniciar
        if (cliente.getFechaVencimiento().isBefore(cliente.getFechaInicio())) {
            throw new IllegalArgumentException("La fecha de vencimiento no puede ser anterior a la de inicio.");
        }
        return clienteRepository.save(cliente);
    }

    // CRUD: 4. Eliminar
    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }

    // =======================================================
    // FUNCIONALIDAD ADICIONAL OBLIGATORIA (Requisito del Examen)
    // =======================================================

    // 1. Filtro: Buscar clientes por su estado (Activo/Inactivo)
    public List<Cliente> buscarPorEstado(String estado) {
        return clienteRepository.findByEstado(estado);
    }

    // 2. Cálculos/Estadísticas: Contar totales para el Dashboard
    public Map<String, Object> obtenerEstadisticas() {
        Map<String, Object> stats = new HashMap<>();
        long total = clienteRepository.count();
        long activos = clienteRepository.findByEstado("Activo").size();
        long inactivos = clienteRepository.findByEstado("Inactivo").size();

        stats.put("totalClientes", total);
        stats.put("clientesActivos", activos);
        stats.put("clientesInactivos", inactivos);
        
        return stats;
    }
}
