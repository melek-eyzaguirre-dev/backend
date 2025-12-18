# 📋 Plan de Desarrollo Backend - ChurnInsight

## 🎯 Objetivo
Construir una API REST robusta con Spring Boot que integre el dataset de Telco Customer Churn y permita:
- Gestión de clientes
- Integración con servicio ML
- Almacenamiento de predicciones
- Análisis y estadísticas

---

## 📅 Fases de Desarrollo

### Fase 1: Fundamentos (Días 1-2)
- ✅ Configurar Spring Boot y dependencias
- ✅ Conectar PostgreSQL
- ✅ Crear estructura base del proyecto
- ✅ Importar dataset

### Fase 2: Modelos de Datos (Días 2-3)
- ✅ Crear entidades JPA
- ✅ Mapear relaciones de BD
- ✅ Configurar validaciones

### Fase 3: Capa de Datos (Día 3)
- ✅ Crear Repositories con Spring Data JPA
- ✅ Implementar queries personalizadas

### Fase 4: Lógica de Negocio (Día 4)
- ✅ Crear Services
- ✅ Implementar validaciones
- ✅ Integrar con ML Service

### Fase 5: API REST (Día 4-5)
- ✅ Crear Controllers
- ✅ Documentar con Swagger/OpenAPI
- ✅ Manejar errores y excepciones

### Fase 6: Testing & Deploy (Día 5)
- ✅ Tests unitarios
- ✅ Docker y deployment

---

## 📊 Estructura de Clases

```
src/main/java/com/churninsight/
├── entity/
│   ├── Customer.java              # Cliente
│   ├── Prediction.java            # Predicción realizada
│   └── ServicePlan.java           # Plan de servicios
│
├── repository/
│   ├── CustomerRepository.java
│   └── PredictionRepository.java
│
├── service/
│   ├── CustomerService.java
│   ├── PredictionService.java
│   └── MLClientService.java       # Llamadas a FastAPI
│
├── controller/
│   ├── CustomerController.java
│   ├── PredictionController.java
│   └── StatsController.java
│
├── dto/
│   ├── CustomerDTO.java
│   ├── PredictionRequestDTO.java
│   └── PredictionResponseDTO.java
│
├── exception/
│   ├── ResourceNotFoundException.java
│   └── ChurnException.java
│
├── config/
│   ├── JpaConfig.java
│   └── RestClientConfig.java
│
└── ChurninsightApplication.java
```

---

## 🗄️ Modelo de Datos

### Tabla: customers
```sql
CREATE TABLE customers (
    id UUID PRIMARY KEY,
    customer_id VARCHAR(20) UNIQUE NOT NULL,
    gender VARCHAR(10),
    senior_citizen BOOLEAN,
    partner VARCHAR(10),
    dependents VARCHAR(10),
    tenure INT,
    phone_service VARCHAR(10),
    multiple_lines VARCHAR(50),
    internet_service VARCHAR(50),
    online_security VARCHAR(50),
    online_backup VARCHAR(50),
    device_protection VARCHAR(50),
    tech_support VARCHAR(50),
    streaming_tv VARCHAR(50),
    streaming_movies VARCHAR(50),
    contract VARCHAR(50),
    paperless_billing VARCHAR(10),
    payment_method VARCHAR(50),
    monthly_charges DECIMAL(10,2),
    total_charges DECIMAL(15,2),
    churn VARCHAR(10),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Tabla: predictions
```sql
CREATE TABLE predictions (
    id UUID PRIMARY KEY,
    customer_id VARCHAR(20) NOT NULL,
    churn_probability DECIMAL(5,4),
    churn_prediction BOOLEAN,
    confidence DECIMAL(5,4),
    top_feature_1 VARCHAR(100),
    top_feature_2 VARCHAR(100),
    top_feature_3 VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);
```

---

## 🔗 Endpoints Principales

### Customers
```
GET    /api/customers              # Listar todos
GET    /api/customers/{id}         # Obtener uno
POST   /api/customers              # Crear/Importar
PUT    /api/customers/{id}         # Actualizar
DELETE /api/customers/{id}         # Eliminar
GET    /api/customers/search       # Buscar
```

### Predictions
```
POST   /api/predictions            # Predecir un cliente
POST   /api/predictions/batch      # Predicción masiva
GET    /api/predictions/{id}       # Ver resultado
GET    /api/predictions/history    # Histórico
```

### Statistics
```
GET    /api/stats/overview         # Resumen general
GET    /api/stats/churn-rate       # Tasa de churn
GET    /api/stats/by-segment       # Por segmento
GET    /api/stats/model-metrics    # Métricas del modelo
```

---

## 💾 Integración del Dataset

### Paso 1: Copiar archivo CSV
```bash
# El archivo WA_Fn-UseC_-Telco-Customer-Churn.csv
# debe estar en: src/main/resources/data/
```

### Paso 2: Crear DataLoader
- Leer CSV automáticamente al iniciar
- Mapear columnas a entidades
- Importar a PostgreSQL

### Paso 3: Validaciones
- Verificar duplicados por customer_id
- Validar tipos de datos
- Manejar nulos correctamente

---

## 🔒 Dependencias Maven Necesarias

```xml
<!-- Actuales en pom.xml -->
✓ spring-boot-starter-web
✓ spring-boot-starter-data-jpa
✓ spring-boot-starter-data-redis
✓ postgresql
✓ lombok
✓ springdoc-openapi

<!-- Por agregar -->
⚠️ opencsv (para leer CSV)
⚠️ commons-lang3 (utilidades)
⚠️ jackson-dataformat-csv
```

---

## 🧪 Testing Strategy

- **Unit Tests**: Services y DTOs
- **Integration Tests**: Controllers y BD
- **Mock Tests**: Llamadas a ML Service

---

## 📞 Integración con ML Service

```java
// El backend llamará a:
POST http://localhost:8000/api/predict
{
  "customer_id": "7590-VHVEG",
  "tenure": 1,
  "monthly_charges": 29.85,
  ...
}

// Respuesta:
{
  "customer_id": "7590-VHVEG",
  "churn_probability": 0.78,
  "churn_prediction": true,
  "confidence": 0.92
}
```

---

Este plan nos asegura un desarrollo ordenado y profesional ✅
