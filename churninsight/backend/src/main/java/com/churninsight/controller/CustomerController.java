package com.churninsight.controller;

import com.churninsight.dto.CustomerDTO;
import com.churninsight.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Controlador REST para Customers (Clientes)
 * 
 * Maneja todas las solicitudes HTTP relacionadas con clientes.
 * 
 * Rutas:
 * - GET    /api/customers              → Listar todos
 * - GET    /api/customers/{id}         → Obtener uno
 * - GET    /api/customers/search       → Buscar
 * - GET    /api/customers/stats/*      → Estadísticas
 * 
 * @RestController = Controlador REST (automaticamente convierte respuestas a JSON)
 * @RequestMapping = URL base para este controlador
 * @Slf4j = Logger automático
 * @Tag = Documentación Swagger
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Tag(
    name = "Customers",
    description = "Operaciones relacionadas con clientes"
)
public class CustomerController {

    /**
     * Inyección del servicio de customers
     */
    private final CustomerService customerService;

    // ===================== GET ENDPOINTS =====================

    /**
     * Obtiene todos los clientes con paginación
     * 
     * Ejemplo:
     * GET /api/customers?page=0&size=10&sort=createdAt,desc
     * 
     * @param pageable Parámetros de paginación
     * @return Página de clientes
     */
    @GetMapping
    @Operation(
        summary = "Obtener todos los clientes",
        description = "Retorna una página con todos los clientes registrados",
        tags = "Customers"
    )
    public ResponseEntity<Page<CustomerDTO>> getAllCustomers(
        @Parameter(description = "Parámetros de paginación")
        Pageable pageable
    ) {
        Page<CustomerDTO> customers = customerService.getAllCustomers(pageable);
        return ResponseEntity.ok(customers);
    }

    /**
     * Obtiene un cliente específico por su ID de BD
     * 
     * Ejemplo:
     * GET /api/customers/550e8400-e29b-41d4-a716-446655440000
     * 
     * @param id UUID del cliente
     * @return Cliente encontrado o error 404
     */
    @GetMapping("/{id}")
    @Operation(
        summary = "Obtener cliente por ID",
        description = "Retorna los detalles de un cliente específico",
        tags = "Customers"
    )
    public ResponseEntity<CustomerDTO> getCustomerById(
        @PathVariable UUID id
    ) {
        try {
            CustomerDTO customer = customerService.getCustomerById(id);
            return ResponseEntity.ok(customer);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Busca un cliente por su customerId
     * 
     * Ejemplo:
     * GET /api/customers/by-id/7590-VHVEG
     * 
     * @param customerId ID visible del cliente
     * @return Cliente encontrado o error 404
     */
    @GetMapping("/by-id/{customerId}")
    @Operation(
        summary = "Obtener cliente por customerId",
        description = "Retorna los detalles de un cliente buscando por su ID visible",
        tags = "Customers"
    )
    public ResponseEntity<CustomerDTO> getCustomerByCustomerId(
        @PathVariable String customerId
    ) {
        try {
            CustomerDTO customer = customerService.getCustomerByCustomerId(customerId);
            return ResponseEntity.ok(customer);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Busca clientes por término
     * 
     * Ejemplo:
     * GET /api/customers/search?q=7590&page=0&size=10
     * 
     * @param searchTerm Término a buscar
     * @param pageable Paginación
     * @return Página con resultados
     */
    @GetMapping("/search")
    @Operation(
        summary = "Buscar clientes",
        description = "Busca clientes por término en su ID",
        tags = "Customers"
    )
    public ResponseEntity<Page<CustomerDTO>> searchCustomers(
        @RequestParam(required = false, defaultValue = "") String q,
        Pageable pageable
    ) {
        Page<CustomerDTO> results = customerService.searchCustomers(q, pageable);
        return ResponseEntity.ok(results);
    }

    // ===================== ESTADÍSTICAS =====================

    /**
     * Obtiene estadísticas generales de clientes
     * 
     * Ejemplo:
     * GET /api/customers/stats/overview
     * 
     * @return Objeto con estadísticas
     */
    @GetMapping("/stats/overview")
    @Operation(
        summary = "Obtener estadísticas generales",
        description = "Retorna estadísticas sobre los clientes",
        tags = "Customers"
    )
    public ResponseEntity<Map<String, Object>> getOverallStats() {
        Map<String, Object> stats = new HashMap<>();
        
        try {
            Long totalCustomers = customerService.getTotalCustomersCount();
            Long churnedCustomers = customerService.getChurnedCustomersCount();
            Double churnRate = customerService.getChurnRate();
            Long activeCustomers = totalCustomers - churnedCustomers;

            stats.put("totalCustomers", totalCustomers);
            stats.put("activeCustomers", activeCustomers);
            stats.put("churnedCustomers", churnedCustomers);
            stats.put("churnRatePercent", churnRate);
            stats.put("activeRatePercent", 100.0 - churnRate);
            
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Obtiene lista de clientes con churn
     * 
     * @return Lista de clientes que han hecho churn
     */
    @GetMapping("/churned")
    @Operation(
        summary = "Obtener clientes con churn",
        description = "Retorna todos los clientes que han abandonado",
        tags = "Customers"
    )
    public ResponseEntity<List<CustomerDTO>> getChurnedCustomers() {
        List<CustomerDTO> churned = customerService.getChurnedCustomers();
        return ResponseEntity.ok(churned);
    }

    /**
     * Obtiene lista de clientes activos
     * 
     * @return Lista de clientes sin churn
     */
    @GetMapping("/active")
    @Operation(
        summary = "Obtener clientes activos",
        description = "Retorna todos los clientes activos (sin churn)",
        tags = "Customers"
    )
    public ResponseEntity<List<CustomerDTO>> getActiveCustomers() {
        List<CustomerDTO> active = customerService.getActiveCustomers();
        return ResponseEntity.ok(active);
    }

    // ===================== IMPORTAR CSV =====================

    /**
     * Importa clientes desde un archivo CSV
     * 
     * Flujo:
     * 1. Recibe archivo CSV
     * 2. Parsea y valida datos
     * 3. Evita duplicados
     * 4. Guarda en BD
     * 5. Retorna resumen
     * 
     * Ejemplo:
     * POST /api/customers/import
     * Content-Type: multipart/form-data
     * file: <archivo.csv>
     * 
     * @param file Archivo CSV a importar
     * @return Resumen de la importación
     */
    @PostMapping("/import")
    @Operation(
        summary = "Importar clientes desde CSV",
        description = "Importa un archivo CSV con clientes. Evita duplicados automáticamente.",
        tags = "Customers"
    )
    public ResponseEntity<Map<String, Object>> importCustomersFromCSV(
        @RequestParam("file") MultipartFile file
    ) {
        try {
            // Llamar servicio para importar
            Map<String, Object> result = customerService.importCustomersFromCSV(file);
            
            if ((Boolean) result.get("success")) {
                return ResponseEntity.status(HttpStatus.CREATED).body(result);
            } else {
                return ResponseEntity.badRequest().body(result);
            }
            
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", "Error al procesar archivo: " + e.getMessage());
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
