package com.churninsight.service;

import com.churninsight.dto.CustomerDTO;
import com.churninsight.entity.Customer;
import com.churninsight.repository.CustomerRepository;
import com.churninsight.util.TelcoCSVParser;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Servicio de Customers (Clientes)
 * 
 * Contiene toda la lógica de negocio relacionada con clientes:
 * - Obtener clientes
 * - Crear/actualizar clientes
 * - Calcular estadísticas
 * - Validaciones de negocio
 * 
 * La capa de servicio es intermedia entre:
 * - Controller (API REST) ↔ Service (Lógica) ↔ Repository (BD)
 * 
 * @Slf4j = Anotación Lombok que genera automáticamente un logger
 * @Service = Indica que esto es un servicio de Spring
 * @Transactional = Cada método es una transacción de BD
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

    /**
     * Inyección de dependencia del repositorio
     * Spring automáticamente proporciona una instancia
     */
    private final CustomerRepository customerRepository;
    
    /**
     * Parser CSV para importar clientes
     */
    private final TelcoCSVParser telcoCSVParser;

    // ===================== MÉTODOS DE LECTURA =====================

    /**
     * Obtiene todos los clientes (con paginación)
     * 
     * @param pageable Información de paginación (página, tamaño)
     * @return Página de clientes convertidos a DTO
     */
    @Transactional(readOnly = true)
    public Page<CustomerDTO> getAllCustomers(Pageable pageable) {
        // Obtener página de clientes de la BD
        Page<Customer> customers = customerRepository.findAll(pageable);
        
        // Convertir cada Customer a CustomerDTO
        return customers.map(this::convertToDTO);
    }

    /**
     * Obtiene un cliente específico por su ID de base de datos
     * 
     * @param id UUID del cliente en la base de datos
     * @return DTO del cliente
     * @throws RuntimeException si el cliente no existe
     */
    @Transactional(readOnly = true)
    public CustomerDTO getCustomerById(UUID id) {
        // Buscar en la BD, si no existe lanzar excepción
        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
        
        return convertToDTO(customer);
    }

    /**
     * Obtiene un cliente por su customerId (ID visible)
     * 
     * @param customerId Ejemplo: "7590-VHVEG"
     * @return DTO del cliente
     * @throws RuntimeException si el cliente no existe
     */
    @Transactional(readOnly = true)
    public CustomerDTO getCustomerByCustomerId(String customerId) {
        Customer customer = customerRepository.findByCustomerId(customerId)
            .orElseThrow(() -> new RuntimeException("Cliente no encontrado: " + customerId));
        
        return convertToDTO(customer);
    }

    // ===================== ESTADÍSTICAS =====================

    /**
     * Obtiene el número total de clientes
     * 
     * @return Total de clientes en la BD
     */
    @Transactional(readOnly = true)
    public Long getTotalCustomersCount() {
        Long total = customerRepository.count();
        return total;
    }

    /**
     * Obtiene el número de clientes que han hecho churn
     * 
     * @return Total de clientes con churn = "Yes"
     */
    @Transactional(readOnly = true)
    public Long getChurnedCustomersCount() {
        Long count = customerRepository.countChurnedCustomers();
        return count;
    }

    /**
     * Obtiene la tasa de churn (porcentaje)
     * 
     * @return Porcentaje de clientes que han hecho churn (0-100)
     */
    @Transactional(readOnly = true)
    public Double getChurnRate() {
        Double rate = customerRepository.getChurnRate();
        return rate != null ? rate : 0.0;
    }

    /**
     * Obtiene todos los clientes que han hecho churn
     * 
     * @return Lista de clientes con churn
     */
    @Transactional(readOnly = true)
    public List<CustomerDTO> getChurnedCustomers() {
        List<Customer> churned = customerRepository.findAllChurnedCustomers();
        
        return churned.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    /**
     * Obtiene todos los clientes activos (sin churn)
     * 
     * @return Lista de clientes activos
     */
    @Transactional(readOnly = true)
    public List<CustomerDTO> getActiveCustomers() {
        List<Customer> active = customerRepository.findAllActiveCustomers();
        
        return active.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    // ===================== MÉTODO AUXILIAR DE CONVERSIÓN =====================

    /**
     * Convierte una entidad Customer a DTO
     * 
     * Esto es importante porque:
     * 1. El DTO controla qué datos se envían al frontend
     * 2. Evita problemas de serialización de JPA
     * 3. Proporciona una interfaz estable para la API
     * 
     * @param customer Entidad JPA de Customer
     * @return DTO del customer para el API
     */
    private CustomerDTO convertToDTO(Customer customer) {
        return CustomerDTO.builder()
            .id(customer.getId())
            .customerId(customer.getCustomerId())
            .gender(customer.getGender())
            .seniorCitizen(customer.getSeniorCitizen())
            .partner(customer.getPartner())
            .dependents(customer.getDependents())
            .tenure(customer.getTenure())
            .phoneService(customer.getPhoneService())
            .multipleLines(customer.getMultipleLines())
            .internetService(customer.getInternetService())
            .onlineSecurity(customer.getOnlineSecurity())
            .onlineBackup(customer.getOnlineBackup())
            .deviceProtection(customer.getDeviceProtection())
            .techSupport(customer.getTechSupport())
            .streamingTv(customer.getStreamingTv())
            .streamingMovies(customer.getStreamingMovies())
            .contract(customer.getContract())
            .paperlessBilling(customer.getPaperlessBilling())
            .paymentMethod(customer.getPaymentMethod())
            .monthlyCharges(customer.getMonthlyCharges())
            .totalCharges(customer.getTotalCharges())
            .churn(customer.getChurn())
            .createdAt(customer.getCreatedAt())
            .updatedAt(customer.getUpdatedAt())
            .build();
    }

    /**
     * Busca clientes por término (búsqueda simple)
     * 
     * @param searchTerm Término a buscar
     * @param pageable Paginación
     * @return Página de clientes encontrados
     */
    @Transactional(readOnly = true)
    public Page<CustomerDTO> searchCustomers(String searchTerm, Pageable pageable) {
        Page<Customer> results = customerRepository.findByCustomerIdContainingIgnoreCase(searchTerm, pageable);
        return results.map(this::convertToDTO);
    }

    // ===================== IMPORTAR CSV =====================

    /**
     * Importa clientes desde un archivo CSV
     * 
     * Proceso:
     * 1. Parsear el archivo CSV
     * 2. Validar datos
     * 3. Evitar duplicados
     * 4. Guardar en batch en BD
     * 5. Retornar resumen del resultado
     * 
     * @param file Archivo CSV con clientes
     * @return Mapa con estadísticas de importación
     */
    public Map<String, Object> importCustomersFromCSV(MultipartFile file) {
        Map<String, Object> result = new HashMap<>();
        long startTime = System.currentTimeMillis();
        
        try {
            // 1️⃣ Validar archivo
            if (file.isEmpty()) {
                throw new IllegalArgumentException("El archivo está vacío");
            }
            
            if (!file.getOriginalFilename().endsWith(".csv")) {
                throw new IllegalArgumentException("El archivo debe ser CSV");
            }
            
            // 2️⃣ Parsear CSV a Customer objects
            List<Customer> customersToImport = telcoCSVParser.parseCSV(file);
            
            if (customersToImport.isEmpty()) {
                throw new IllegalArgumentException("El CSV no contiene datos");
            }
            
            // 3️⃣ Filtrar duplicados (si ya existen por customerId)
            int totalParsed = customersToImport.size();
            int duplicates = 0;
            
            List<Customer> customersToSave = new ArrayList<>();
            for (Customer customer : customersToImport) {
                // Verificar si ya existe
                if (customerRepository.findByCustomerId(customer.getCustomerId()).isEmpty()) {
                    customersToSave.add(customer);
                } else {
                    duplicates++;
                }
            }
            
            // 4️⃣ Guardar en batch
            if (!customersToSave.isEmpty()) {
                List<Customer> saved = customerRepository.saveAll(customersToSave);
            }
            
            // 5️⃣ Calcular tiempo
            long endTime = System.currentTimeMillis();
            long durationMs = endTime - startTime;
            
            // Construir respuesta
            result.put("success", true);
            result.put("totalParsed", totalParsed);
            result.put("duplicates", duplicates);
            result.put("saved", customersToSave.size());
            result.put("durationMs", durationMs);
            result.put("message", String.format(
                "Importación completada: %d clientes importados, %d duplicados omitidos en %dms",
                customersToSave.size(), duplicates, durationMs
            ));
            
        } catch (IOException e) {
            result.put("success", false);
            result.put("error", "Error al leer archivo: " + e.getMessage());
            
        } catch (IllegalArgumentException e) {
            result.put("success", false);
            result.put("error", e.getMessage());
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", "Error inesperado: " + e.getMessage());
        }
        
        return result;
    }
}
