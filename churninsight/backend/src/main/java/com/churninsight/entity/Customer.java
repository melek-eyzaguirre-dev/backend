package com.churninsight.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entidad Customer (Cliente)
 * 
 * Representa a un cliente de la empresa de telecomunicaciones.
 * Contiene todos los datos del cliente incluyendo información demográfica,
 * servicios contratados y estado de churn.
 * 
 * @author ChurnInsight Team
 * @version 1.0
 */
@Entity
@Table(name = "customers", indexes = {
    @Index(name = "idx_customer_id", columnList = "customer_id"),
    @Index(name = "idx_churn", columnList = "churn")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    // ===================== IDENTIFICADORES =====================
    
    /**
     * ID único de la base de datos (UUID)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    /**
     * ID único del cliente (del dataset original)
     * Ejemplo: "7590-VHVEG"
     */
    @Column(name = "customer_id", nullable = false, unique = true, length = 20)
    private String customerId;

    // ===================== INFORMACIÓN DEMOGRÁFICA =====================
    
    /**
     * Género del cliente: "Male", "Female"
     */
    @Column(name = "gender", length = 10)
    private String gender;

    /**
     * ¿Es cliente senior? (65 años o más)
     * 0 = No es senior
     * 1 = Es senior
     */
    @Column(name = "senior_citizen")
    private Integer seniorCitizen;

    /**
     * ¿Tiene pareja? "Yes", "No"
     */
    @Column(name = "partner", length = 10)
    private String partner;

    /**
     * ¿Tiene dependientes? "Yes", "No"
     */
    @Column(name = "dependents", length = 10)
    private String dependents;

    // ===================== INFORMACIÓN DE CLIENTE =====================
    
    /**
     * Antigüedad del cliente en meses
     * Cuánto tiempo lleva siendo cliente
     */
    @Column(name = "tenure")
    private Integer tenure;

    /**
     * ¿Tiene servicio telefónico? "Yes", "No"
     */
    @Column(name = "phone_service", length = 10)
    private String phoneService;

    /**
     * ¿Tiene múltiples líneas? "Yes", "No", "No phone service"
     */
    @Column(name = "multiple_lines", length = 50)
    private String multipleLines;

    /**
     * Tipo de servicio de internet: "DSL", "Fiber optic", "No"
     */
    @Column(name = "internet_service", length = 50)
    private String internetService;

    // ===================== SERVICIOS CONTRATADOS =====================
    
    /**
     * Seguridad en línea: "Yes", "No", "No internet service"
     */
    @Column(name = "online_security", length = 50)
    private String onlineSecurity;

    /**
     * Copia de seguridad en línea: "Yes", "No", "No internet service"
     */
    @Column(name = "online_backup", length = 50)
    private String onlineBackup;

    /**
     * Protección de dispositivos: "Yes", "No", "No internet service"
     */
    @Column(name = "device_protection", length = 50)
    private String deviceProtection;

    /**
     * Soporte técnico: "Yes", "No", "No internet service"
     */
    @Column(name = "tech_support", length = 50)
    private String techSupport;

    /**
     * Streaming de TV: "Yes", "No", "No internet service"
     */
    @Column(name = "streaming_tv", length = 50)
    private String streamingTv;

    /**
     * Streaming de películas: "Yes", "No", "No internet service"
     */
    @Column(name = "streaming_movies", length = 50)
    private String streamingMovies;

    // ===================== INFORMACIÓN CONTRACTUAL =====================
    
    /**
     * Tipo de contrato: "Month-to-month", "One year", "Two year"
     * Indica la duración del compromiso del cliente
     */
    @Column(name = "contract", length = 50)
    private String contract;

    /**
     * ¿Facturación sin papel? "Yes", "No"
     */
    @Column(name = "paperless_billing", length = 10)
    private String paperlessBilling;

    /**
     * Método de pago utilizado
     * Ejemplos: "Electronic check", "Mailed check", "Bank transfer", "Credit card"
     */
    @Column(name = "payment_method", length = 50)
    private String paymentMethod;

    // ===================== INFORMACIÓN FINANCIERA =====================
    
    /**
     * Cargos mensuales en dólares ($)
     * Cuánto paga el cliente cada mes
     */
    @Column(name = "monthly_charges", precision = 10, scale = 2)
    private BigDecimal monthlyCharges;

    /**
     * Cargos totales acumulados en dólares ($)
     * Total pagado desde que es cliente
     */
    @Column(name = "total_charges", precision = 15, scale = 2)
    private BigDecimal totalCharges;

    // ===================== TARGET - CHURN =====================
    
    /**
     * ¿Ha abandonado el cliente? "Yes", "No"
     * Esta es la variable objetivo que queremos predecir
     * "Yes" = El cliente se fue (Churn)
     * "No" = El cliente sigue activo (No Churn)
     */
    @Column(name = "churn", length = 10)
    private String churn;

    // ===================== AUDITORÍA - TIMESTAMPS =====================
    
    /**
     * Fecha y hora de creación del registro
     */
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Fecha y hora de última actualización del registro
     */
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ===================== MÉTODOS ÚTILES =====================
    
    /**
     * Verifica si el cliente tiene churn
     * @return true si el cliente se fue, false si sigue activo
     */
    public boolean hasChurned() {
        return "Yes".equalsIgnoreCase(this.churn);
    }

    /**
     * Convierte el valor de churn a booleano
     * @return true si "Yes", false si "No"
     */
    public boolean isChurnValue() {
        return hasChurned();
    }

    /**
     * Calcula el costo promedio mensual a partir de cargos totales
     * @return promedio de cargos mensuales
     */
    public BigDecimal getAverageMonthlyCharge() {
        if (tenure != null && tenure > 0 && totalCharges != null) {
            return totalCharges.divide(new BigDecimal(tenure), 2, java.math.RoundingMode.HALF_UP);
        }
        return monthlyCharges;
    }

    /**
     * Retorna un resumen del cliente para logging
     */
    @Override
    public String toString() {
        return String.format(
            "Customer{customerId='%s', tenure=%d, monthlyCharges=$%.2f, churn='%s'}",
            customerId, tenure, monthlyCharges, churn
        );
    }
}
