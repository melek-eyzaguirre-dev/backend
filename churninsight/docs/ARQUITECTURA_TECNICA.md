# 🏗️ Arquitectura Técnica Detallada - ChurnInsight

## Visión General

ChurnInsight implementa una arquitectura de **microservicios** con separación clara de responsabilidades, escalabilidad horizontal y mantenibilidad.

---

## 📐 Diagrama de Arquitectura Completo

```
┌────────────────────────────────────────────────────────────────────┐
│                          USUARIO FINAL                              │
└─────────────────────────┬──────────────────────────────────────────┘
                          │
                          ▼
┌────────────────────────────────────────────────────────────────────┐
│                     CAPA DE PRESENTACIÓN                            │
├────────────────────────────────────────────────────────────────────┤
│                                                                      │
│  ┌──────────────────────────┐      ┌────────────────────────────┐ │
│  │   Next.js Frontend       │      │  Streamlit Analytics       │ │
│  │   ┌──────────────────┐   │      │  ┌──────────────────────┐ │ │
│  │   │ Pages            │   │      │  │ Interactive Charts   │ │ │
│  │   │ - Dashboard      │   │      │  │ - Correlations       │ │ │
│  │   │ - Predict        │   │      │  │ - Feature Analysis   │ │ │
│  │   │ - History        │   │      │  │ - Business Metrics   │ │ │
│  │   │ - Analytics      │   │      │  └──────────────────────┘ │ │
│  │   └──────────────────┘   │      │                            │ │
│  │   ┌──────────────────┐   │      └────────────────────────────┘ │
│  │   │ Components       │   │                                      │
│  │   │ - PredictionForm │   │                                      │
│  │   │ - ChurnGauge     │   │                                      │
│  │   │ - StatsCard      │   │                                      │
│  │   │ - DataTable      │   │                                      │
│  │   └──────────────────┘   │                                      │
│  └──────────────────────────┘                                      │
│                                                                      │
└──────────────────────────┬───────────────────────────────────────────┘
                           │ HTTPS/REST
                           ▼
┌────────────────────────────────────────────────────────────────────┐
│                       CAPA DE API GATEWAY                           │
├────────────────────────────────────────────────────────────────────┤
│  ┌──────────────────────────────────────────────────────────────┐ │
│  │  Nginx Reverse Proxy (opcional)                              │ │
│  │  - Rate Limiting                                             │ │
│  │  - Load Balancing                                            │ │
│  │  - SSL Termination                                           │ │
│  └──────────────────────────────────────────────────────────────┘ │
└──────────────────────────┬───────────────────────────────────────────┘
                           │
           ┌───────────────┴────────────────┐
           │                                 │
           ▼                                 ▼
┌─────────────────────────┐      ┌─────────────────────────┐
│   BACKEND SERVICE       │      │   ML SERVICE            │
│   (Spring Boot)         │◄────►│   (FastAPI)             │
├─────────────────────────┤      ├─────────────────────────┤
│                         │      │                         │
│ Controllers:            │      │ Endpoints:              │
│ ├─ PredictionController │      │ ├─ /predict            │
│ ├─ CustomerController   │      │ ├─ /batch-predict      │
│ ├─ StatsController      │      │ ├─ /model-info         │
│ └─ HealthController     │      │ └─ /health             │
│                         │      │                         │
│ Services:               │      │ Core:                   │
│ ├─ ChurnPredictionSvc   │      │ ├─ Model Loader        │
│ ├─ CustomerService      │      │ ├─ Preprocessor        │
│ ├─ StatisticsService    │      │ ├─ Predictor           │
│ └─ CacheService         │      │ └─ SHAP Explainer      │
│                         │      │                         │
│ Repositories:           │      │ Dependencies:           │
│ ├─ CustomerRepo         │      │ ├─ scikit-learn        │
│ ├─ PredictionRepo       │      │ ├─ xgboost             │
│ └─ MetricsRepo          │      │ ├─ shap                │
│                         │      │ └─ pandas              │
└────────┬────────────────┘      └─────────────────────────┘
         │                                  │
         │                                  │
         ▼                                  ▼
┌─────────────────────────┐      ┌─────────────────────────┐
│   Redis Cache           │      │   Model Storage         │
│   - Predictions         │      │   - model.joblib        │
│   - Stats               │      │   - preprocessor.joblib │
│   - Session             │      │   - metadata.json       │
└─────────────────────────┘      └─────────────────────────┘
         │
         │
         ▼
┌─────────────────────────────────────────┐
│   PostgreSQL Database                   │
├─────────────────────────────────────────┤
│  Tables:                                │
│  ├─ customers                           │
│  │  ├─ id (PK)                          │
│  │  ├─ name                             │
│  │  ├─ email                            │
│  │  ├─ tenure_months                    │
│  │  ├─ payment_delays                   │
│  │  ├─ monthly_usage                    │
│  │  ├─ plan_type                        │
│  │  └─ created_at                       │
│  │                                      │
│  ├─ predictions                         │
│  │  ├─ id (PK)                          │
│  │  ├─ customer_id (FK)                 │
│  │  ├─ prediction (churn/no_churn)     │
│  │  ├─ probability                      │
│  │  ├─ top_features (JSONB)            │
│  │  ├─ model_version                    │
│  │  └─ predicted_at                     │
│  │                                      │
│  └─ model_metrics                       │
│     ├─ id (PK)                          │
│     ├─ model_version                    │
│     ├─ accuracy                         │
│     ├─ precision                        │
│     ├─ recall                           │
│     ├─ f1_score                         │
│     ├─ roc_auc                          │
│     └─ trained_at                       │
└─────────────────────────────────────────┘
```

---

## 🔄 Flujo de Datos

### 1. Predicción Individual

```
Usuario → Frontend → Backend → ML Service → Backend → Frontend → Usuario
  │          │          │           │           │          │         │
  │          │          │           │           │          │         │
  (1)       (2)        (3)         (4)         (5)        (6)       (7)
  
(1) Usuario completa formulario
(2) Frontend envía request POST /api/predictions/single
(3) Backend valida datos y consulta cache (Redis)
(4) Si no está en cache, llama a ML Service
(5) ML Service retorna predicción + probabilidad + SHAP values
(6) Backend guarda en BD y cache, retorna respuesta
(7) Frontend muestra resultado con visualización
```

### 2. Predicción por Lote

```
Usuario → Frontend → Backend → ML Service → Backend → Frontend
  │          │          │           │           │          │
 CSV      Upload    Validate    Process      Save     Download
  │          │          │           │           │          │
  │          │          │           │           │          │
  (1)       (2)        (3)         (4)         (5)        (6)

(1) Usuario sube archivo CSV
(2) Frontend parsea y envía JSON array
(3) Backend valida estructura
(4) ML Service procesa en batch (más eficiente)
(5) Backend guarda todos los resultados
(6) Frontend muestra tabla + permite export
```

### 3. Dashboard Analytics

```
Streamlit → Backend API → PostgreSQL
    │           │              │
    │           │              │
   (1)         (2)            (3)
   
(1) Streamlit solicita datos agregados
(2) Backend ejecuta queries complejas
(3) PostgreSQL retorna datos
(4) Streamlit genera visualizaciones interactivas
```

---

## 🔧 Componentes Detallados

### Frontend (Next.js)

#### Estructura de Directorios

```
frontend/
├── app/
│   ├── layout.tsx                 # Layout principal
│   ├── page.tsx                   # Landing page
│   ├── dashboard/
│   │   └── page.tsx              # Dashboard overview
│   ├── predict/
│   │   └── page.tsx              # Predicción individual
│   ├── batch-predict/
│   │   └── page.tsx              # Predicción por lote
│   ├── history/
│   │   └── page.tsx              # Historial de predicciones
│   ├── customers/
│   │   ├── page.tsx              # Lista de clientes
│   │   └── [id]/
│   │       └── page.tsx          # Detalle de cliente
│   └── analytics/
│       └── page.tsx              # Analytics avanzados
├── components/
│   ├── ui/                        # Componentes Shadcn
│   ├── PredictionForm.tsx        # Formulario de predicción
│   ├── ChurnGauge.tsx            # Indicador visual de riesgo
│   ├── PredictionResult.tsx      # Resultado con explicación
│   ├── StatsCard.tsx             # Card de métrica
│   ├── DataTable.tsx             # Tabla reutilizable
│   ├── CustomerCard.tsx          # Card de cliente
│   └── Chart/
│       ├── LineChart.tsx
│       ├── BarChart.tsx
│       └── PieChart.tsx
├── lib/
│   ├── api-client.ts             # Cliente HTTP
│   ├── utils.ts                  # Utilidades
│   └── types.ts                  # TypeScript types
├── hooks/
│   ├── useCustomers.ts
│   ├── usePredictions.ts
│   └── useStats.ts
└── public/
    ├── images/
    └── icons/
```

#### API Client (TypeScript)

```typescript
// lib/api-client.ts
import axios from 'axios';

const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080/api';

export const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Types
export interface PredictionRequest {
  tenure_months: number;
  payment_delays: number;
  monthly_usage: number;
  plan_type: string;
  // ... otros campos
}

export interface PredictionResponse {
  prediction: 'churn' | 'no_churn';
  probability: number;
  top_features: {
    feature: string;
    impact: number;
  }[];
  model_version: string;
}

// Funciones
export const predictChurn = async (data: PredictionRequest): Promise<PredictionResponse> => {
  const response = await apiClient.post('/predictions/single', data);
  return response.data;
};
```

---

### Backend (Spring Boot)

#### Estructura de Directorios

```
backend/
├── src/main/java/com/churninsight/
│   ├── ChurnInsightApplication.java
│   ├── config/
│   │   ├── RedisConfig.java
│   │   ├── SecurityConfig.java
│   │   ├── SwaggerConfig.java
│   │   └── WebConfig.java
│   ├── controller/
│   │   ├── PredictionController.java
│   │   ├── CustomerController.java
│   │   ├── StatsController.java
│   │   └── HealthController.java
│   ├── service/
│   │   ├── ChurnPredictionService.java
│   │   ├── CustomerService.java
│   │   ├── StatisticsService.java
│   │   └── MLServiceClient.java
│   ├── repository/
│   │   ├── CustomerRepository.java
│   │   ├── PredictionRepository.java
│   │   └── ModelMetricsRepository.java
│   ├── model/
│   │   ├── Customer.java
│   │   ├── Prediction.java
│   │   └── ModelMetrics.java
│   ├── dto/
│   │   ├── PredictionRequestDTO.java
│   │   ├── PredictionResponseDTO.java
│   │   ├── CustomerDTO.java
│   │   └── StatsDTO.java
│   ├── exception/
│   │   ├── GlobalExceptionHandler.java
│   │   ├── ResourceNotFoundException.java
│   │   └── MLServiceException.java
│   └── util/
│       ├── DateUtils.java
│       └── ValidationUtils.java
└── src/main/resources/
    ├── application.yml
    ├── application-dev.yml
    ├── application-prod.yml
    └── db/migration/
        ├── V1__create_customers_table.sql
        ├── V2__create_predictions_table.sql
        └── V3__create_model_metrics_table.sql
```

#### Ejemplo: PredictionController

```java
@RestController
@RequestMapping("/api/predictions")
@Slf4j
public class PredictionController {

    @Autowired
    private ChurnPredictionService predictionService;

    @PostMapping("/single")
    public ResponseEntity<PredictionResponseDTO> predictSingle(
            @Valid @RequestBody PredictionRequestDTO request) {
        
        log.info("Received prediction request for customer data: {}", request);
        
        PredictionResponseDTO response = predictionService.predictChurn(request);
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<PredictionResponseDTO>> predictBatch(
            @Valid @RequestBody List<PredictionRequestDTO> requests) {
        
        log.info("Received batch prediction request for {} customers", requests.size());
        
        List<PredictionResponseDTO> responses = predictionService.predictChurnBatch(requests);
        
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/history/{customerId}")
    public ResponseEntity<List<PredictionResponseDTO>> getCustomerHistory(
            @PathVariable Long customerId) {
        
        List<PredictionResponseDTO> history = predictionService.getCustomerPredictionHistory(customerId);
        
        return ResponseEntity.ok(history);
    }
}
```

#### Ejemplo: ChurnPredictionService

```java
@Service
@Slf4j
public class ChurnPredictionService {

    @Autowired
    private MLServiceClient mlClient;

    @Autowired
    private PredictionRepository predictionRepository;

    @Autowired
    private RedisTemplate<String, PredictionResponseDTO> redisTemplate;

    private static final String CACHE_PREFIX = "prediction:";

    public PredictionResponseDTO predictChurn(PredictionRequestDTO request) {
        // 1. Generar cache key
        String cacheKey = CACHE_PREFIX + generateCacheKey(request);
        
        // 2. Consultar cache
        PredictionResponseDTO cachedResult = redisTemplate.opsForValue().get(cacheKey);
        if (cachedResult != null) {
            log.info("Cache hit for prediction");
            return cachedResult;
        }
        
        // 3. Llamar a ML Service
        PredictionResponseDTO response = mlClient.predict(request);
        
        // 4. Guardar en BD
        Prediction prediction = mapToEntity(request, response);
        predictionRepository.save(prediction);
        
        // 5. Guardar en cache (TTL 1 hora)
        redisTemplate.opsForValue().set(cacheKey, response, 1, TimeUnit.HOURS);
        
        return response;
    }

    public List<PredictionResponseDTO> predictChurnBatch(List<PredictionRequestDTO> requests) {
        // Llamada batch al ML Service (más eficiente)
        List<PredictionResponseDTO> responses = mlClient.predictBatch(requests);
        
        // Guardar en BD en batch
        List<Prediction> predictions = new ArrayList<>();
        for (int i = 0; i < requests.size(); i++) {
            predictions.add(mapToEntity(requests.get(i), responses.get(i)));
        }
        predictionRepository.saveAll(predictions);
        
        return responses;
    }

    private String generateCacheKey(PredictionRequestDTO request) {
        // Generar hash MD5 de los campos relevantes
        return DigestUtils.md5DigestAsHex(request.toString().getBytes());
    }
}
```

---

### ML Service (FastAPI)

#### Estructura de Directorios

```
ml-service/
├── app/
│   ├── main.py                   # FastAPI app
│   ├── config.py                 # Configuración
│   ├── models/
│   │   ├── predictor.py          # Lógica de predicción
│   │   ├── explainer.py          # SHAP explainer
│   │   └── model_loader.py       # Carga de modelo
│   ├── schemas/
│   │   ├── request.py            # Pydantic models (input)
│   │   └── response.py           # Pydantic models (output)
│   ├── api/
│   │   ├── endpoints.py          # Endpoints
│   │   └── health.py             # Health check
│   └── utils/
│       ├── preprocessing.py      # Preprocesamiento
│       └── validation.py         # Validaciones
├── models/
│   ├── model.joblib              # Modelo entrenado
│   ├── preprocessor.joblib       # Pipeline de preprocesamiento
│   └── metadata.json             # Metadata
├── notebooks/
│   ├── 01_EDA.ipynb
│   ├── 02_Feature_Engineering.ipynb
│   ├── 03_Modeling.ipynb
│   └── 04_Explainability.ipynb
├── requirements.txt
└── Dockerfile
```

#### Ejemplo: main.py (FastAPI)

```python
from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel
from typing import List, Dict
import logging

from app.models.predictor import ChurnPredictor
from app.schemas.request import PredictionRequest
from app.schemas.response import PredictionResponse

# Logger
logging.basicConfig(level=logging.INFO)
logger = logging.getLogger(__name__)

# FastAPI app
app = FastAPI(
    title="ChurnInsight ML Service",
    description="Servicio de predicción de churn con explicabilidad",
    version="1.0.0"
)

# CORS
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

# Cargar modelo al inicio
predictor = ChurnPredictor()

@app.on_event("startup")
async def startup_event():
    logger.info("Loading ML model...")
    predictor.load_model()
    logger.info("Model loaded successfully")

@app.post("/predict", response_model=PredictionResponse)
async def predict_churn(request: PredictionRequest):
    """
    Predice si un cliente va a cancelar el servicio
    """
    try:
        result = predictor.predict(request.dict())
        return result
    except Exception as e:
        logger.error(f"Error in prediction: {str(e)}")
        raise HTTPException(status_code=500, detail=str(e))

@app.post("/batch-predict", response_model=List[PredictionResponse])
async def predict_churn_batch(requests: List[PredictionRequest]):
    """
    Predicción en lote (más eficiente)
    """
    try:
        results = predictor.predict_batch([r.dict() for r in requests])
        return results
    except Exception as e:
        logger.error(f"Error in batch prediction: {str(e)}")
        raise HTTPException(status_code=500, detail=str(e))

@app.get("/model-info")
async def get_model_info():
    """
    Retorna información del modelo
    """
    return predictor.get_model_info()

@app.get("/health")
async def health_check():
    return {"status": "healthy", "model_loaded": predictor.is_loaded()}
```

#### Ejemplo: predictor.py

```python
import joblib
import numpy as np
import pandas as pd
import shap
from typing import Dict, List

class ChurnPredictor:
    def __init__(self):
        self.model = None
        self.preprocessor = None
        self.explainer = None
        self.metadata = None
        
    def load_model(self):
        """Carga el modelo y el preprocesador"""
        self.model = joblib.load('models/model.joblib')
        self.preprocessor = joblib.load('models/preprocessor.joblib')
        
        # Cargar metadata
        import json
        with open('models/metadata.json', 'r') as f:
            self.metadata = json.load(f)
        
        # Inicializar SHAP explainer
        self.explainer = shap.TreeExplainer(self.model)
        
    def predict(self, data: Dict) -> Dict:
        """Predicción individual con explicabilidad"""
        # Convertir a DataFrame
        df = pd.DataFrame([data])
        
        # Preprocesar
        X = self.preprocessor.transform(df)
        
        # Predicción
        prediction = self.model.predict(X)[0]
        probability = self.model.predict_proba(X)[0]
        
        # SHAP values
        shap_values = self.explainer.shap_values(X)
        
        # Top 3 features
        feature_names = self.preprocessor.get_feature_names_out()
        if len(shap_values.shape) > 1:
            shap_vals = shap_values[0][1]  # Clase positiva (churn)
        else:
            shap_vals = shap_values[0]
            
        top_indices = np.argsort(np.abs(shap_vals))[-3:][::-1]
        top_features = [
            {
                "feature": feature_names[i],
                "impact": float(shap_vals[i])
            }
            for i in top_indices
        ]
        
        return {
            "prediction": "churn" if prediction == 1 else "no_churn",
            "probability": float(probability[1]),  # Probabilidad de churn
            "top_features": top_features,
            "model_version": self.metadata['version']
        }
    
    def predict_batch(self, data_list: List[Dict]) -> List[Dict]:
        """Predicción en lote"""
        results = []
        
        # Convertir a DataFrame
        df = pd.DataFrame(data_list)
        
        # Preprocesar
        X = self.preprocessor.transform(df)
        
        # Predicciones
        predictions = self.model.predict(X)
        probabilities = self.model.predict_proba(X)
        
        # SHAP values (batch)
        shap_values = self.explainer.shap_values(X)
        
        feature_names = self.preprocessor.get_feature_names_out()
        
        for i in range(len(predictions)):
            # Top 3 features para cada predicción
            if len(shap_values.shape) > 1:
                shap_vals = shap_values[i][1]
            else:
                shap_vals = shap_values[i]
                
            top_indices = np.argsort(np.abs(shap_vals))[-3:][::-1]
            top_features = [
                {
                    "feature": feature_names[idx],
                    "impact": float(shap_vals[idx])
                }
                for idx in top_indices
            ]
            
            results.append({
                "prediction": "churn" if predictions[i] == 1 else "no_churn",
                "probability": float(probabilities[i][1]),
                "top_features": top_features,
                "model_version": self.metadata['version']
            })
        
        return results
    
    def get_model_info(self) -> Dict:
        """Retorna información del modelo"""
        return {
            "model_type": self.metadata.get('model_type', 'XGBoost'),
            "version": self.metadata.get('version', '1.0.0'),
            "trained_at": self.metadata.get('trained_at'),
            "metrics": self.metadata.get('metrics', {}),
            "features": self.metadata.get('features', [])
        }
    
    def is_loaded(self) -> bool:
        return self.model is not None
```

---

## 🗄️ Esquema de Base de Datos

### Tablas Principales

#### customers
```sql
CREATE TABLE customers (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(50),
    tenure_months INTEGER NOT NULL,
    payment_delays INTEGER DEFAULT 0,
    monthly_usage DECIMAL(10, 2) NOT NULL,
    plan_type VARCHAR(50) NOT NULL,
    contract_type VARCHAR(50),
    support_tickets INTEGER DEFAULT 0,
    last_interaction_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_customers_email ON customers(email);
CREATE INDEX idx_customers_plan_type ON customers(plan_type);
```

#### predictions
```sql
CREATE TABLE predictions (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT REFERENCES customers(id) ON DELETE CASCADE,
    prediction VARCHAR(20) NOT NULL, -- 'churn' or 'no_churn'
    probability DECIMAL(5, 4) NOT NULL,
    top_features JSONB, -- Array de { feature, impact }
    model_version VARCHAR(50) NOT NULL,
    predicted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_prediction CHECK (prediction IN ('churn', 'no_churn'))
);

CREATE INDEX idx_predictions_customer_id ON predictions(customer_id);
CREATE INDEX idx_predictions_predicted_at ON predictions(predicted_at DESC);
CREATE INDEX idx_predictions_probability ON predictions(probability DESC);
```

#### model_metrics
```sql
CREATE TABLE model_metrics (
    id BIGSERIAL PRIMARY KEY,
    model_version VARCHAR(50) UNIQUE NOT NULL,
    model_type VARCHAR(100) NOT NULL,
    accuracy DECIMAL(5, 4),
    precision_score DECIMAL(5, 4),
    recall_score DECIMAL(5, 4),
    f1_score DECIMAL(5, 4),
    roc_auc DECIMAL(5, 4),
    trained_at TIMESTAMP NOT NULL,
    is_active BOOLEAN DEFAULT false,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## 🐳 Docker & Deployment

### docker-compose.yml

```yaml
version: '3.8'

services:
  # PostgreSQL
  postgres:
    image: postgres:15-alpine
    container_name: churninsight-db
    environment:
      POSTGRES_DB: churninsight
      POSTGRES_USER: churn_user
      POSTGRES_PASSWORD: ${DB_PASSWORD}
    volumes:
      - postgres_data:/var/lib/postgresql/data
    ports:
      - "5432:5432"
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U churn_user"]
      interval: 10s
      timeout: 5s
      retries: 5

  # Redis
  redis:
    image: redis:7-alpine
    container_name: churninsight-redis
    ports:
      - "6379:6379"
    healthcheck:
      test: ["CMD", "redis-cli", "ping"]
      interval: 10s
      timeout: 3s
      retries: 5

  # ML Service (FastAPI)
  ml-service:
    build:
      context: ./ml-service
      dockerfile: Dockerfile
    container_name: churninsight-ml
    environment:
      - MODEL_PATH=/app/models
    volumes:
      - ./ml-service/models:/app/models
    ports:
      - "8000:8000"
    healthcheck:
      test: ["CMD", "curl", "-f", "http://localhost:8000/health"]
      interval: 30s
      timeout: 10s
      retries: 3
    restart: unless-stopped

  # Backend (Spring Boot)
  backend:
    build:
      context: ./backend
      dockerfile: Dockerfile
    container_name: churninsight-backend
    environment:
      - SPRING_PROFILES_ACTIVE=prod
      - SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/churninsight
      - SPRING_DATASOURCE_USERNAME=churn_user
      - SPRING_DATASOURCE_PASSWORD=${DB_PASSWORD}
      - SPRING_REDIS_HOST=redis
      - ML_SERVICE_URL=http://ml-service:8000
    ports:
      - "8080:8080"
    depends_on:
      postgres:
        condition: service_healthy
      redis:
        condition: service_healthy
      ml-service:
        condition: service_healthy
    healthcheck:
      test: ["CMD", "curl", "-f", "http://localhost:8080/actuator/health"]
      interval: 30s
      timeout: 10s
      retries: 3
    restart: unless-stopped

  # Frontend (Next.js)
  frontend:
    build:
      context: ./frontend
      dockerfile: Dockerfile
    container_name: churninsight-frontend
    environment:
      - NEXT_PUBLIC_API_URL=http://backend:8080/api
    ports:
      - "3000:3000"
    depends_on:
      - backend
    restart: unless-stopped

  # Streamlit Analytics
  streamlit:
    build:
      context: ./analytics
      dockerfile: Dockerfile
    container_name: churninsight-analytics
    environment:
      - API_URL=http://backend:8080/api
    ports:
      - "8501:8501"
    depends_on:
      - backend
    restart: unless-stopped

volumes:
  postgres_data:

networks:
  default:
    name: churninsight-network
```

---

## 🚀 Estrategias de Optimización

### 1. Performance
- **Caching con Redis**: Predicciones frecuentes
- **Connection Pooling**: HikariCP optimizado
- **Índices en BD**: Queries rápidas
- **Batch Processing**: ML predictions en lote

### 2. Escalabilidad
- **Horizontal Scaling**: Load balancer + múltiples instancias
- **Stateless Services**: Backend y ML service sin estado
- **Database Sharding**: Si crece mucho

### 3. Monitoreo
- **Spring Actuator**: Health checks, metrics
- **Logging centralizado**: ELK stack (futuro)
- **APM**: Application Performance Monitoring

---

Esta arquitectura te posiciona para ganar el hackathon. ¡Es profesional, escalable y completa! 🏆
