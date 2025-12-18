# 🎯 ChurnInsight - Predicción Inteligente de Customer Churn

<div align="center">

![Status Badge](https://img.shields.io/badge/Status-🚀%20En%20Desarrollo-blue?style=for-the-badge)
![Hackathon Badge](https://img.shields.io/badge/Alura%20Hackathon-Diciembre%202025-purple?style=for-the-badge)
![Deadline Badge](https://img.shields.io/badge/Deadline-26%20Enero%202026-red?style=for-the-badge)
![Team Badge](https://img.shields.io/badge/Team-H12--25--L--Equipo--49-green?style=for-the-badge)

**Una solución inteligente que no solo predice quién va a marcharse, sino que te explica por qué** 🧠

[🌐 Demo](#demo-del-proyecto) • [📖 Documentación](#documentación) • [🚀 Inicio Rápido](#inicio-rápido) • [🏗️ Arquitectura](#arquitectura) • [👥 Equipo](#equipo)

</div>

---

## 💡 ¿Qué es ChurnInsight?

**ChurnInsight** es una plataforma de predicción de customer churn que combina inteligencia artificial, backend robusto y una interfaz moderna. Fue diseñada para ayudar a empresas a:

✅ **Identificar** clientes en riesgo de cancelación  
✅ **Entender** las razones detrás de cada predicción (explicabilidad con SHAP)  
✅ **Actuar** basado en datos precisos y confiables  
✅ **Optimizar** estrategias de retención y calcular ROI  

> **En esencia:** Convertir datos en decisiones inteligentes para retener clientes

---

## 🎨 Características Principales

### 🧠 Inteligencia Artificial Explicable
- **Modelo XGBoost** con 85%+ de precisión
- **Explicabilidad SHAP**: Entiende por qué el modelo hace cada predicción
- **Top 3 factores**: Las razones principales de cancelación del cliente

### 📊 Dashboard Analítico
- **Predicción en tiempo real**: Obtén resultados instantáneamente
- **Carga masiva**: Analiza miles de clientes en minutos
- **Histórico completo**: Rastrea todas las predicciones realizadas
- **Visualizaciones interactivas**: Comprende los datos de un vistazo

### 💼 Enfoque en Valor de Negocio
- **ROI Calculator**: Calcula el impacto financiero de tus estrategias
- **Segmentación**: Agrupa clientes por riesgo de churn
- **Métricas empresariales**: Lenguaje que los ejecutivos entienden

### 🎨 Experiencia de Usuario Premium
- **Interfaz moderna** con Next.js 14
- **Responsive design**: Funciona perfectamente en móvil, tablet y escritorio
- **Animaciones suaves**: Diseño profesional y pulido
- **Dark mode**: Cuida tus ojos en cualquier momento

---

## 🏗️ Arquitectura Técnica

### 📐 Vista General

```
┌─────────────────────────────────────────────────────────────┐
│                    CHURNINSIGHT SYSTEM                       │
├─────────────────────────────────────────────────────────────┤
│                                                               │
│  ┌──────────────┐    ┌──────────────┐    ┌──────────────┐  │
│  │   Frontend   │◄──►│   Backend    │◄──►│  ML Service  │  │
│  │   Next.js    │    │ Spring Boot  │    │  FastAPI     │  │
│  │   + Shadcn   │    │   + Redis    │    │  + XGBoost   │  │
│  └──────────────┘    └──────────────┘    └──────────────┘  │
│         │                    │                    │          │
│         └─────────────────┬──┴─────────────────┘           │
│                           ▼                                  │
│                ┌──────────────────────┐                     │
│                │    PostgreSQL        │                     │
│                │   + Redis Cache      │                     │
│                └──────────────────────┘                     │
└─────────────────────────────────────────────────────────────┘
```

### 🛠️ Stack Tecnológico

| Capa | Tecnología | Razón |
|------|-----------|-------|
| **Frontend** | Next.js 14 + Shadcn/ui | Moderno, responsive, excelente UX |
| **Backend** | Spring Boot 3 + Java 17 | Robusto, empresarial, escalable |
| **ML Service** | FastAPI + XGBoost | Rápido, Python nativo, preciso |
| **Base de Datos** | PostgreSQL 15 | Confiable, potente, open source |
| **Cache** | Redis | Performance, reduce latencia |
| **Analytics** | Streamlit | Dashboards interactivos rápidos |
| **Deploy** | Docker + OCI Free Tier | Containerizado, gratuito, escalable |

---

## 🚀 Inicio Rápido

### Requisitos Previos

```bash
# Backend
✓ Java 17+ 
✓ Maven 3.8+

# ML Service
✓ Python 3.10+
✓ pip

# Frontend
✓ Node.js 18+
✓ npm o yarn

# Base de Datos
✓ PostgreSQL 15+
✓ Redis (opcional)
```

### Instalación en 5 minutos

#### 1️⃣ **Clonar el Repositorio**
```bash
git clone https://github.com/H12-25-L-Equipo-49/churninsight.git
cd churninsight
```

#### 2️⃣ **Backend (Spring Boot)**
```bash
cd backend

# Instalar dependencias
mvn clean install

# Ejecutar en desarrollo
mvn spring-boot:run
```
📍 API disponible en: **http://localhost:8080/api**  
📖 Documentación Swagger: **http://localhost:8080/api/swagger-ui.html**

#### 3️⃣ **ML Service (FastAPI)**
```bash
cd ml-service

# Crear entorno virtual
python -m venv venv
source venv/bin/activate  # En Windows: venv\Scripts\activate

# Instalar dependencias
pip install -r requirements.txt

# Ejecutar servicio
uvicorn app.main:app --reload
```
📍 API disponible en: **http://localhost:8000**  
📖 Documentación: **http://localhost:8000/docs**

#### 4️⃣ **Frontend (Next.js)**
```bash
cd frontend

# Instalar dependencias
npm install

# Ejecutar en desarrollo
npm run dev
```
🎨 Aplicación disponible en: **http://localhost:3000**

#### 5️⃣ **Base de Datos**
```bash
# PostgreSQL (asegúrate de tener el servicio corriendo)
createdb churninsight

# Las tablas se crearán automáticamente al ejecutar Backend
```

### 🐳 Opción: Docker Compose (Todo en uno)
```bash
# Próximamente: docker-compose.yml incluido
docker-compose up -d

# Acceder a:
# Frontend: http://localhost:3000
# Backend: http://localhost:8080/api
# ML Service: http://localhost:8000
# PostgreSQL: localhost:5432
```

---

## 📚 Documentación Completa

Dentro de la carpeta `/docs` encontrarás:

| Documento | Descripción |
|-----------|-------------|
| [🎯 RESUMEN_EJECUTIVO.md](docs/RESUMEN_EJECUTIVO.md) | Visión general y objetivos del proyecto |
| [🏗️ ARQUITECTURA_TECNICA.md](docs/ARQUITECTURA_TECNICA.md) | Diseño técnico detallado y decisiones arquitectónicas |
| [📊 PLAN_DESARROLLO_CHURNINSIGHT.md](docs/PLAN_DESARROLLO_CHURNINSIGHT.md) | Roadmap de 5 semanas y sprints |
| [🎯 ESTRATEGIAS_GANADORAS.md](docs/ESTRATEGIAS_GANADORAS.md) | Diferenciadores y estrategia de negocio |
| [🚀 GUIA_INICIO_RAPIDO.md](docs/GUIA_INICIO_RAPIDO.md) | Guía paso a paso para desarrolladores |

---

## 📅 Cronograma del Hackathon

```
Semana 1 (17-22 Dic)    │ 🔧 Setup & Bases sólidas
Semana 2 (23-29 Dic)    │ 🧠 Modelo ML + API predicción  
Semana 3 (30 Dic-5 Ene) │ ⚙️ Backend REST completo
Semana 4 (6-12 Ene)     │ 🎨 Frontend 100% funcional
Semana 5 (13-26 Ene)    │ 🚀 Pulido, Deploy & Presentación
```

---

## 🔌 Endpoints Principales de la API

### Backend (Spring Boot)

```bash
# 👥 Clientes
GET    /api/customers              # Listar todos
GET    /api/customers/{id}         # Obtener uno
POST   /api/customers              # Crear nuevo
PUT    /api/customers/{id}         # Actualizar
DELETE /api/customers/{id}         # Eliminar

# 🧠 Predicciones
POST   /api/predictions            # Predecir un cliente
POST   /api/predictions/batch      # Predicción masiva
GET    /api/predictions/{id}       # Ver resultado
GET    /api/predictions/history    # Histórico

# 📊 Estadísticas
GET    /api/stats/overview         # Resumen general
GET    /api/stats/churn-rate       # Tasa de churn
GET    /api/stats/by-segment       # Por segmento
```

### ML Service (FastAPI)

```bash
# 🏥 Health Check
GET    /health                     # Verificar servicio

# 🧠 Predicciones
POST   /api/predict                # Una predicción
POST   /api/predict-batch          # Múltiples predicciones
GET    /api/model-info             # Información del modelo
GET    /api/feature-importance     # Importancia de features
```

---

## 📊 Estructura del Proyecto

```
churninsight/
├── 📂 backend/                      # Spring Boot API
│   ├── src/main/java/...
│   ├── pom.xml                     # Dependencias Maven
│   ├── README.md                   # Guía backend
│   └── Dockerfile
│
├── 📂 ml-service/                   # FastAPI ML
│   ├── app/
│   │   ├── main.py                 # API principal
│   │   ├── models.py               # Pydantic models
│   │   ├── predictor.py            # Lógica ML
│   │   └── preprocessing.py        # Preprocesamiento
│   ├── requirements.txt            # Dependencias Python
│   ├── README.md                   # Guía ML
│   └── Dockerfile
│
├── 📂 frontend/                     # Next.js UI
│   ├── src/
│   │   ├── app/                    # App Router
│   │   ├── components/             # Componentes React
│   │   └── services/               # API client
│   ├── package.json
│   ├── README.md                   # Guía frontend
│   └── Dockerfile
│
├── 📂 dataset/                      # Datos
│   └── archive/
│       └── WA_Fn-UseC_-Telco-Customer-Churn.csv
│
├── 📂 docs/                         # Documentación
│   ├── ARQUITECTURA_TECNICA.md
│   ├── PLAN_DESARROLLO_CHURNINSIGHT.md
│   ├── RESUMEN_EJECUTIVO.md
│   └── ... (más)
│
├── README.md                        # Este archivo
└── docker-compose.yml               # Orquestación (próximamente)
```

---

## 🧪 Testing

```bash
# Backend - JUnit 5 + MockMVC
cd backend
mvn test

# ML Service - Pytest
cd ml-service
pytest

# Frontend - Jest + React Testing Library
cd frontend
npm test
```

---

## 🚀 Deployment

### OCI Free Tier (Nuestro Destino)

```bash
# 1. Crear contenedores
docker build -t churninsight-backend:latest ./backend
docker build -t churninsight-ml:latest ./ml-service
docker build -t churninsight-frontend:latest ./frontend

# 2. Push a OCI Registry
docker tag churninsight-backend:latest ocir.io/[namespace]/churninsight-backend:latest
docker push ocir.io/[namespace]/churninsight-backend:latest

# 3. Deployas en OCI Compute o Container Instances
# (Configuración detallada en docs/DEPLOYMENT.md)
```

---

## 🎯 Diferenciales Principales

### 1️⃣ **Explicabilidad SHAP** 🧠
No solo predecimos, explicamos. Cada predicción incluye:
- Probabilidad de churn
- Top 3 factores influyentes
- Visualización clara del impacto

### 2️⃣ **ROI Calculator** 💰
Traduce predicciones a dinero:
- Costo de adquisición vs. retención
- Simulador de impacto financiero
- Métricas empresariales reales

### 3️⃣ **Carga Masiva** 📊
- Sube CSV con miles de clientes
- Procesa en minutos
- Exporta resultados

### 4️⃣ **UX Profesional** 🎨
- Diseño moderno y limpio
- Responsive en todos los dispositivos
- Dark mode incluido

---

## 🤝 Guía de Contribución

### Para Desarrolladores del Equipo

1. **Crear rama feature**
   ```bash
   git checkout -b feature/nombre-del-feature
   ```

2. **Hacer cambios y commit**
   ```bash
   git add .
   git commit -m "feat: descripción clara del cambio"
   ```

3. **Push y Pull Request**
   ```bash
   git push origin feature/nombre-del-feature
   ```

4. **Esperar review** ✅

### Estándares de Código

- **Java**: Google Java Style Guide + Lombok
- **Python**: PEP 8 + Black formatter
- **TypeScript**: ESLint + Prettier

---

## 🐛 Troubleshooting

### ❌ Error de conexión a Base de Datos
```bash
# Verificar que PostgreSQL está corriendo
psql --version

# Si no está instalado:
# Windows: https://www.postgresql.org/download/windows/
# Mac: brew install postgresql
# Linux: sudo apt-get install postgresql
```

### ❌ Puerto 8080 ya en uso (Backend)
```bash
# Cambiar puerto en application.yml
server.port: 8081
```

### ❌ Puerto 8000 ya en uso (ML Service)
```bash
uvicorn app.main:app --port 8001
```

### ❌ Error de módulos Python no encontrados
```bash
# Recrear entorno virtual
rm -rf venv
python -m venv venv
source venv/bin/activate
pip install -r requirements.txt
```

---

## 📞 Soporte y Contacto

- 📧 **Email del Equipo**: [crear email compartido]
- 💬 **Discord/Slack**: [canal del equipo]
- 📝 **Issues**: Abre un issue en GitHub para bugs o sugerencias
- 📚 **Wiki**: Consulta nuestra [Wiki interna](../../wiki) para más detalles

---

## 📄 Licencia

Este proyecto es parte del **Hackathon Alura 2025** y está bajo licencia MIT.

```
MIT License - Copyright (c) 2025 Equipo H12-25-L-Equipo-49
```

---

## ✨ Créditos

**Equipo H12-25-L-Equipo-49**

- 👨‍💻 Desarrolladores Backend
- 🤖 Data Scientists / ML Engineers
- 🎨 Frontend Engineers
- 📊 Product & Analytics

---

<div align="center">

### 🚀 Próximamente en GitHub
Síguenos para ver el progreso en tiempo real

![GitHub followers](https://img.shields.io/github/followers/H12-25-L-Equipo-49?style=social)

**Construyendo el futuro de la retención de clientes** 💡

</div>
