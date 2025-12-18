package com.churninsight.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO (Data Transfer Object) para Prediction
 * 
 * Esta clase se usa para transferir datos de predicciones
 * desde el backend hacia el frontend de forma segura y limpia.
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PredictionDTO {

    /**
     * ID único de la predicción
     */
    private UUID id;

    /**
     * ID del cliente a quien se le hizo la predicción
     */
    private String customerId;

    /**
     * Probabilidad de churn (0 a 1)
     * 0.78 significa 78% de probabilidad de que el cliente se vaya
     */
    private BigDecimal churnProbability;

    /**
     * ¿Predice churn? true = sí, false = no
     */
    private Boolean churnPrediction;

    /**
     * Cuán seguro está el modelo (0 a 1)
     * 0.95 = 95% de confianza
     */
    private BigDecimal confidence;

    /**
     * Factor más importante en la decisión
     * Ejemplo: "tenure", "contract", "internet_service"
     */
    private String topFeature1;

    /**
     * Segundo factor más importante
     */
    private String topFeature2;

    /**
     * Tercer factor más importante
     */
    private String topFeature3;

    /**
     * Impacto del primer factor
     */
    private BigDecimal topFeature1Impact;

    /**
     * Impacto del segundo factor
     */
    private BigDecimal topFeature2Impact;

    /**
     * Impacto del tercer factor
     */
    private BigDecimal topFeature3Impact;

    /**
     * Cuándo se hizo esta predicción
     */
    private LocalDateTime createdAt;

    /**
     * Nivel de riesgo calculado
     * "ALTO", "MEDIO" o "BAJO"
     */
    private String riskLevel;

    /**
     * Probabilidad como porcentaje (0-100)
     */
    private Integer churnProbabilityPercent;

    /**
     * ¿Esta predicción tiene alta confianza?
     */
    private Boolean highConfidence;

    /**
     * ¿El cliente está en riesgo según la predicción?
     */
    private Boolean atRisk;

    /**
     * Resumen legible de la predicción
     */
    @Override
    public String toString() {
        return String.format(
            "PredictionDTO{customerId='%s', riskLevel='%s', probability=%.1f%%, confidence=%.1f%%}",
            customerId,
            riskLevel,
            churnProbability != null ? churnProbability.multiply(new BigDecimal("100")) : 0,
            confidence != null ? confidence.multiply(new BigDecimal("100")) : 0
        );
    }
}
