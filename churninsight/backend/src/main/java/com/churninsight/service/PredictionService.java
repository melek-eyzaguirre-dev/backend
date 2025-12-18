package com.churninsight.service;

import com.churninsight.dto.PredictionDTO;
import com.churninsight.dto.PredictionRequestDTO;
import com.churninsight.dto.PredictionStatsDTO;
import com.churninsight.entity.Prediction;
import com.churninsight.repository.PredictionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de Predicciones
 * 
 * Maneja toda la lógica de predicciones de churn:
 * - Llamar al servicio ML (FastAPI)
 * - Guardar predicciones en BD
 * - Recuperar historial de predicciones
 * - Calcular estadísticas
 * 
 * @Slf4j = Logger automático
 * @Service = Servicio de Spring
 * @Transactional = Cada método es una transacción
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
@Transactional
public class PredictionService {

    /**
     * Repositorio de predicciones para acceder a la BD
     */
    private final PredictionRepository predictionRepository;

    /**
     * Cliente WebClient para hacer llamadas HTTP al servicio ML (FastAPI)
     * Se inyecta desde la configuración de Spring
     */
    private final WebClient webClient;

    // ===================== MÉTODOS DE PREDICCIÓN =====================

    /**
     * Realiza una predicción de churn para un cliente
     * 
     * Flujo:
     * 1. Validar datos del cliente
     * 2. Llamar al ML Service (FastAPI) con los datos
     * 3. Recibir predicción del modelo
     * 4. Guardar predicción en BD
     * 5. Retornar resultado al frontend
     * 
     * @param request Datos del cliente para predecir
     * @return Predicción generada
     * @throws RuntimeException si algo falla
     */
    public PredictionDTO predictChurn(PredictionRequestDTO request) {
        try {
            // 1️⃣ Validar que el cliente existe
            if (request.getCustomerId() == null || request.getCustomerId().isEmpty()) {
                throw new RuntimeException("Customer ID es requerido");
            }

            // 2️⃣ Llamar al ML Service
            Prediction prediction = callMLService(request).block();
            
            if (prediction == null) {
                throw new RuntimeException("No se obtuvo respuesta del ML Service");
            }

            // 3️⃣ Guardar predicción en la BD
            Prediction savedPrediction = predictionRepository.save(prediction);
            
            // 4️⃣ Convertir a DTO y retornar
            return convertToDTO(savedPrediction);

        } catch (Exception e) {
            throw new RuntimeException("Error al hacer predicción: " + e.getMessage(), e);
        }
    }

    /**
     * Llama al servicio ML (FastAPI) para obtener predicción
     * 
     * Usa WebClient para hacer una llamada HTTP POST asincrónica
     * al endpoint de FastAPI que ejecuta el modelo XGBoost
     * 
     * @param request Datos del cliente
     * @return Mono con la predicción (para operaciones asincrónicas)
     */
    private Mono<Prediction> callMLService(PredictionRequestDTO request) {
        // URL del servicio ML (debe estar corriendo en localhost:8000)
        String mlServiceUrl = "http://localhost:8000/api/predict";

        // Hacer llamada HTTP POST
        return webClient.post()
            .uri(mlServiceUrl)
            .bodyValue(request)  // Enviar datos del cliente
            .retrieve()           // Obtener respuesta
            .bodyToMono(PredictionDTO.class)  // Convertir a PredictionDTO
            .map(predictionDTO -> {
                // Convertir DTO a entidad para guardar en BD
                return Prediction.builder()
                    .customerId(request.getCustomerId())
                    .churnProbability(predictionDTO.getChurnProbability())
                    .churnPrediction(predictionDTO.getChurnPrediction())
                    .confidence(predictionDTO.getConfidence())
                    .topFeature1(predictionDTO.getTopFeature1())
                    .topFeature2(predictionDTO.getTopFeature2())
                    .topFeature3(predictionDTO.getTopFeature3())
                    .topFeature1Impact(predictionDTO.getTopFeature1Impact())
                    .topFeature2Impact(predictionDTO.getTopFeature2Impact())
                    .topFeature3Impact(predictionDTO.getTopFeature3Impact())
                    .build();
            });
    }
    // ===================== MÉTODOS DE LECTURA =====================

    /**
     * Obtiene todas las predicciones (con paginación)
     * 
     * @param pageable Información de paginación
     * @return Página de predicciones
     */
    @Transactional(readOnly = true)
    public Page<PredictionDTO> getAllPredictions(Pageable pageable) {
        Page<Prediction> predictions = predictionRepository.findAll(pageable);
        return predictions.map(this::convertToDTO);
    }

    /**
     * Obtiene todas las predicciones de un cliente
     * 
     * @param customerId ID del cliente
     * @return Lista de predicciones del cliente
     */
    @Transactional(readOnly = true)
    public List<PredictionDTO> getPredictionsByCustomerId(String customerId) {
        List<Prediction> predictions = predictionRepository.findByCustomerId(customerId);
        
        return predictions.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    /**
     * Obtiene la predicción más reciente de un cliente
     * 
     * @param customerId ID del cliente
     * @return La predicción más reciente
     */
    @Transactional(readOnly = true)
    public PredictionDTO getLatestPredictionByCustomerId(String customerId) {
        Prediction prediction = predictionRepository.findLatestByCustomerId(customerId);
        
        if (prediction == null) {
            throw new RuntimeException("No se encontraron predicciones para: " + customerId);
        }
        
        return convertToDTO(prediction);
    }

    // ===================== PREDICCIONES DE RIESGO =====================

    /**
     * Obtiene clientes en ALTO riesgo de churn
     * 
     * @return Lista de predicciones de alto riesgo
     */
    @Transactional(readOnly = true)
    public List<PredictionDTO> getHighRiskPredictions() {
        List<Prediction> predictions = predictionRepository.findHighRiskPredictions();
        
        return predictions.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    /**
     * Obtiene clientes en MEDIO riesgo de churn
     * 
     * @return Lista de predicciones de riesgo medio
     */
    @Transactional(readOnly = true)
    public List<PredictionDTO> getMediumRiskPredictions() {
        List<Prediction> predictions = predictionRepository.findMediumRiskPredictions();
        
        return predictions.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    /**
     * Obtiene predicciones CRÍTICAS (alto riesgo + alta confianza)
     * 
     * Estas son las más importantes para actuar
     * 
     * @return Lista de predicciones críticas
     */
    @Transactional(readOnly = true)
    public List<PredictionDTO> getCriticalPredictions() {
        List<Prediction> predictions = predictionRepository.findCriticalRiskPredictions();
        
        return predictions.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

    // ===================== ESTADÍSTICAS =====================

    /**
     * Obtiene estadísticas generales de predicciones
     * 
     * @return Objeto con estadísticas útiles
     */
    @Transactional(readOnly = true)
    public PredictionStatsDTO getStatistics() {
        Long totalPredictions = predictionRepository.count();
        Long predictedChurn = predictionRepository.countPredictedChurn();
        Double avgProbability = predictionRepository.getAverageChurnProbability();
        Long criticalCount = (long) predictionRepository.findCriticalRiskPredictions().size();

        return PredictionStatsDTO.builder()
            .totalPredictions(totalPredictions)
            .predictedChurn(predictedChurn)
            .averageChurnProbability(avgProbability != null ? new BigDecimal(avgProbability) : BigDecimal.ZERO)
            .criticalRiskCount(criticalCount)
            .churnPercentage(totalPredictions > 0 ? 
                (predictedChurn * 100.0) / totalPredictions : 0.0)
            .build();
    }

    // ===================== MÉTODO AUXILIAR DE CONVERSIÓN =====================

    /**
     * Convierte una entidad Prediction a DTO
     * 
     * @param prediction Entidad de predicción
     * @return DTO de predicción con información adicional calculada
     */
    private PredictionDTO convertToDTO(Prediction prediction) {
        return PredictionDTO.builder()
            .id(prediction.getId())
            .customerId(prediction.getCustomerId())
            .churnProbability(prediction.getChurnProbability())
            .churnPrediction(prediction.getChurnPrediction())
            .confidence(prediction.getConfidence())
            .topFeature1(prediction.getTopFeature1())
            .topFeature2(prediction.getTopFeature2())
            .topFeature3(prediction.getTopFeature3())
            .topFeature1Impact(prediction.getTopFeature1Impact())
            .topFeature2Impact(prediction.getTopFeature2Impact())
            .topFeature3Impact(prediction.getTopFeature3Impact())
            .createdAt(prediction.getCreatedAt())
            // Campos calculados
            .riskLevel(prediction.getRiskLevel())
            .churnProbabilityPercent(prediction.getChurnProbabilityPercent())
            .highConfidence(prediction.isHighConfidence())
            .atRisk(prediction.isAtRisk())
            .build();
    }
}
