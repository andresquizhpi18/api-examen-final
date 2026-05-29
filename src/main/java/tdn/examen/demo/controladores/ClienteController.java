package tdn.examen.demo.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tdn.examen.demo.modelos.Cliente;
import tdn.examen.demo.servicios.ClienteService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*") // Permite que Flutter (u otros frontends) se conecten sin bloqueos de seguridad CORS
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // ==========================================
    // REQUERIMIENTOS DEL CRUD COMPLETO
    // ==========================================

    // 1. Listar registros
    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listarTodos();
    }

    // 2. Buscar registros por ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Long id) {
        return clienteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Crear registros
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Cliente cliente) {
        try {
            Cliente nuevoCliente = clienteService.guardar(cliente);
            return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED); // Devuelve código 201
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage()); // Devuelve código 400 si la fecha es inválida
        }
    }

    // 4. Actualizar registros
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Cliente detalles) {
        return clienteService.buscarPorId(id).map(clienteExistente -> {
            clienteExistente.setNombreCompleto(detalles.getNombreCompleto());
            clienteExistente.setCedula(detalles.getCedula());
            clienteExistente.setEstado(detalles.getEstado());
            clienteExistente.setFechaInicio(detalles.getFechaInicio());
            clienteExistente.setFechaVencimiento(detalles.getFechaVencimiento());
            // Actualizar relaciones
            clienteExistente.setMembresia(detalles.getMembresia());
            clienteExistente.setEntrenador(detalles.getEntrenador());
            
            try {
                return ResponseEntity.ok(clienteService.guardar(clienteExistente));
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(e.getMessage());
            }
        }).orElse(ResponseEntity.notFound().build()); // Devuelve código 404 si el cliente no existe
    }

    // 5. Eliminar registros
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        return clienteService.buscarPorId(id).map(cliente -> {
            clienteService.eliminar(id);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // ==========================================
    // FUNCIONALIDAD ADICIONAL OBLIGATORIA
    // ==========================================

    // Filtro por estado (Ej. /api/clientes/estado/Activo)
    @GetMapping("/estado/{estado}")
    public List<Cliente> buscarPorEstado(@PathVariable String estado) {
        return clienteService.buscarPorEstado(estado);
    }

    // Estadísticas para el Dashboard (Ej. /api/clientes/estadisticas)
    @GetMapping("/estadisticas")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticas() {
        return ResponseEntity.ok(clienteService.obtenerEstadisticas());
    }
}