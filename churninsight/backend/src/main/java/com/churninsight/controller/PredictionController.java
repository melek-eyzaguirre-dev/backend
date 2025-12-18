package com.churninsight.controller;

import com.churninsight.dto.PredictionDTO;
import com.churninsight.dto.PredictionRequestDTO;
import com.churninsight.service.PredictionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para Predicciones
 * 
 * Maneja todas las solicitudes HTTP relacionadas con predicciones de churn.
 * 
 * Rutas:
 * - POST   /api/predictions              → Realizar predicción
 * - GET    /api/predictions              → Listar predicciones
 * - GET    /api/predictions/{id}         → Obtener predicción
 * - GET    /api/predictions/stats/*      → Estadísticas
 * 
 * @RestController = Controlador REST
 * @RequestMapping = URL base
 * @Slf4j = Logger automático
 * @Tag = Documentación Swagger
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@RestController
@RequestMapping("/api/predictions")
@RequiredArgsConstructor
@Slf4j
@Tag(
    name = "Predictions",
    description = "Operaciones relacionadas con predicciones de churn"
)
public class PredictionController {

    /**
     * Inyección del servicio de predicciones
     */
    private final PredictionService predictionService;

    // ===================== POST ENDPOINTS - REALIZAR PREDICCIÓN =====================

    /**
     * Realiza una predicción de churn para un cliente
     * 
     * Este es el endpoint más importante. Recibe datos del cliente
     * y devuelve la predicción de si hará churn o no.
     * 
     * Ejemplo de request:
     * {
     *   "customerId": "7590-VHVEG",
     *   "tenure": 1,
     *   "monthlyCharges": 29.85,
     *   "totalCharges": 29.85,
     *   "contract": "Month-to-month",
     *   "internetService": "DSL",
     *   ...
     * }
     * 
     * Ejemplo de response:
     * {
     *   "id": "uuid-123",
     *   "customerId": "7590-VHVEG",
     *   "churnProbability": 0.78,
     *   "churnPrediction": true,
     *   "confidence": 0.92,
     *   "riskLevel": "ALTO",
     *   "topFeature1": "tenure",
     *   "topFeature2": "contract",
     *   ...
     * }
     * 
     * @param request Datos del cliente para predecir
     * @return Predicción generada
     */
    @PostMapping
    @Operation(
        summary = "Realizar predicción de churn",
        description = "Realiza una predicción de churn para un cliente",
        tags = "Predictions"
    )
    public ResponseEntity<?> predictChurn(
        @RequestBody PredictionRequestDTO request
    ) {
        log.info("📥 POST /api/predictions - Realizando predicción para cliente: {}", 
                 request.getCustomerId());
        
        try {
            // Validar que el customerId no esté vacío
            if (request.getCustomerId() == null || request.getCustomerId().trim().isEmpty()) {
                log.warn("⚠️ Customer ID es requerido");
                Map<String, String> error = new HashMap<>();
                error.put("error", "Customer ID es requerido");
                return ResponseEntity.badRequest().body(error);
            }

            // Llamar al servicio para hacer la predicción
            // Este servicio automáticamente:
            // 1. Llama al ML Service (FastAPI)
            // 2. Recibe la predicción
            // 3. La guarda en la BD
            // 4. La retorna
            PredictionDTO prediction = predictionService.predictChurn(request);
            
            log.info("✅ Predicción realizada: Risk Level={}, Probability={:.2f}%",
                     prediction.getRiskLevel(),
                     prediction.getChurnProbabilityPercent());
            
            return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(prediction);
                
        } catch (Exception e) {
            log.error("❌ Error en predicción: ", e);
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al realizar predicción: " + e.getMessage());
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
        }
    }

    // ===================== GET ENDPOINTS - OBTENER PREDICCIONES =====================

    /**
     * Obtiene todas las predicciones con paginación
     * 
     * Ejemplo:
     * GET /api/predictions?page=0&size=10&sort=createdAt,desc
     * 
     * @param pageable Parámetros de paginación
     * @return Página de predicciones
     */
    @GetMapping
    @Operation(
        summary = "Obtener todas las predicciones",
        description = "Retorna una página con todas las predicciones realizadas",
        tags = "Predictions"
    )
    public ResponseEntity<Page<PredictionDTO>> getAllPredictions(
        Pageable pageable
    ) {
        log.info("📥 GET /api/predictions - Obteniendo predicciones");
        
        Page<PredictionDTO> predictions = predictionService.getAllPredictions(pageable);
        log.info("✅ Se retornaron {} predicciones", predictions.getNumberOfElements());
        
        return ResponseEntity.ok(predictions);
    }

    /**
     * Obtiene todas las predicciones de un cliente específico
     * 
     * Útil para ver el histórico de predicciones de un cliente.
     * 
     * Ejemplo:
     * GET /api/predictions/by-customer/7590-VHVEG
     * 
     * @param customerId ID del cliente
     * @return Lista de predicciones del cliente
     */
    @GetMapping("/by-customer/{customerId}")
    @Operation(
        summary = "Obtener predicciones de un cliente",
        description = "Retorna el histórico de predicciones de un cliente",
        tags = "Predictions"
    )
    public ResponseEntity<List<PredictionDTO>> getPredictionsByCustomerId(
        @PathVariable String customerId
    ) {
        log.info("📥 GET /api/predictions/by-customer/{} - Obteniendo predicciones del cliente", 
                 customerId);
        
        try {
            List<PredictionDTO> predictions = predictionService
                .getPredictionsByCustomerId(customerId);
            
            log.info("✅ Se encontraron {} predicciones", predictions.size());
            return ResponseEntity.ok(predictions);
            
        } catch (Exception e) {
            log.warn("⚠️ Error: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Obtiene la predicción más reciente de un cliente
     * 
     * Ejemplo:
     * GET /api/predictions/latest/7590-VHVEG
     * 
     * @param customerId ID del cliente
     * @return Predicción más reciente
     */
    @GetMapping("/latest/{customerId}")
    @Operation(
        summary = "Obtener última predicción",
        description = "Retorna la predicción más reciente de un cliente",
        tags = "Predictions"
    )
    public ResponseEntity<PredictionDTO> getLatestPrediction(
        @PathVariable String customerId
    ) {
        log.info("📥 GET /api/predictions/latest/{} - Obteniendo última predicción", customerId);
        
        try {
            PredictionDTO prediction = predictionService
                .getLatestPredictionByCustomerId(customerId);
            
            return ResponseEntity.ok(prediction);
            
        } catch (Exception e) {
            log.warn("⚠️ No se encontraron predicciones: {}", customerId);
            return ResponseEntity.notFound().build();
        }
    }

    // ===================== FILTROS POR RIESGO =====================

    /**
     * Obtiene clientes en ALTO riesgo de churn
     * 
     * Riesgo ALTO = probabilidad de churn > 70%
     * Estos son los clientes a los que debe dirigirse atención urgente
     * 
     * @return Lista de predicciones de alto riesgo
     */
    @GetMapping("/risk/high")
    @Operation(
        summary = "Obtener clientes en alto riesgo",
        description = "Retorna clientes con probabilidad de churn > 70%",
        tags = "Predictions"
    )
    public ResponseEntity<List<PredictionDTO>> getHighRiskCustomers() {
        log.info("📥 GET /api/predictions/risk/high - Obteniendo clientes en alto riesgo");
        
        List<PredictionDTO> predictions = predictionService.getHighRiskPredictions();
        log.info("⚠️ Se encontraron {} clientes en alto riesgo", predictions.size());
        
        return ResponseEntity.ok(predictions);
    }

    /**
     * Obtiene clientes en MEDIO riesgo de churn
     * 
     * Riesgo MEDIO = probabilidad de churn entre 40% y 70%
     * 
     * @return Lista de predicciones de riesgo medio
     */
    @GetMapping("/risk/medium")
    @Operation(
        summary = "Obtener clientes en riesgo medio",
        description = "Retorna clientes con probabilidad de churn entre 40% y 70%",
        tags = "Predictions"
    )
    public ResponseEntity<List<PredictionDTO>> getMediumRiskCustomers() {
        log.info("📥 GET /api/predictions/risk/medium - Obteniendo clientes en riesgo medio");
        
        List<PredictionDTO> predictions = predictionService.getMediumRiskPredictions();
        log.info("ℹ️ Se encontraron {} clientes en riesgo medio", predictions.size());
        
        return ResponseEntity.ok(predictions);
    }

    /**
     * Obtiene predicciones CRÍTICAS
     * 
     * Predicciones Críticas = Alto riesgo (>70%) + Alta confianza (>80%)
     * Estas son las más confiables y urgentes
     * 
     * @return Lista de predicciones críticas
     */
    @GetMapping("/critical")
    @Operation(
        summary = "Obtener predicciones críticas",
        description = "Retorna predicciones de alto riesgo con alta confianza",
        tags = "Predictions"
    )
    public ResponseEntity<List<PredictionDTO>> getCriticalPredictions() {
        log.info("📥 GET /api/predictions/critical - Obteniendo predicciones críticas");
        
        List<PredictionDTO> predictions = predictionService.getCriticalPredictions();
        log.info("🚨 Se encontraron {} predicciones críticas", predictions.size());
        
        return ResponseEntity.ok(predictions);
    }

    // ===================== ESTADÍSTICAS =====================

    /**
     * Obtiene estadísticas generales de predicciones
     * 
     * Ejemplo de response:
     * {
     *   "totalPredictions": 100,
     *   "predictedChurn": 30,
     *   "averageChurnProbability": 0.45,
     *   "criticalRiskCount": 15,
     *   "churnPercentage": 30.0
     * }
     * 
     * @return Objeto con estadísticas
     */
    @GetMapping("/stats")
    @Operation(
        summary = "Obtener estadísticas de predicciones",
        description = "Retorna estadísticas globales sobre predicciones",
        tags = "Predictions"
    )
    public ResponseEntity<?> getStatistics() {
        log.info("📥 GET /api/predictions/stats - Obteniendo estadísticas");
        
        try {
            var stats = predictionService.getStatistics();
            log.info("✅ Estadísticas: Total={}, Predicted Churn={}, Critical={}",
                     stats.getTotalPredictions(),
                     stats.getPredictedChurn(),
                     stats.getCriticalRiskCount());
            
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            log.error("❌ Error al obtener estadísticas: ", e);
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al obtener estadísticas");
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
        }
    }
}
