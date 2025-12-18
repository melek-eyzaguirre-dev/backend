# 🎯 Guía de Inicio Rápido - ChurnInsight

## ⚡ Quick Start para el Equipo

Esta guía te ayudará a empezar a trabajar en el proyecto inmediatamente.

---

## 📋 Pre-requisitos

### Software Necesario

- **Git**: Control de versiones
- **Docker & Docker Compose**: Containerización
- **Node.js 18+**: Para Next.js
- **Java 17+**: Para Spring Boot
- **Python 3.10+**: Para ML y notebooks
- **PostgreSQL 15**: Base de datos (o usar Docker)
- **Redis**: Cache (o usar Docker)
- **IDE Recomendado**:
  - IntelliJ IDEA (Backend)
  - VSCode (Frontend, ML)
  - Jupyter Lab (Notebooks)

---

## 🚀 Setup Inicial (Día 1)

### 1. Estructura del Repositorio

Crear la siguiente estructura de monorepo:

```
churninsight/
├── README.md
├── docker-compose.yml
├── .gitignore
├── docs/
│   ├── PLAN_DESARROLLO.md
│   ├── ARQUITECTURA_TECNICA.md
│   └── API_DOCUMENTATION.md
├── backend/               # Spring Boot
│   ├── src/
│   ├── pom.xml
│   ├── Dockerfile
│   └── README.md
├── frontend/              # Next.js
│   ├── app/
│   ├── components/
│   ├── package.json
│   ├── Dockerfile
│   └── README.md
├── ml-service/            # FastAPI
│   ├── app/
│   ├── models/
│   ├── requirements.txt
│   ├── Dockerfile
│   └── README.md
├── notebooks/             # Jupyter Notebooks
│   ├── 01_EDA.ipynb
│   ├── 02_Feature_Engineering.ipynb
│   ├── 03_Modeling.ipynb
│   └── 04_Explainability.ipynb
├── analytics/             # Streamlit Dashboard
│   ├── app.py
│   ├── requirements.txt
│   └── Dockerfile
└── scripts/
    ├── setup.sh
    └── deploy.sh
```

### 2. Crear Repositorio Git

```bash
# Crear repositorio en GitHub
# Nombre sugerido: churninsight

# Clonar localmente
git clone https://github.com/tu-usuario/churninsight.git
cd churninsight

# Crear estructura
mkdir -p backend frontend ml-service notebooks analytics scripts docs

# Inicializar .gitignore
cat > .gitignore << 'EOF'
# IDEs
.idea/
.vscode/
*.swp
*.swo

# Node
node_modules/
.next/
out/
*.log

# Python
__pycache__/
*.py[cod]
*.so
.Python
venv/
env/
.ipynb_checkpoints/

# Java
target/
*.class
*.jar
*.war

# Env
.env
.env.local
*.env

# OS
.DS_Store
Thumbs.db

# Datos sensibles
*.csv
*.xlsx
data/
!notebooks/sample_data.csv
EOF

# Commit inicial
git add .
git commit -m "Initial project structure"
git push origin main
```

### 3. Setup del Backend (Spring Boot)

```bash
cd backend

# Opción 1: Usar Spring Initializr (https://start.spring.io/)
# - Project: Maven
# - Language: Java
# - Spring Boot: 3.2.x
# - Packaging: Jar
# - Java: 17

# Dependencies:
# - Spring Web
# - Spring Data JPA
# - PostgreSQL Driver
# - Spring Data Redis
# - Lombok
# - Validation
# - Spring Boot Actuator
# - Flyway Migration

# O descargar con curl:
curl https://start.spring.io/starter.zip \
  -d dependencies=web,data-jpa,postgresql,data-redis,lombok,validation,actuator,flyway \
  -d type=maven-project \
  -d language=java \
  -d bootVersion=3.2.0 \
  -d baseDir=backend \
  -d groupId=com.churninsight \
  -d artifactId=backend \
  -o backend.zip

unzip backend.zip -d .
rm backend.zip

# Crear estructura de paquetes
mkdir -p src/main/java/com/churninsight/{config,controller,service,repository,model,dto,exception,util}
mkdir -p src/main/resources/db/migration
mkdir -p src/test/java/com/churninsight
```

**application.yml:**

```yaml
spring:
  application:
    name: churninsight-backend
  
  datasource:
    url: jdbc:postgresql://localhost:5432/churninsight
    username: churn_user
    password: ${DB_PASSWORD:changeme}
    driver-class-name: org.postgresql.Driver
  
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true
  
  flyway:
    enabled: true
    baseline-on-migrate: true
  
  data:
    redis:
      host: localhost
      port: 6379

server:
  port: 8080
  error:
    include-message: always

ml-service:
  url: http://localhost:8000

logging:
  level:
    com.churninsight: DEBUG
    org.hibernate.SQL: DEBUG
```

### 4. Setup del Frontend (Next.js)

```bash
cd frontend

# Crear proyecto Next.js con TypeScript
npx create-next-app@latest . --typescript --tailwind --app --src-dir --import-alias "@/*"

# Instalar Shadcn/ui
npx shadcn-ui@latest init

# Configuración de Shadcn (elegir opciones):
# - TypeScript: Yes
# - Style: Default
# - Base color: Slate
# - Global CSS: src/app/globals.css
# - CSS variables: Yes
# - Tailwind config: tailwind.config.ts
# - Components: @/components
# - Utils: @/lib/utils

# Instalar componentes base de Shadcn
npx shadcn-ui@latest add button
npx shadcn-ui@latest add card
npx shadcn-ui@latest add input
npx shadcn-ui@latest add label
npx shadcn-ui@latest add select
npx shadcn-ui@latest add table
npx shadcn-ui@latest add dialog
npx shadcn-ui@latest add toast

# Instalar dependencias adicionales
npm install axios @tanstack/react-query recharts
npm install -D @types/node
```

**Estructura de archivos:**

```typescript
// lib/api-client.ts
import axios from 'axios';

export const apiClient = axios.create({
  baseURL: process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080/api',
  headers: {
    'Content-Type': 'application/json',
  },
});

// lib/types.ts
export interface Customer {
  id: number;
  name: string;
  email: string;
  tenure_months: number;
  payment_delays: number;
  monthly_usage: number;
  plan_type: string;
}

export interface PredictionRequest {
  tenure_months: number;
  payment_delays: number;
  monthly_usage: number;
  plan_type: string;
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
```

### 5. Setup del ML Service (FastAPI)

```bash
cd ml-service

# Crear ambiente virtual
python -m venv venv

# Activar ambiente (Windows)
venv\Scripts\activate

# Activar ambiente (Linux/Mac)
source venv/bin/activate

# Crear requirements.txt
cat > requirements.txt << 'EOF'
fastapi==0.104.1
uvicorn[standard]==0.24.0
pydantic==2.5.0
scikit-learn==1.3.2
xgboost==2.0.2
pandas==2.1.3
numpy==1.26.2
shap==0.43.0
joblib==1.3.2
python-multipart==0.0.6
EOF

# Instalar dependencias
pip install -r requirements.txt

# Crear estructura
mkdir -p app/{api,models,schemas,utils}
mkdir -p models notebooks

# Crear archivo main
touch app/main.py
touch app/__init__.py
```

**app/main.py básico:**

```python
from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware

app = FastAPI(
    title="ChurnInsight ML Service",
    description="Servicio de predicción de churn",
    version="1.0.0"
)

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

@app.get("/")
async def root():
    return {"message": "ChurnInsight ML Service"}

@app.get("/health")
async def health():
    return {"status": "healthy"}

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)
```

### 6. Setup de Notebooks

```bash
cd notebooks

# Instalar Jupyter
pip install jupyter jupyterlab ipykernel matplotlib seaborn plotly

# Registrar kernel
python -m ipykernel install --user --name=churninsight

# Iniciar Jupyter Lab
jupyter lab
```

**Crear notebooks base:**

1. **01_EDA.ipynb**: Análisis exploratorio
2. **02_Feature_Engineering.ipynb**: Ingeniería de features
3. **03_Modeling.ipynb**: Entrenamiento de modelos
4. **04_Explainability.ipynb**: SHAP y explicabilidad

### 7. Docker Compose para Desarrollo

```yaml
# docker-compose.dev.yml
version: '3.8'

services:
  postgres:
    image: postgres:15-alpine
    environment:
      POSTGRES_DB: churninsight
      POSTGRES_USER: churn_user
      POSTGRES_PASSWORD: changeme
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data

  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"

volumes:
  postgres_data:
```

**Iniciar servicios:**

```bash
docker-compose -f docker-compose.dev.yml up -d
```

---

## 📊 Dataset Recomendados

### Opción 1: Telco Customer Churn (Kaggle)

```bash
# Descargar desde: https://www.kaggle.com/blastchar/telco-customer-churn
# O usar kaggle CLI:
pip install kaggle

# Configurar API key de Kaggle en ~/.kaggle/kaggle.json
kaggle datasets download -d blastchar/telco-customer-churn
unzip telco-customer-churn.zip -d notebooks/data/
```

**Características del dataset:**
- 7043 clientes
- 21 columnas
- Target: Churn (Yes/No)
- Features: tenure, MonthlyCharges, TotalCharges, Contract, etc.

### Opción 2: Generar Dataset Sintético

```python
# notebooks/generate_synthetic_data.py
import pandas as pd
import numpy as np

np.random.seed(42)

n_customers = 5000

data = {
    'customer_id': range(1, n_customers + 1),
    'tenure_months': np.random.randint(1, 72, n_customers),
    'monthly_usage': np.random.uniform(0, 100, n_customers),
    'payment_delays': np.random.poisson(0.5, n_customers),
    'plan_type': np.random.choice(['Basic', 'Standard', 'Premium'], n_customers),
    'contract_type': np.random.choice(['Monthly', 'Yearly', 'Biannual'], n_customers),
    'support_tickets': np.random.poisson(1, n_customers),
    'total_spend': np.random.uniform(100, 5000, n_customers),
}

# Generar churn basado en reglas lógicas
churn_prob = (
    0.1 +
    (data['payment_delays'] > 2) * 0.3 +
    (data['tenure_months'] < 6) * 0.2 +
    (data['support_tickets'] > 3) * 0.15 +
    (data['monthly_usage'] < 10) * 0.25
)

data['churn'] = (np.random.random(n_customers) < churn_prob).astype(int)

df = pd.DataFrame(data)
df.to_csv('notebooks/data/churn_data.csv', index=False)

print(f"Dataset generado: {len(df)} clientes")
print(f"Tasa de churn: {df['churn'].mean():.2%}")
```

---

## 🎨 Diseño UI/UX

### Paleta de Colores Sugerida

```css
/* colors.css */
:root {
  /* Primary - Azul profesional */
  --primary: #2563eb;
  --primary-dark: #1e40af;
  --primary-light: #3b82f6;
  
  /* Success - Verde */
  --success: #10b981;
  --success-dark: #059669;
  
  /* Warning - Amarillo */
  --warning: #f59e0b;
  --warning-dark: #d97706;
  
  /* Danger - Rojo */
  --danger: #ef4444;
  --danger-dark: #dc2626;
  
  /* Neutral */
  --gray-50: #f9fafb;
  --gray-100: #f3f4f6;
  --gray-200: #e5e7eb;
  --gray-800: #1f2937;
  --gray-900: #111827;
}
```

### Wireframes de Referencia

**Dashboard Principal:**
```
┌─────────────────────────────────────────────────────────┐
│  ChurnInsight                           [Profile] [⚙️]  │
├─────────────────────────────────────────────────────────┤
│ [Dashboard] [Predict] [History] [Customers] [Analytics] │
├─────────────────────────────────────────────────────────┤
│                                                           │
│  📊 Overview                                             │
│  ┌────────────┐ ┌────────────┐ ┌────────────┐          │
│  │ 1,234      │ │ 23.5%      │ │ 145        │          │
│  │ Total      │ │ Churn Rate │ │ High Risk  │          │
│  │ Customers  │ │            │ │ Customers  │          │
│  └────────────┘ └────────────┘ └────────────┘          │
│                                                           │
│  📈 Churn Trend                                          │
│  ┌─────────────────────────────────────────────────┐   │
│  │          [Line Chart]                            │   │
│  │                                                   │   │
│  └─────────────────────────────────────────────────┘   │
│                                                           │
│  ⚠️ High Risk Customers                                  │
│  ┌─────────────────────────────────────────────────┐   │
│  │ Name        | Probability | Last Prediction     │   │
│  │─────────────────────────────────────────────────│   │
│  │ John Doe    | 87%         | 2 days ago         │   │
│  │ Jane Smith  | 82%         | 1 day ago          │   │
│  └─────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────┘
```

---

## 🧪 Testing

### Backend Tests

```java
// PredictionControllerTest.java
@SpringBootTest
@AutoConfigureMockMvc
class PredictionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ChurnPredictionService predictionService;

    @Test
    void testPredictSingle() throws Exception {
        PredictionRequestDTO request = new PredictionRequestDTO();
        request.setTenureMonths(12);
        request.setPaymentDelays(2);
        // ... más campos

        PredictionResponseDTO response = new PredictionResponseDTO();
        response.setPrediction("churn");
        response.setProbability(0.76);

        when(predictionService.predictChurn(any())).thenReturn(response);

        mockMvc.perform(post("/api/predictions/single")
                .contentType(MediaType.APPLICATION_JSON)
                .content(asJsonString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.prediction").value("churn"))
                .andExpect(jsonPath("$.probability").value(0.76));
    }
}
```

### Frontend Tests

```typescript
// components/__tests__/PredictionForm.test.tsx
import { render, screen, fireEvent } from '@testing-library/react';
import PredictionForm from '../PredictionForm';

describe('PredictionForm', () => {
  it('renders form fields', () => {
    render(<PredictionForm />);
    
    expect(screen.getByLabelText(/tenure months/i)).toBeInTheDocument();
    expect(screen.getByLabelText(/payment delays/i)).toBeInTheDocument();
  });

  it('validates required fields', async () => {
    render(<PredictionForm />);
    
    const submitButton = screen.getByRole('button', { name: /predict/i });
    fireEvent.click(submitButton);
    
    expect(await screen.findByText(/required/i)).toBeInTheDocument();
  });
});
```

### ML Service Tests

```python
# tests/test_predictor.py
import pytest
from app.models.predictor import ChurnPredictor

@pytest.fixture
def predictor():
    pred = ChurnPredictor()
    pred.load_model()
    return pred

def test_predict_single(predictor):
    data = {
        'tenure_months': 12,
        'payment_delays': 2,
        'monthly_usage': 45.5,
        'plan_type': 'Premium'
    }
    
    result = predictor.predict(data)
    
    assert 'prediction' in result
    assert result['prediction'] in ['churn', 'no_churn']
    assert 0 <= result['probability'] <= 1
    assert len(result['top_features']) == 3
```

---

## 📚 Recursos Útiles

### Tutoriales
- [Spring Boot REST API](https://spring.io/guides/tutorials/rest/)
- [Next.js 14 Tutorial](https://nextjs.org/learn)
- [FastAPI Documentation](https://fastapi.tiangolo.com/)
- [SHAP Documentation](https://shap.readthedocs.io/)

### Ejemplos de Código
- [Spring Boot + PostgreSQL](https://github.com/spring-guides/gs-accessing-data-jpa)
- [Next.js Dashboard](https://vercel.com/templates/next.js/admin-dashboard-template)
- [FastAPI ML Service](https://github.com/tiangolo/fastapi/tree/master/examples)

### Herramientas
- [Postman](https://www.postman.com/) - API testing
- [DBeaver](https://dbeaver.io/) - Database management
- [Figma](https://www.figma.com/) - UI design

---

## ✅ Checklist del Primer Día

- [ ] Repositorio Git creado y estructura definida
- [ ] Backend Spring Boot inicializado
- [ ] Frontend Next.js creado con Shadcn/ui
- [ ] ML Service con FastAPI básico
- [ ] PostgreSQL y Redis corriendo (Docker)
- [ ] Notebooks creados
- [ ] Dataset descargado/generado
- [ ] README principal del proyecto
- [ ] Primer commit y push

---

## 🤝 Workflow de Colaboración

### Branching Strategy

```
main (producción)
  └── develop (desarrollo)
       ├── feature/backend-api
       ├── feature/frontend-dashboard
       ├── feature/ml-model
       └── feature/analytics-dashboard
```

### Flujo de Trabajo

1. Crear rama desde `develop`:
   ```bash
   git checkout develop
   git pull origin develop
   git checkout -b feature/nombre-feature
   ```

2. Hacer cambios y commits:
   ```bash
   git add .
   git commit -m "feat: descripción clara del cambio"
   ```

3. Push y crear Pull Request:
   ```bash
   git push origin feature/nombre-feature
   ```

4. Code review y merge a `develop`

5. Al final del sprint, merge `develop` → `main`

### Convenciones de Commits

```
feat: nueva funcionalidad
fix: corrección de bug
docs: cambios en documentación
style: formateo, sin cambios de código
refactor: refactorización de código
test: agregar tests
chore: tareas de mantenimiento
```

---

¡Con esta guía deberías estar listo para empezar a construir ChurnInsight! 🚀

**Siguiente paso**: Revisar el [PLAN_DESARROLLO.md](PLAN_DESARROLLO_CHURNINSIGHT.md) para conocer los sprints detallados.
