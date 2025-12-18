package com.churninsight.repository;

import com.churninsight.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repositorio para la entidad Customer
 * 
 * Define las operaciones de base de datos para gestionar clientes.
 * Spring Data JPA genera automáticamente la implementación de estos métodos.
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    // ===================== BÚSQUEDAS BÁSICAS =====================
    
    /**
     * Busca un cliente por su customerId
     * 
     * @param customerId ID del cliente (ejemplo: "7590-VHVEG")
     * @return Optional con el cliente si existe, vacío si no
     */
    Optional<Customer> findByCustomerId(String customerId);

    /**
     * Verifica si existe un cliente con cierto customerId
     * 
     * @param customerId ID del cliente
     * @return true si existe, false si no
     */
    boolean existsByCustomerId(String customerId);

    // ===================== BÚSQUEDAS POR CHURN =====================
    
    /**
     * Obtiene todos los clientes que han hecho churn (abandonaron)
     * 
     * @return Lista de clientes con churn = "Yes"
     */
    @Query("SELECT c FROM Customer c WHERE c.churn = 'Yes'")
    List<Customer> findAllChurnedCustomers();

    /**
     * Obtiene todos los clientes que NO han hecho churn (activos)
     * 
     * @return Lista de clientes con churn = "No"
     */
    @Query("SELECT c FROM Customer c WHERE c.churn = 'No'")
    List<Customer> findAllActiveCustomers();

    /**
     * Obtiene la cantidad total de clientes que han hecho churn
     * 
     * @return Número de clientes con churn
     */
    @Query("SELECT COUNT(c) FROM Customer c WHERE c.churn = 'Yes'")
    Long countChurnedCustomers();

    /**
     * Obtiene la tasa de churn (porcentaje)
     * 
     * @return Porcentaje de clientes que han hecho churn
     */
    @Query("SELECT CAST(COUNT(CASE WHEN c.churn = 'Yes' THEN 1 END) AS DOUBLE) * 100 / COUNT(*) FROM Customer c")
    Double getChurnRate();

    // ===================== BÚSQUEDAS POR CARACTERÍSTICAS =====================
    
    /**
     * Encuentra clientes por tipo de contrato
     * 
     * @param contract Tipo de contrato ("Month-to-month", "One year", "Two year")
     * @return Lista de clientes con ese contrato
     */
    List<Customer> findByContract(String contract);

    /**
     * Encuentra clientes por tipo de servicio de internet
     * 
     * @param internetService Tipo de servicio ("DSL", "Fiber optic", "No")
     * @return Lista de clientes con ese servicio
     */
    List<Customer> findByInternetService(String internetService);

    /**
     * Encuentra clientes por género
     * 
     * @param gender Género ("Male", "Female")
     * @return Lista de clientes con ese género
     */
    List<Customer> findByGender(String gender);

    /**
     * Encuentra clientes que son ciudadanos mayores
     * 
     * @param seniorCitizen 1 para mayores, 0 para no mayores
     * @return Lista de clientes mayores
     */
    List<Customer> findBySeniorCitizen(Integer seniorCitizen);

    // ===================== BÚSQUEDAS COMPLEJAS CON QUERY =====================
    
    /**
     * Encuentra clientes que tienen alto riesgo (alto tenure + bajo total_charges)
     * Estos son clientes que podrían estar insatisfechos
     * 
     * @param minTenure Antigüedad mínima en meses
     * @param maxTotalCharges Cargos máximos totales
     * @return Lista de clientes potencialmente en riesgo
     */
    @Query("SELECT c FROM Customer c WHERE c.tenure > :minTenure AND c.totalCharges < :maxTotalCharges")
    List<Customer> findPotentiallyAtRiskCustomers(
        @Param("minTenure") Integer minTenure,
        @Param("maxTotalCharges") java.math.BigDecimal maxTotalCharges
    );

    /**
     * Encuentra clientes nuevos (reciente tenure) que podrían ser frágiles
     * 
     * @param maxTenure Antigüedad máxima en meses
     * @return Lista de clientes nuevos
     */
    @Query("SELECT c FROM Customer c WHERE c.tenure <= :maxTenure ORDER BY c.tenure ASC")
    List<Customer> findNewCustomers(@Param("maxTenure") Integer maxTenure);

    /**
     * Obtiene clientes con paginación (útil para interfaces)
     * 
     * @param pageable Información de paginación
     * @return Página de clientes
     */
    Page<Customer> findAll(Pageable pageable);

    /**
     * Busca clientes que contengan un texto en su ID de cliente
     * (Útil para búsquedas de usuario)
     * 
     * @param customerId Fragmento de ID de cliente a buscar
     * @param pageable Información de paginación
     * @return Página de clientes encontrados
     */
    Page<Customer> findByCustomerIdContainingIgnoreCase(String customerId, Pageable pageable);

    // ===================== ESTADÍSTICAS =====================
    
    /**
     * Obtiene estadísticas de churn por contrato
     * 
     * @param contract Tipo de contrato
     * @return Cantidad de clientes con churn de ese tipo de contrato
     */
    @Query("SELECT COUNT(c) FROM Customer c WHERE c.contract = :contract AND c.churn = 'Yes'")
    Long countChurnByContract(@Param("contract") String contract);

    /**
     * Obtiene el promedio de cargos mensuales para clientes activos
     * 
     * @return Promedio en dólares
     */
    @Query("SELECT AVG(c.monthlyCharges) FROM Customer c WHERE c.churn = 'No'")
    Double getAverageMonthlyChargesForActiveCustomers();

    /**
     * Obtiene el total de ingresos mensuales
     * 
     * @return Suma de todos los cargos mensuales
     */
    @Query("SELECT SUM(c.monthlyCharges) FROM Customer c")
    java.math.BigDecimal getTotalMonthlyRevenue();

    // count() ya viene de CrudRepository de JpaRepository
}
