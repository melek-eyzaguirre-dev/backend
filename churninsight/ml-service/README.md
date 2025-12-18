# 🤖 ChurnInsight ML Service - FastAPI + XGBoost

Microservicio de Machine Learning especializado en predicción de customer churn.

## 🚀 Inicio Rápido

### Requisitos
- Python 3.10+
- pip o conda

### Instalación

```bash
# 1. Crear entorno virtual
python -m venv venv

# 2. Activar entorno
# En Windows:
venv\Scripts\activate
# En Linux/Mac:
source venv/bin/activate

# 3. Instalar dependencias
pip install -r requirements.txt

# 4. Ejecutar servidor
uvicorn app.main:app --reload
```

El servicio estará disponible en `http://localhost:8000`

## 📚 Documentación API

Accede a Swagger UI después de iniciar:
- **URL**: http://localhost:8000/docs
- **ReDoc**: http://localhost:8000/redoc

## 🏗️ Estructura del Proyecto

```
ml-service/
├── app/
│   ├── main.py                 # Punto de entrada FastAPI
│   ├── models.py               # Pydantic models
│   ├── predictor.py            # Lógica de predicción
│   ├── preprocessing.py        # Preparación de datos
│   └── config.py               # Configuración
├── models/                     # Modelos entrenados (.pkl, .joblib)
├── notebooks/                  # Notebooks de experimentación
├── requirements.txt
├── .env                        # Variables de entorno
└── README.md
```

## 🔌 Endpoints Principales

### Health Check
```bash
GET /health
```

### Predicción Única
```bash
POST /api/predict
Content-Type: application/json

{
  "customer_id": "123",
  "tenure": 24,
  "monthly_charges": 65.5,
  "total_charges": 1570.0,
  ...
}
```

**Response:**
```json
{
  "customer_id": "123",
  "churn_probability": 0.78,
  "churn_prediction": true,
  "confidence": 0.92
}
```

### Predicción Batch
```bash
POST /api/predict-batch
Content-Type: application/json

[
  { "customer_id": "1", ... },
  { "customer_id": "2", ... }
]
```

## 🧠 Modelo de Machine Learning

- **Algoritmo**: XGBoost
- **Target**: Churn (Sí/No)
- **Features**: ~20 variables de cliente
- **Métrica**: AUC-ROC

### Características principales
1. Predicción de probabilidad de churn
2. Explicabilidad SHAP
3. Feature importance
4. Validación en tiempo real

## 🔧 Configuración

Crear archivo `.env`:
```env
# FastAPI
DEBUG=False
API_PORT=8000

# ML Model
MODEL_PATH=models/churn_model.pkl
PREPROCESSING_PATH=models/preprocessor.pkl

# Logging
LOG_LEVEL=INFO
```

## 📊 Flujo de Datos

```
Request JSON
    ↓
Validación Pydantic
    ↓
Preprocesamiento (scaling, encoding)
    ↓
XGBoost Prediction
    ↓
Postprocesamiento (probabilidad)
    ↓
Response JSON
```

## 🧪 Testing

```bash
# Tests unitarios
pytest

# Con cobertura
pytest --cov=app

# Test de performance
locust -f locustfile.py
```

## 🐳 Docker

```bash
# Construir imagen
docker build -t churninsight-ml:latest .

# Ejecutar contenedor
docker run -p 8000:8000 churninsight-ml:latest
```

## 📦 Dependencias Principales

| Paquete | Versión | Propósito |
|---------|---------|----------|
| fastapi | 0.104+ | Framework web |
| uvicorn | 0.24+ | ASGI server |
| pandas | 2.1+ | Procesamiento de datos |
| numpy | 1.26+ | Computación numérica |
| scikit-learn | 1.3+ | ML utilities |
| xgboost | 2.0+ | Modelo predictivo |
| pydantic | 2.5+ | Validación de datos |

## 🚨 Troubleshooting

**Puerto 8000 en uso:**
```bash
uvicorn app.main:app --port 8001
```

**Error de importación de módulos:**
```bash
# Reinstalar entorno
pip install --upgrade --force-reinstall -r requirements.txt
```

**Modelo no encontrado:**
- Verificar ruta en `.env`
- Entrenar modelo: `python app/train_model.py`

## 🔄 CI/CD

El servicio será deployado en OCI Free Tier con:
- GitHub Actions para testing
- Docker para containerización
- Auto-deploy en push a main

---

Para más información, ver [documentación principal](../docs/ARQUITECTURA_TECNICA.md)
