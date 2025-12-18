package com.churninsight.repository;

import com.churninsight.entity.Prediction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Repositorio para la entidad Prediction
 * 
 * Define las operaciones de base de datos para gestionar predicciones de churn.
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Repository
public interface PredictionRepository extends JpaRepository<Prediction, UUID> {

    // ===================== BÚSQUEDAS BÁSICAS =====================
    
    /**
     * Obtiene todas las predicciones de un cliente específico
     * 
     * @param customerId ID del cliente
     * @return Lista de todas las predicciones del cliente
     */
    List<Prediction> findByCustomerId(String customerId);

    /**
     * Obtiene la predicción más reciente de un cliente
     * 
     * @param customerId ID del cliente
     * @return La predicción más reciente si existe
     */
    @Query("SELECT p FROM Prediction p WHERE p.customerId = :customerId ORDER BY p.createdAt DESC LIMIT 1")
    Prediction findLatestByCustomerId(@Param("customerId") String customerId);

    /**
     * Obtiene todas las predicciones con paginación
     * 
     * @param pageable Información de paginación
     * @return Página de predicciones
     */
    Page<Prediction> findAll(Pageable pageable);

    // ===================== BÚSQUEDAS POR RIESGO =====================
    
    /**
     * Obtiene predicciones de clientes en ALTO riesgo (probabilidad > 0.7)
     * 
     * @return Lista de predicciones de alto riesgo
     */
    @Query("SELECT p FROM Prediction p WHERE p.churnProbability > 0.7 ORDER BY p.churnProbability DESC")
    List<Prediction> findHighRiskPredictions();

    /**
     * Obtiene predicciones de clientes en MEDIO riesgo (0.4 a 0.7)
     * 
     * @return Lista de predicciones de riesgo medio
     */
    @Query("SELECT p FROM Prediction p WHERE p.churnProbability BETWEEN 0.4 AND 0.7 ORDER BY p.churnProbability DESC")
    List<Prediction> findMediumRiskPredictions();

    /**
     * Obtiene predicciones de clientes en BAJO riesgo (< 0.4)
     * 
     * @return Lista de predicciones de bajo riesgo
     */
    @Query("SELECT p FROM Prediction p WHERE p.churnProbability < 0.4 ORDER BY p.churnProbability ASC")
    List<Prediction> findLowRiskPredictions();

    /**
     * Cuenta cuántas predicciones indican churn (predicción = true)
     * 
     * @return Número de predicciones positivas de churn
     */
    @Query("SELECT COUNT(p) FROM Prediction p WHERE p.churnPrediction = true")
    Long countPredictedChurn();

    /**
     * Obtiene la probabilidad promedio de churn
     * 
     * @return Promedio de probabilidades (0 a 1)
     */
    @Query("SELECT AVG(p.churnProbability) FROM Prediction p")
    Double getAverageChurnProbability();

    // ===================== BÚSQUEDAS POR CONFIANZA =====================
    
    /**
     * Obtiene predicciones con ALTA confianza (> 0.8)
     * 
     * @return Lista de predicciones muy confiables
     */
    @Query("SELECT p FROM Prediction p WHERE p.confidence > 0.8 ORDER BY p.confidence DESC")
    List<Prediction> findHighConfidencePredictions();

    /**
     * Obtiene predicciones con BAJA confianza (< 0.6)
     * Estas pueden necesitar revisión manual
     * 
     * @return Lista de predicciones poco confiables
     */
    @Query("SELECT p FROM Prediction p WHERE p.confidence < 0.6 ORDER BY p.confidence ASC")
    List<Prediction> findLowConfidencePredictions();

    /**
     * Obtiene predicciones de ALTO riesgo con ALTA confianza
     * Estas son las más importantes para actuar
     * 
     * @return Lista de predicciones críticas
     */
    @Query("SELECT p FROM Prediction p WHERE p.churnProbability > 0.7 AND p.confidence > 0.8 ORDER BY p.churnProbability DESC")
    List<Prediction> findCriticalRiskPredictions();

    // ===================== BÚSQUEDAS TEMPORALES =====================
    
    /**
     * Obtiene todas las predicciones realizadas después de una fecha
     * 
     * @param fromDate Fecha desde la cual buscar
     * @return Lista de predicciones realizadas después de esa fecha
     */
    @Query("SELECT p FROM Prediction p WHERE p.createdAt > :fromDate ORDER BY p.createdAt DESC")
    List<Prediction> findPredictionsSince(@Param("fromDate") LocalDateTime fromDate);

    /**
     * Obtiene predicciones realizadas en un rango de fechas
     * 
     * @param startDate Fecha inicial
     * @param endDate Fecha final
     * @return Lista de predicciones en ese período
     */
    @Query("SELECT p FROM Prediction p WHERE p.createdAt BETWEEN :startDate AND :endDate ORDER BY p.createdAt DESC")
    List<Prediction> findPredictionsInDateRange(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );

    // ===================== BÚSQUEDAS COMPLEJAS =====================
    
    /**
     * Obtiene predicciones ordenadas por probabilidad de churn (descendente)
     * 
     * @param pageable Información de paginación
     * @return Página de predicciones ordenadas por riesgo
     */
    @Query("SELECT p FROM Prediction p ORDER BY p.churnProbability DESC")
    Page<Prediction> findAllOrderByChurnProbability(Pageable pageable);

    /**
     * Obtiene la predicción con la mayor probabilidad de churn
     * 
     * @return La predicción con el cliente más en riesgo
     */
    @Query("SELECT p FROM Prediction p ORDER BY p.churnProbability DESC LIMIT 1")
    Prediction findMostRiskyPrediction();

    /**
     * Verifica si ya existe una predicción para un cliente específico
     * 
     * @param customerId ID del cliente
     * @return true si existe al menos una predicción
     */
    boolean existsByCustomerId(String customerId);
}
