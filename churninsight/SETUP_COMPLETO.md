# 🚀 Setup Completo ChurnInsight - Paso a Paso

## 📋 Índice
1. [PostgreSQL - Instalación y Configuración](#1-postgresql)
2. [Redis - Instalación y Configuración](#2-redis)
3. [Backend Spring Boot - Iniciar](#3-backend-spring-boot)
4. [Importar CSV a PostgreSQL](#4-importar-csv)
5. [ML Service (FastAPI) - Configuración](#5-ml-service-fastapi)
6. [Integración Completa](#6-integración-completa)

---

## 1. PostgreSQL

### Paso 1.1: Instalación

**Opción A: Instalador Oficial (Recomendado)**

1. Descargar PostgreSQL 15 o superior:
   - URL: https://www.postgresql.org/download/windows/
   - Descargar: postgresql-15.x-windows-x64.exe

2. Ejecutar instalador:
   - Password para usuario `postgres`: **postgres** (o la que prefieras)
   - Puerto: **5432** (predeterminado)
   - Locale: **Spanish, Mexico** (o default)

3. Verificar instalación:
```bash
# En una NUEVA terminal (cmd o PowerShell)
psql --version
# Debe mostrar: psql (PostgreSQL) 15.x
```

**Opción B: Usando Scoop (si lo tienes)**
```bash
scoop install postgresql
```

**Opción C: Docker (alternativa rápida)**
```bash
docker run --name postgres-churn -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:15
```

### Paso 1.2: Configurar Base de Datos

**En CMD o PowerShell:**

```bash
# Conectarse a PostgreSQL como superusuario
psql -U postgres

# Si pide password, usa la que configuraste en la instalación
```

**Dentro de psql, ejecutar estos comandos:**

```sql
-- Crear base de datos
CREATE DATABASE churninsight;

-- Crear usuario
CREATE USER churninsight WITH PASSWORD 'churninsight2024';

-- Otorgar todos los privilegios
GRANT ALL PRIVILEGES ON DATABASE churninsight TO churninsight;

-- Salir
\q
```

**Conectarse a la nueva base de datos:**

```bash
# Conectarse como el nuevo usuario
psql -U churninsight -d churninsight

# Password: churninsight2024
```

**Dentro de psql, configurar permisos:**

```sql
-- Otorgar permisos en el esquema public (PostgreSQL 15+)
GRANT ALL ON SCHEMA public TO churninsight;
GRANT CREATE ON SCHEMA public TO churninsight;

-- Verificar conexión
SELECT current_database(), current_user;
-- Debe mostrar: churninsight | churninsight

-- Listar tablas (estará vacío por ahora)
\dt

-- Salir
\q
```

### Paso 1.3: Verificar Configuración

Editar `backend/src/main/resources/application.properties` para asegurar:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/churninsight
spring.datasource.username=churninsight
spring.datasource.password=churninsight2024
spring.jpa.hibernate.ddl-auto=update
```

✅ **PostgreSQL Listo**

---

## 2. Redis

### Paso 2.1: Instalación en Windows

**Opción A: Memurai (Redis para Windows - Recomendado)**

1. Descargar Memurai (versión gratuita de Redis para Windows):
   - URL: https://www.memurai.com/get-memurai
   - Descargar: Memurai-Developer-v4.x.x.msi

2. Instalar:
   - Ejecutar el instalador
   - Dejar configuración predeterminada
   - Puerto: 6379

3. Verificar servicio:
```bash
# En CMD
sc query Memurai
# Debe mostrar: RUNNING
```

**Opción B: WSL2 + Redis (Alternativa)**

Si tienes WSL2 instalado:
```bash
# En WSL2
sudo apt update
sudo apt install redis-server
sudo service redis-server start
redis-cli ping
# Debe responder: PONG
```

**Opción C: Docker (Más simple)**

```bash
docker run --name redis-churn -p 6379:6379 -d redis:7-alpine
```

**Opción D: Deshabilitar Redis (Si no lo necesitas)**

En `backend/pom.xml`, comentar la dependencia:
```xml
<!-- Comentar si no usas Redis
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>
-->
```

### Paso 2.2: Verificar Redis

```bash
# Conectarse a Redis
redis-cli

# Probar
127.0.0.1:6379> ping
PONG

127.0.0.1:6379> set test "hola"
OK

127.0.0.1:6379> get test
"hola"

127.0.0.1:6379> exit
```

✅ **Redis Listo** (o deshabilitado si no lo necesitas)

---

## 3. Backend Spring Boot

### Paso 3.1: Iniciar Backend

```bash
cd e:\proyectos\alura\hacakton\churninsight\backend

# Usar Java 17 (IMPORTANTE)
mvnw17.bat spring-boot:run
```

### Paso 3.2: Verificar Inicio

Deberías ver en la consola:

```
Started ChurnInsightApplication in X.XXX seconds
Tomcat started on port 8080
```

### Paso 3.3: Verificar Swagger UI

Abrir en navegador: http://localhost:8080/swagger-ui.html

Deberías ver la documentación completa de la API.

✅ **Backend corriendo en puerto 8080**

---

## 4. Importar CSV

### Paso 4.1: Ubicar el archivo CSV

```bash
# Verificar que existe
dir e:\proyectos\alura\hacakton\churninsight\dataset\archive\WA_Fn-UseC_-Telco-Customer-Churn.csv
```

### Paso 4.2: Importar usando Swagger UI (Más fácil)

1. **Abrir Swagger UI**: http://localhost:8080/swagger-ui.html
2. **Buscar sección**: `customer-controller`
3. **Endpoint**: `POST /api/customers/import`
4. **Click**: "Try it out"
5. **Seleccionar archivo**: Click en "Choose File"
6. **Navegar a**: `e:\proyectos\alura\hacakton\churninsight\dataset\archive\WA_Fn-UseC_-Telco-Customer-Churn.csv`
7. **Click**: "Execute"
8. **Ver respuesta**: Debe mostrar algo como:
   ```json
   {
     "message": "Imported 7043 customers successfully"
   }
   ```

### Paso 4.3: Importar usando PowerShell

```powershell
$csvPath = "e:\proyectos\alura\hacakton\churninsight\dataset\archive\WA_Fn-UseC_-Telco-Customer-Churn.csv"
$uri = "http://localhost:8080/api/customers/import"

# Crear formulario multipart
$form = @{
    file = Get-Item -Path $csvPath
}

# Enviar petición
Invoke-RestMethod -Uri $uri -Method Post -Form $form -ContentType "multipart/form-data"
```

### Paso 4.4: Verificar Importación

**En PostgreSQL:**
```bash
psql -U churninsight -d churninsight
```

```sql
-- Contar registros
SELECT COUNT(*) FROM customers;
-- Debe mostrar: 7043

-- Ver estructura
\d customers

-- Ver primeros 5 registros
SELECT customer_id, gender, tenure, contract, monthly_charges, churn 
FROM customers 
LIMIT 5;

-- Estadísticas básicas
SELECT 
    COUNT(*) as total,
    COUNT(CASE WHEN churn = 'Yes' THEN 1 END) as churned,
    COUNT(CASE WHEN churn = 'No' THEN 1 END) as active,
    ROUND(AVG(monthly_charges), 2) as avg_monthly_charge
FROM customers;
```

✅ **CSV Importado - 7043 clientes en PostgreSQL**

---

## 5. ML Service (FastAPI)

### Paso 5.1: Crear Estructura del Proyecto ML

```bash
cd e:\proyectos\alura\hacakton\churninsight

# Crear directorio para ML service
mkdir ml_service
cd ml_service
```

### Paso 5.2: Crear Entorno Virtual Python

```bash
# Crear entorno virtual
python -m venv venv

# Activar entorno virtual
.\venv\Scripts\activate

# Actualizar pip
python -m pip install --upgrade pip
```

### Paso 5.3: Instalar Dependencias

```bash
# Instalar FastAPI y dependencias ML
pip install fastapi uvicorn
pip install pandas numpy scikit-learn
pip install joblib
pip install pydantic
```

### Paso 5.4: Crear archivo requirements.txt

Crear `ml_service/requirements.txt`:
```txt
fastapi==0.109.0
uvicorn[standard]==0.27.0
pandas==2.1.4
numpy==1.26.3
scikit-learn==1.4.0
joblib==1.3.2
pydantic==2.5.3
```

### Paso 5.5: Entrenar Modelo (Notebook de Data Science)

Crear `ml_service/train_model.py`:

```python
"""
Script para entrenar el modelo de predicción de churn
Basado en el dataset de Telco Customer Churn
"""

import pandas as pd
import numpy as np
from sklearn.model_selection import train_test_split
from sklearn.ensemble import RandomForestClassifier
from sklearn.preprocessing import LabelEncoder
from sklearn.metrics import classification_report, confusion_matrix
import joblib
import json

# Cargar datos
print("Cargando dataset...")
df = pd.read_csv('../dataset/archive/WA_Fn-UseC_-Telco-Customer-Churn.csv')

print(f"Dataset cargado: {df.shape[0]} filas, {df.shape[1]} columnas")
print("\nPrimeras filas:")
print(df.head())

# Preprocesamiento
print("\nPreprocesando datos...")

# Convertir TotalCharges a numérico
df['TotalCharges'] = pd.to_numeric(df['TotalCharges'], errors='coerce')
df['TotalCharges'].fillna(0, inplace=True)

# Convertir SeniorCitizen a string para consistencia
df['SeniorCitizen'] = df['SeniorCitizen'].astype(str)

# Columnas a codificar
categorical_columns = [
    'gender', 'SeniorCitizen', 'Partner', 'Dependents',
    'PhoneService', 'MultipleLines', 'InternetService',
    'OnlineSecurity', 'OnlineBackup', 'DeviceProtection',
    'TechSupport', 'StreamingTV', 'StreamingMovies',
    'Contract', 'PaperlessBilling', 'PaymentMethod'
]

# Label Encoding
label_encoders = {}
for col in categorical_columns:
    le = LabelEncoder()
    df[col] = le.fit_transform(df[col].astype(str))
    label_encoders[col] = le

# Target
df['Churn'] = (df['Churn'] == 'Yes').astype(int)

# Features y target
feature_columns = ['tenure', 'MonthlyCharges', 'TotalCharges'] + categorical_columns
X = df[feature_columns]
y = df['Churn']

print(f"\nFeatures: {len(feature_columns)}")
print(f"Distribución de clases:")
print(y.value_counts())

# Split
X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42, stratify=y
)

print(f"\nTrain: {X_train.shape[0]} samples")
print(f"Test: {X_test.shape[0]} samples")

# Entrenar modelo
print("\nEntrenando Random Forest...")
model = RandomForestClassifier(
    n_estimators=100,
    max_depth=10,
    min_samples_split=10,
    min_samples_leaf=5,
    random_state=42,
    n_jobs=-1
)

model.fit(X_train, y_train)

# Evaluar
print("\nEvaluando modelo...")
y_pred = model.predict(X_test)
y_pred_proba = model.predict_proba(X_test)

print("\nClassification Report:")
print(classification_report(y_test, y_pred))

print("\nConfusion Matrix:")
print(confusion_matrix(y_test, y_pred))

# Feature importance
feature_importance = pd.DataFrame({
    'feature': feature_columns,
    'importance': model.feature_importances_
}).sort_values('importance', ascending=False)

print("\nTop 10 Features:")
print(feature_importance.head(10))

# Guardar modelo
print("\nGuardando modelo...")
joblib.dump(model, 'churn_model.pkl')

# Guardar encoders
joblib.dump(label_encoders, 'label_encoders.pkl')

# Guardar feature columns
with open('feature_columns.json', 'w') as f:
    json.dump(feature_columns, f)

# Guardar métricas
accuracy = model.score(X_test, y_test)
metrics = {
    'accuracy': float(accuracy),
    'n_features': len(feature_columns),
    'n_train_samples': len(X_train),
    'n_test_samples': len(X_test),
    'feature_importance': feature_importance.head(10).to_dict('records')
}

with open('model_metrics.json', 'w') as f:
    json.dump(metrics, f, indent=2)

print(f"\n✅ Modelo guardado con accuracy: {accuracy:.4f}")
print("Archivos generados:")
print("  - churn_model.pkl")
print("  - label_encoders.pkl")
print("  - feature_columns.json")
print("  - model_metrics.json")
```

### Paso 5.6: Ejecutar Entrenamiento

```bash
cd e:\proyectos\alura\hacakton\churninsight\ml_service

# Asegurarse de que el entorno virtual esté activo
.\venv\Scripts\activate

# Entrenar modelo
python train_model.py
```

Deberías ver:
```
Dataset cargado: 7043 filas, 21 columnas
Entrenando Random Forest...
✅ Modelo guardado con accuracy: 0.8XXX
```

### Paso 5.7: Crear API FastAPI

Crear `ml_service/main.py`:

```python
"""
FastAPI ML Service para predicción de churn
"""

from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel, Field
from typing import Optional, Dict, Any
import joblib
import numpy as np
import pandas as pd
import json
import os

# Inicializar FastAPI
app = FastAPI(
    title="ChurnInsight ML API",
    description="API de predicción de churn usando Random Forest",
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

# Cargar modelo
MODEL_PATH = "churn_model.pkl"
ENCODERS_PATH = "label_encoders.pkl"
FEATURES_PATH = "feature_columns.json"
METRICS_PATH = "model_metrics.json"

model = None
label_encoders = None
feature_columns = None
model_metrics = None

@app.on_event("startup")
def load_model():
    global model, label_encoders, feature_columns, model_metrics
    
    if not os.path.exists(MODEL_PATH):
        raise Exception(f"Modelo no encontrado: {MODEL_PATH}")
    
    print("Cargando modelo...")
    model = joblib.load(MODEL_PATH)
    label_encoders = joblib.load(ENCODERS_PATH)
    
    with open(FEATURES_PATH, 'r') as f:
        feature_columns = json.load(f)
    
    with open(METRICS_PATH, 'r') as f:
        model_metrics = json.load(f)
    
    print(f"✅ Modelo cargado - Accuracy: {model_metrics['accuracy']:.4f}")

# Modelos Pydantic
class CustomerData(BaseModel):
    customerId: str = Field(..., description="ID del cliente")
    gender: str = Field(..., description="Male o Female")
    seniorCitizen: int = Field(..., description="0 o 1")
    partner: str = Field(..., description="Yes o No")
    dependents: str = Field(..., description="Yes o No")
    tenure: int = Field(..., ge=0, description="Meses como cliente")
    phoneService: str = Field(..., description="Yes o No")
    multipleLines: str = Field(..., description="Yes, No, No phone service")
    internetService: str = Field(..., description="DSL, Fiber optic, No")
    onlineSecurity: str = Field(..., description="Yes, No, No internet service")
    onlineBackup: str = Field(..., description="Yes, No, No internet service")
    deviceProtection: str = Field(..., description="Yes, No, No internet service")
    techSupport: str = Field(..., description="Yes, No, No internet service")
    streamingTv: str = Field(..., description="Yes, No, No internet service")
    streamingMovies: str = Field(..., description="Yes, No, No internet service")
    contract: str = Field(..., description="Month-to-month, One year, Two year")
    paperlessBilling: str = Field(..., description="Yes o No")
    paymentMethod: str = Field(..., description="Método de pago")
    monthlyCharges: float = Field(..., ge=0, description="Cargo mensual")
    totalCharges: float = Field(..., ge=0, description="Cargo total")

class PredictionResponse(BaseModel):
    customerId: str
    churnProbability: float
    churnPrediction: bool
    confidence: float
    topFeature1: str
    topFeature2: str
    topFeature3: str
    topFeature1Impact: float
    topFeature2Impact: float
    topFeature3Impact: float

# Endpoints
@app.get("/")
def read_root():
    return {
        "service": "ChurnInsight ML API",
        "version": "1.0.0",
        "status": "running",
        "model_loaded": model is not None,
        "endpoints": {
            "health": "/health",
            "predict": "/predict",
            "model_info": "/model/info"
        }
    }

@app.get("/health")
def health_check():
    return {
        "status": "healthy",
        "model_loaded": model is not None,
        "accuracy": model_metrics["accuracy"] if model_metrics else None
    }

@app.get("/model/info")
def model_info():
    if not model_metrics:
        raise HTTPException(status_code=503, detail="Modelo no cargado")
    
    return {
        "model_type": "RandomForestClassifier",
        "metrics": model_metrics,
        "features": feature_columns
    }

@app.post("/predict", response_model=PredictionResponse)
def predict_churn(customer: CustomerData):
    if model is None:
        raise HTTPException(status_code=503, detail="Modelo no cargado")
    
    try:
        # Preparar datos
        data = {
            'tenure': customer.tenure,
            'MonthlyCharges': customer.monthlyCharges,
            'TotalCharges': customer.totalCharges,
            'gender': customer.gender,
            'SeniorCitizen': str(customer.seniorCitizen),
            'Partner': customer.partner,
            'Dependents': customer.dependents,
            'PhoneService': customer.phoneService,
            'MultipleLines': customer.multipleLines,
            'InternetService': customer.internetService,
            'OnlineSecurity': customer.onlineSecurity,
            'OnlineBackup': customer.onlineBackup,
            'DeviceProtection': customer.deviceProtection,
            'TechSupport': customer.techSupport,
            'StreamingTV': customer.streamingTv,
            'StreamingMovies': customer.streamingMovies,
            'Contract': customer.contract,
            'PaperlessBilling': customer.paperlessBilling,
            'PaymentMethod': customer.paymentMethod
        }
        
        # Codificar variables categóricas
        for col, encoder in label_encoders.items():
            if col in data:
                try:
                    data[col] = encoder.transform([data[col]])[0]
                except ValueError:
                    # Si el valor no existe en el encoder, usar el más común
                    data[col] = 0
        
        # Crear DataFrame con el orden correcto de features
        X = pd.DataFrame([data])[feature_columns]
        
        # Predicción
        prediction = model.predict(X)[0]
        probability = model.predict_proba(X)[0][1]  # Probabilidad de churn
        confidence = max(model.predict_proba(X)[0])
        
        # Feature importance para este cliente
        feature_importance = model.feature_importances_
        top_indices = np.argsort(feature_importance)[-3:][::-1]
        
        return PredictionResponse(
            customerId=customer.customerId,
            churnProbability=float(probability),
            churnPrediction=bool(prediction),
            confidence=float(confidence),
            topFeature1=feature_columns[top_indices[0]],
            topFeature2=feature_columns[top_indices[1]],
            topFeature3=feature_columns[top_indices[2]],
            topFeature1Impact=float(feature_importance[top_indices[0]]),
            topFeature2Impact=float(feature_importance[top_indices[1]]),
            topFeature3Impact=float(feature_importance[top_indices[2]])
        )
        
    except Exception as e:
        raise HTTPException(status_code=500, detail=f"Error en predicción: {str(e)}")

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)
```

### Paso 5.8: Iniciar ML Service

```bash
cd e:\proyectos\alura\hacakton\churninsight\ml_service

# Activar entorno virtual
.\venv\Scripts\activate

# Iniciar FastAPI
python main.py
```

O usando uvicorn directamente:
```bash
uvicorn main:app --reload --port 8000
```

Deberías ver:
```
INFO:     Uvicorn running on http://0.0.0.0:8000
INFO:     Application startup complete.
✅ Modelo cargado - Accuracy: 0.8XXX
```

### Paso 5.9: Verificar ML API

Abrir en navegador: http://localhost:8000/docs

✅ **ML Service corriendo en puerto 8000**

---

## 6. Integración Completa

### Paso 6.1: Verificar Todos los Servicios

**Terminal 1 - PostgreSQL:**
```bash
# Verificar que PostgreSQL esté corriendo
sc query postgresql-x64-15
# Debe mostrar: RUNNING
```

**Terminal 2 - Redis:**
```bash
# Verificar que Redis/Memurai esté corriendo
sc query Memurai
# Debe mostrar: RUNNING

# O conectarse
redis-cli ping
# Debe responder: PONG
```

**Terminal 3 - Backend Spring Boot:**
```bash
cd e:\proyectos\alura\hacakton\churninsight\backend
mvnw17.bat spring-boot:run

# Verificar: http://localhost:8080/swagger-ui.html
```

**Terminal 4 - ML Service FastAPI:**
```bash
cd e:\proyectos\alura\hacakton\churninsight\ml_service
.\venv\Scripts\activate
python main.py

# Verificar: http://localhost:8000/docs
```

### Paso 6.2: Probar Integración Completa

**1. Obtener un cliente de la base de datos:**

```bash
# En navegador o Postman
GET http://localhost:8080/api/customers?page=0&size=1
```

**2. Hacer una predicción:**

En Swagger del backend (http://localhost:8080/swagger-ui.html):
- Endpoint: `POST /api/predictions`
- Body (usa el customerId del paso anterior):
```json
{
  "customerId": "7590-VHVEG"
}
```

**3. Verificar resultado:**

El backend llamará al ML Service y guardará la predicción en PostgreSQL.

### Paso 6.3: Ver Predicciones en PostgreSQL

```bash
psql -U churninsight -d churninsight
```

```sql
-- Ver predicciones
SELECT * FROM predictions ORDER BY created_at DESC LIMIT 5;

-- Estadísticas
SELECT 
    COUNT(*) as total_predictions,
    COUNT(CASE WHEN churn_prediction = true THEN 1 END) as predicted_churn,
    ROUND(AVG(churn_probability), 3) as avg_probability
FROM predictions;
```

---

## 📊 Flujo Completo de Data Science

### Como lo implementa el equipo de Data Science:

```
1. EXPLORACIÓN DE DATOS (EDA)
   ├── Cargar dataset (WA_Fn-UseC_-Telco-Customer-Churn.csv)
   ├── Análisis estadístico descriptivo
   ├── Visualizaciones (distribuciones, correlaciones)
   └── Identificar valores faltantes y outliers

2. PREPROCESAMIENTO
   ├── Limpieza de datos
   │   ├── TotalCharges: convertir a numérico, rellenar NaN
   │   └── SeniorCitizen: normalizar formato
   ├── Encoding de variables categóricas
   │   ├── Label Encoding para variables ordinales
   │   └── One-Hot Encoding para nominales (opcional)
   └── Feature Engineering
       ├── Crear nuevas features (ej: TotalCharges/tenure = avg_monthly)
       └── Normalización/Estandarización si es necesario

3. DIVISIÓN DE DATOS
   ├── Train/Test Split (80/20)
   ├── Stratified Split (mantener proporción de churn)
   └── Validación cruzada (K-Fold) para validación robusta

4. ENTRENAMIENTO DE MODELOS
   ├── Modelos candidatos:
   │   ├── Logistic Regression (baseline)
   │   ├── Random Forest (usado en este proyecto)
   │   ├── Gradient Boosting (XGBoost, LightGBM)
   │   └── Neural Networks (para datasets grandes)
   ├── Hyperparameter Tuning
   │   ├── Grid Search
   │   └── Random Search
   └── Cross-validation para evitar overfitting

5. EVALUACIÓN
   ├── Métricas:
   │   ├── Accuracy
   │   ├── Precision, Recall, F1-Score
   │   ├── ROC-AUC
   │   └── Confusion Matrix
   ├── Feature Importance Analysis
   └── Error Analysis (falsos positivos/negativos)

6. DESPLIEGUE
   ├── Serialización del modelo (joblib/pickle)
   ├── Crear API REST (FastAPI)
   ├── Dockerización
   ├── CI/CD Pipeline
   └── Monitoreo en producción

7. MANTENIMIENTO
   ├── Reentrenamiento periódico
   ├── Monitoreo de drift (cambios en los datos)
   ├── A/B Testing de nuevos modelos
   └── Actualización de features
```

### Notebooks Típicos de Data Science:

**1. `01_EDA.ipynb` - Análisis Exploratorio:**
```python
import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

# Cargar datos
df = pd.read_csv('dataset.csv')

# Análisis básico
df.info()
df.describe()

# Visualizaciones
sns.countplot(data=df, x='Churn')
sns.heatmap(df.corr(), annot=True)

# Distribuciones
df.hist(figsize=(20, 15))
```

**2. `02_Preprocessing.ipynb` - Preprocesamiento:**
```python
# Limpieza
df['TotalCharges'] = pd.to_numeric(df['TotalCharges'], errors='coerce')
df.dropna(inplace=True)

# Encoding
from sklearn.preprocessing import LabelEncoder
le = LabelEncoder()
df['gender_encoded'] = le.fit_transform(df['gender'])

# Feature engineering
df['avg_monthly'] = df['TotalCharges'] / df['tenure']
```

**3. `03_Model_Training.ipynb` - Entrenamiento:**
```python
from sklearn.model_selection import train_test_split, cross_val_score
from sklearn.ensemble import RandomForestClassifier

# Split
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2)

# Entrenar
model = RandomForestClassifier(n_estimators=100)
model.fit(X_train, y_train)

# Validación cruzada
scores = cross_val_score(model, X_train, y_train, cv=5)
print(f"CV Score: {scores.mean():.3f} (+/- {scores.std():.3f})")
```

**4. `04_Model_Evaluation.ipynb` - Evaluación:**
```python
from sklearn.metrics import classification_report, roc_auc_score

# Predicciones
y_pred = model.predict(X_test)
y_proba = model.predict_proba(X_test)[:, 1]

# Métricas
print(classification_report(y_test, y_pred))
print(f"ROC-AUC: {roc_auc_score(y_test, y_proba):.3f}")

# Feature importance
importance_df = pd.DataFrame({
    'feature': feature_names,
    'importance': model.feature_importances_
}).sort_values('importance', ascending=False)
```

---

## ✅ Checklist Final

- [ ] PostgreSQL instalado y corriendo
- [ ] Base de datos `churninsight` creada
- [ ] Usuario `churninsight` configurado
- [ ] Redis instalado y corriendo (o deshabilitado)
- [ ] Backend Spring Boot compilando (Java 17)
- [ ] Backend corriendo en puerto 8080
- [ ] Swagger UI accesible
- [ ] CSV importado (7043 clientes)
- [ ] Python 3.12+ instalado
- [ ] Entorno virtual de ML creado
- [ ] Dependencias ML instaladas
- [ ] Modelo entrenado (churn_model.pkl)
- [ ] ML Service corriendo en puerto 8000
- [ ] FastAPI docs accesible
- [ ] Predicción de prueba exitosa
- [ ] Integración backend ↔ ML funcionando

---

## 🆘 Troubleshooting Común

### PostgreSQL no inicia
```bash
# Verificar servicio
sc query postgresql-x64-15

# Iniciar manualmente
net start postgresql-x64-15
```

### Redis no instalado
**Opción simple:** Comentar dependencia en `pom.xml` y reiniciar backend

### Java 25 en lugar de 17
**Solución:** Usar siempre `mvnw17.bat` en lugar de `mvn`

### ML Service no encuentra modelo
```bash
# Asegurarse de estar en el directorio correcto
cd e:\proyectos\alura\hacakton\churninsight\ml_service

# Verificar archivos
dir churn_model.pkl
dir label_encoders.pkl
```

### Backend no conecta con ML Service
Verificar que ambos estén corriendo:
- Backend: http://localhost:8080/actuator/health
- ML: http://localhost:8000/health

---

## 🎯 Próximos Pasos

1. Crear frontend (React/Vue) para visualizar predicciones
2. Dockerizar todos los servicios
3. Agregar CI/CD con GitHub Actions
4. Monitoreo con Prometheus/Grafana
5. Dashboard de métricas de negocio

---

**¿Listo para hacer un proyecto ganador? ¡Manos a la obra! 🚀**
