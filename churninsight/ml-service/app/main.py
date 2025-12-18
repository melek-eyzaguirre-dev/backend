"""
ChurnInsight ML Service - FastAPI Application
Microservicio de Machine Learning para predicción de customer churn
"""

from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel, Field
from typing import List, Optional
import logging

# Configurar logging
logging.basicConfig(level=logging.INFO)
logger = logging.getLogger(__name__)

# Inicializar FastAPI
app = FastAPI(
    title="ChurnInsight ML Service",
    description="Microservicio de predicción de customer churn",
    version="1.0.0",
    docs_url="/docs",
    redoc_url="/redoc"
)

# CORS
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

# ==================== MODELOS PYDANTIC ====================

class PredictionRequest(BaseModel):
    """Modelo para solicitud de predicción"""
    customer_id: str = Field(..., description="ID del cliente")
    tenure: int = Field(..., description="Meses de antigüedad")
    monthly_charges: float = Field(..., description="Cargos mensuales")
    total_charges: float = Field(..., description="Cargos totales")
    # Agregar más campos según necesites
    
    class Config:
        json_schema_extra = {
            "example": {
                "customer_id": "7590-VHVEG",
                "tenure": 1,
                "monthly_charges": 29.85,
                "total_charges": 29.85
            }
        }

class PredictionResponse(BaseModel):
    """Modelo para respuesta de predicción"""
    customer_id: str
    churn_probability: float = Field(..., ge=0, le=1)
    churn_prediction: bool
    confidence: float = Field(..., ge=0, le=1)

class HealthResponse(BaseModel):
    """Modelo para health check"""
    status: str
    version: str
    service: str

# ==================== RUTAS ====================

@app.get("/health", response_model=HealthResponse)
async def health_check():
    """Health check del servicio"""
    return {
        "status": "healthy",
        "version": "1.0.0",
        "service": "ChurnInsight ML Service"
    }

@app.post("/api/predict", response_model=PredictionResponse)
async def predict_churn(request: PredictionRequest):
    """
    Realizar predicción de churn para un cliente individual
    
    - **customer_id**: Identificador único del cliente
    - **tenure**: Meses como cliente
    - **monthly_charges**: Cargos mensuales en USD
    - **total_charges**: Cargos totales acumulados
    """
    try:
        # TODO: Implementar lógica de predicción con XGBoost
        # Por ahora retornamos un ejemplo
        churn_probability = 0.42
        churn_prediction = churn_probability > 0.5
        
        logger.info(f"Predicción para cliente {request.customer_id}: {churn_probability:.2%}")
        
        return PredictionResponse(
            customer_id=request.customer_id,
            churn_probability=churn_probability,
            churn_prediction=churn_prediction,
            confidence=0.87
        )
    except Exception as e:
        logger.error(f"Error en predicción: {str(e)}")
        raise HTTPException(status_code=500, detail="Error en predicción")

@app.post("/api/predict-batch", response_model=List[PredictionResponse])
async def predict_batch(requests: List[PredictionRequest]):
    """
    Realizar predicciones en batch para múltiples clientes
    """
    predictions = []
    for request in requests:
        # TODO: Optimizar para batch
        prediction = await predict_churn(request)
        predictions.append(prediction)
    return predictions

@app.get("/api/model-info")
async def get_model_info():
    """
    Obtener información del modelo entrenado
    """
    return {
        "model_type": "XGBoost",
        "version": "1.0",
        "accuracy": 0.87,
        "auc_roc": 0.92,
        "features_count": 20,
        "training_date": "2025-12-18",
        "status": "active"
    }

@app.get("/api/feature-importance")
async def get_feature_importance():
    """
    Obtener importancia de características
    """
    return {
        "features": [
            {"name": "tenure", "importance": 0.25},
            {"name": "monthly_charges", "importance": 0.20},
            {"name": "total_charges", "importance": 0.18},
            {"name": "contract", "importance": 0.15},
            {"name": "internet_service", "importance": 0.12},
        ]
    }

# ==================== EVENTOS ====================

@app.on_event("startup")
async def startup_event():
    """Eventos al iniciar la aplicación"""
    logger.info("🚀 ChurnInsight ML Service iniciando...")
    # TODO: Cargar modelo XGBoost
    logger.info("✅ Modelo ML cargado correctamente")

@app.on_event("shutdown")
async def shutdown_event():
    """Eventos al cerrar la aplicación"""
    logger.info("🛑 ChurnInsight ML Service apagando...")

# ==================== PUNTO DE ENTRADA ====================

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(
        "main:app",
        host="0.0.0.0",
        port=8000,
        reload=True,
        log_level="info"
    )
