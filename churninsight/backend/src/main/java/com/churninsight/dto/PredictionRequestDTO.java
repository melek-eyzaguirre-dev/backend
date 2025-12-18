package com.churninsight.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO para solicitar una predicción de churn
 * 
 * El frontend envía esto al backend con los datos de un cliente
 * para obtener una predicción de si hará churn o no.
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PredictionRequestDTO {

    /**
     * ID del cliente (ejemplo: "7590-VHVEG")
     */
    private String customerId;

    /**
     * Cuántos meses lleva siendo cliente
     */
    private Integer tenure;

    /**
     * Cargos mensuales que paga
     */
    private BigDecimal monthlyCharges;

    /**
     * Total de dinero que ha pagado
     */
    private BigDecimal totalCharges;

    /**
     * Tipo de contrato ("Month-to-month", "One year", "Two year")
     */
    private String contract;

    /**
     * Tipo de internet ("DSL", "Fiber optic", "No")
     */
    private String internetService;

    /**
     * Otros campos del cliente
     */
    private String gender;
    private Integer seniorCitizen;
    private String partner;
    private String dependents;
    private String phoneService;
    private String multipleLines;
    private String onlineSecurity;
    private String onlineBackup;
    private String deviceProtection;
    private String techSupport;
    private String streamingTv;
    private String streamingMovies;
    private String paymentMethod;
    private String paperlessBilling;
}

/**
 * DTO para solicitar predicciones en batch (múltiples clientes)
 */
@Data
class BatchPredictionRequestDTO {
    /**
     * Lista de clientes para predecir
     */
    private List<PredictionRequestDTO> customers;
}
