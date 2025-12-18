package com.churninsight.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidad Prediction (Predicción)
 * 
 * Representa una predicción de churn realizada por el modelo ML
 * para un cliente específico. Almacena el resultado y detalles de confianza.
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Entity
@Table(name = "predictions", indexes = {
    @Index(name = "idx_prediction_customer_id", columnList = "customer_id"),
    @Index(name = "idx_prediction_created_at", columnList = "created_at")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prediction {

    // ===================== IDENTIFICADORES =====================
    
    /**
     * ID único de la predicción (UUID)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    /**
     * ID del cliente para el que se hizo la predicción
     * Referencia a la tabla customers
     */
    @Column(name = "customer_id", nullable = false, length = 20)
    private String customerId;

    // ===================== RESULTADO DE PREDICCIÓN =====================
    
    /**
     * Probabilidad de churn predicha por el modelo ML
     * Rango: 0.0 a 1.0
     * 0.0 = 0% probabilidad de churn (cliente muy seguro)
     * 1.0 = 100% probabilidad de churn (cliente muy en riesgo)
     * 0.5 = 50% probabilidad (neutral)
     */
    @Column(name = "churn_probability", precision = 5, scale = 4)
    private BigDecimal churnProbability;

    /**
     * Predicción booleana de churn
     * true = Se predice que el cliente se irá (Churn)
     * false = Se predice que el cliente se quedará (No Churn)
     * 
     * Típicamente se define como:
     * true si churnProbability > 0.5
     * false si churnProbability <= 0.5
     */
    @Column(name = "churn_prediction")
    private Boolean churnPrediction;

    /**
     * Nivel de confianza de la predicción
     * Rango: 0.0 a 1.0
     * Indica qué tan seguro está el modelo de su predicción
     * 0.95 = 95% de confianza (muy seguro)
     * 0.60 = 60% de confianza (poco seguro)
     */
    @Column(name = "confidence", precision = 5, scale = 4)
    private BigDecimal confidence;

    // ===================== EXPLICABILIDAD (TOP FEATURES) =====================
    
    /**
     * Factor más importante que influyó en la predicción
     * Ejemplo: "contract", "tenure", "internet_service"
     */
    @Column(name = "top_feature_1", length = 100)
    private String topFeature1;

    /**
     * Segundo factor más importante
     */
    @Column(name = "top_feature_2", length = 100)
    private String topFeature2;

    /**
     * Tercer factor más importante
     */
    @Column(name = "top_feature_3", length = 100)
    private String topFeature3;

    /**
     * Impacto del primer factor (valor SHAP)
     */
    @Column(name = "top_feature_1_impact", precision = 5, scale = 4)
    private BigDecimal topFeature1Impact;

    /**
     * Impacto del segundo factor (valor SHAP)
     */
    @Column(name = "top_feature_2_impact", precision = 5, scale = 4)
    private BigDecimal topFeature2Impact;

    /**
     * Impacto del tercer factor (valor SHAP)
     */
    @Column(name = "top_feature_3_impact", precision = 5, scale = 4)
    private BigDecimal topFeature3Impact;

    // ===================== AUDITORÍA =====================
    
    /**
     * Fecha y hora cuando se realizó la predicción
     */
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // ===================== MÉTODOS ÚTILES =====================
    
    /**
     * Determina el nivel de riesgo del cliente
     * @return "ALTO" (>0.7), "MEDIO" (0.4-0.7), "BAJO" (<0.4)
     */
    public String getRiskLevel() {
        if (churnProbability == null) {
            return "DESCONOCIDO";
        }
        
        if (churnProbability.compareTo(new BigDecimal("0.7")) > 0) {
            return "ALTO";
        } else if (churnProbability.compareTo(new BigDecimal("0.4")) >= 0) {
            return "MEDIO";
        } else {
            return "BAJO";
        }
    }

    /**
     * Convierte la probabilidad a porcentaje (0-100)
     * @return probabilidad como porcentaje
     */
    public Integer getChurnProbabilityPercent() {
        if (churnProbability == null) {
            return 0;
        }
        return churnProbability.multiply(new BigDecimal("100")).intValue();
    }

    /**
     * Retorna un resumen de la predicción
     */
    @Override
    public String toString() {
        return String.format(
            "Prediction{customerId='%s', churnProbability=%.2f, riskLevel='%s', confidence=%.2f%%}",
            customerId,
            churnProbability,
            getRiskLevel(),
            confidence.multiply(new BigDecimal("100"))
        );
    }

    /**
     * Indica si esta predicción tiene alta confianza
     * @return true si confianza > 0.8
     */
    public boolean isHighConfidence() {
        return confidence != null && confidence.compareTo(new BigDecimal("0.8")) > 0;
    }

    /**
     * Indica si la predicción sugiere que el cliente está en riesgo
     * @return true si la predicción es de churn
     */
    public boolean isAtRisk() {
        return Boolean.TRUE.equals(churnPrediction);
    }
}
