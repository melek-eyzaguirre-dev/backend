package com.churninsight.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para estadísticas de predicciones
 * 
 * Encapsula datos estadísticos sobre predicciones de churn
 * generados por el servicio PredictionService
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PredictionStatsDTO {

    /**
     * Total de predicciones realizadas
     */
    private Long totalPredictions;

    /**
     * Número de predicciones que indican churn
     */
    private Long predictedChurn;

    /**
     * Probabilidad promedio de churn (0 a 1)
     */
    private BigDecimal averageChurnProbability;

    /**
     * Número de predicciones críticas
     * (alto riesgo + alta confianza)
     */
    private Long criticalRiskCount;

    /**
     * Porcentaje de clientes predichos como churn
     */
    private Double churnPercentage;

    /**
     * Descripción legible de las estadísticas
     */
    public String getSummary() {
        return String.format(
            "Predicciones: %d | Churn predicho: %d (%.2f%%) | Críticas: %d | Probabilidad promedio: %.2f%%",
            totalPredictions,
            predictedChurn,
            churnPercentage,
            criticalRiskCount,
            averageChurnProbability.doubleValue() * 100
        );
    }
}
