package com.churninsight.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * DTO (Data Transfer Object) para Customer
 * 
 * Esta clase se usa para:
 * 1. Transferir datos entre frontend y backend
 * 2. Validar datos de entrada
 * 3. Controlar qué información se expone al cliente
 * 
 * No enviamos directamente la entidad JPA porque:
 * - Queremos controlar qué campos se muestran
 * - Evitamos problemas de serialización
 * - Mejor seguridad (no exponemos IDs internos de BD)
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {

    /**
     * ID único de la base de datos
     */
    private UUID id;

    /**
     * ID del cliente (visible para usuario)
     * Ejemplo: "7590-VHVEG"
     */
    private String customerId;

    /**
     * Género del cliente
     */
    private String gender;

    /**
     * ¿Es cliente mayor de 65 años?
     */
    private Integer seniorCitizen;

    /**
     * ¿Tiene pareja?
     */
    private String partner;

    /**
     * ¿Tiene dependientes?
     */
    private String dependents;

    /**
     * Cuántos meses lleva siendo cliente
     */
    private Integer tenure;

    /**
     * ¿Tiene teléfono?
     */
    private String phoneService;

    /**
     * ¿Tiene múltiples líneas telefónicas?
     */
    private String multipleLines;

    /**
     * Tipo de servicio de internet
     */
    private String internetService;

    /**
     * ¿Tiene seguridad en línea?
     */
    private String onlineSecurity;

    /**
     * ¿Tiene backup en línea?
     */
    private String onlineBackup;

    /**
     * ¿Tiene protección de dispositivos?
     */
    private String deviceProtection;

    /**
     * ¿Tiene soporte técnico?
     */
    private String techSupport;

    /**
     * ¿Tiene streaming de TV?
     */
    private String streamingTv;

    /**
     * ¿Tiene streaming de películas?
     */
    private String streamingMovies;

    /**
     * Tipo de contrato
     */
    private String contract;

    /**
     * ¿Facturación sin papel?
     */
    private String paperlessBilling;

    /**
     * Método de pago
     */
    private String paymentMethod;

    /**
     * Cargos mensuales en $
     */
    private BigDecimal monthlyCharges;

    /**
     * Cargos totales acumulados en $
     */
    private BigDecimal totalCharges;

    /**
     * ¿Ha hecho churn? "Yes" o "No"
     */
    private String churn;

    /**
     * Cuándo fue creado este registro
     */
    private LocalDateTime createdAt;

    /**
     * Cuándo fue actualizado por última vez
     */
    private LocalDateTime updatedAt;

    /**
     * Resumen legible del cliente
     */
    @Override
    public String toString() {
        return String.format(
            "CustomerDTO{customerId='%s', tenure=%d meses, churn='%s'}",
            customerId, tenure, churn
        );
    }
}
