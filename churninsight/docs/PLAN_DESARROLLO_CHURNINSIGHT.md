# 📊 Plan de Desarrollo - ChurnInsight
## Hackathon de Predicción de Churn (17 Dic 2025 - 26 Ene 2026)

---

## 🎯 Visión General del Proyecto

**Objetivo**: Crear una solución end-to-end de predicción de churn que destaque por su:
- ✅ Arquitectura profesional y escalable
- ✅ Experiencia de usuario excepcional
- ✅ Análisis de datos robusto y visualizaciones impactantes
- ✅ Integración completa entre componentes
- ✅ Documentación ejemplar

---

## 🏗️ Arquitectura Propuesta

```
┌─────────────────────────────────────────────────────────────┐
│                     CHURNINSIGHT SYSTEM                      │
├─────────────────────────────────────────────────────────────┤
│                                                               │
│  ┌──────────────┐    ┌──────────────┐    ┌──────────────┐  │
│  │   Frontend   │◄──►│   Backend    │◄──►│  ML Service  │  │
│  │   Next.js    │    │ Spring Boot  │    │  FastAPI     │  │
│  │   + Shadcn   │    │   + Redis    │    │  + Model     │  │
│  └──────────────┘    └──────────────┘    └──────────────┘  │
│         │                    │                    │          │
│         │                    ▼                    │          │
│         │            ┌──────────────┐             │          │
│         │            │  PostgreSQL  │             │          │
│         │            │   Database   │             │          │
│         │            └──────────────┘             │          │
│         │                                         │          │
│         └─────────────────┬─────────────────────┘          │
│                           ▼                                  │
│                  ┌──────────────────┐                       │
│                  │  Analytics       │                       │
│                  │  Dashboard       │                       │
│                  │  (Streamlit)     │                       │
│                  └──────────────────┘                       │
└─────────────────────────────────────────────────────────────┘
```

### Stack Tecnológico Completo

#### 🎨 Frontend (Next.js)
- **Framework**: Next.js 14+ (App Router)
- **UI**: Shadcn/ui + Tailwind CSS
- **Gráficos**: Recharts / Chart.js
- **Estado**: React Query + Zustand
- **Formularios**: React Hook Form + Zod

#### ⚙️ Backend (Spring Boot)
- **Framework**: Spring Boot 3.2+
- **Base de datos**: PostgreSQL (producción) / H2 (desarrollo)
- **Cache**: Redis (opcional pero recomendado)
- **Documentación**: OpenAPI/Swagger
- **Testing**: JUnit 5 + MockMVC

#### 🧠 ML Service (Python)
- **Framework API**: FastAPI
- **ML**: Scikit-learn, XGBoost (para modelo avanzado)
- **Análisis**: Pandas, NumPy
- **Visualización**: Matplotlib, Seaborn, Plotly
- **Explicabilidad**: SHAP (para explicar predicciones)
- **Serialización**: Joblib + ONNX (opcional)

#### 📊 Analytics Dashboard
- **Framework**: Streamlit (dashboard interactivo)
- **Integración**: Consume API del backend

#### 🐳 DevOps
- **Containerización**: Docker + Docker Compose
- **CI/CD**: GitHub Actions (opcional)
- **Deployment**: OCI Free Tier (cuidar recursos)

---

## 📅 Plan de Sprints (5 Semanas)

### 🗓️ Sprint 0: Setup & Planning (17-22 Dic 2025)
**Objetivo**: Establecer fundamentos y arquitectura

#### Tareas Data Science:
- [ ] Investigar y seleccionar dataset de churn
  - Opción 1: Dataset de Telco Customer Churn (Kaggle)
  - Opción 2: Generar dataset sintético realista
  - Opción 3: Combinar datasets públicos
- [ ] Setup ambiente Python (requirements.txt)
- [ ] Crear notebook inicial de exploración
- [ ] Definir features clave para el modelo

#### Tareas Backend:
- [ ] Crear proyecto Spring Boot con estructura limpia
- [ ] Configurar PostgreSQL (local + OCI)
- [ ] Definir entidades JPA (Customer, Prediction, etc.)
- [ ] Setup de Swagger/OpenAPI
- [ ] Crear contratos de API (DTOs)

#### Tareas Frontend:
- [ ] Crear proyecto Next.js con TypeScript
- [ ] Configurar Shadcn/ui + Tailwind
- [ ] Diseñar wireframes de las pantallas principales
- [ ] Setup de cliente API (axios/fetch)

#### Tareas Comunes:
- [ ] Definir contrato JSON entre servicios
- [ ] Crear repositorio Git con estructura de monorepo
- [ ] Docker Compose inicial
- [ ] README principal del proyecto

**Entregable**: Arquitectura documentada + ambientes funcionando

---

### 🗓️ Sprint 1: Core ML Model (23-29 Dic 2025)
**Objetivo**: Modelo de ML funcional y optimizado

#### Tareas Data Science (PRIORITARIAS):
- [ ] **EDA Completo** (Notebook 01_EDA.ipynb):
  - Análisis descriptivo de variables
  - Visualizaciones de distribuciones
  - Análisis de correlaciones
  - Identificación de outliers
  - Balance de clases (churn vs no-churn)
  
- [ ] **Feature Engineering** (Notebook 02_Feature_Engineering.ipynb):
  - Crear features temporales (tenure_months, days_since_last_interaction)
  - Features de comportamiento (usage_ratio, payment_delays_ratio)
  - Features de engagement (login_frequency, support_tickets)
  - One-hot encoding de variables categóricas
  - Normalización/escalado de features

- [ ] **Modelado y Evaluación** (Notebook 03_Modeling.ipynb):
  - Split train/test estratificado (80/20)
  - Entrenar modelos base:
    - Logistic Regression (baseline)
    - Random Forest
    - XGBoost (modelo principal)
  - Validación cruzada (5-fold)
  - Tuning de hiperparámetros (GridSearchCV)
  - Métricas completas:
    - Accuracy, Precision, Recall, F1-Score
    - ROC-AUC, Precision-Recall Curve
    - Matriz de confusión
  - Análisis de feature importance

- [ ] **Explicabilidad** (Notebook 04_Explainability.ipynb):
  - Integrar SHAP values
  - Generar gráficos de importancia global
  - Ejemplos de explicaciones locales
  
- [ ] **Exportar Modelo**:
  - Serializar mejor modelo (model.joblib)
  - Guardar pipeline completo (preprocessor + model)
  - Crear archivo de metadatos (features, versión, métricas)

- [ ] **Crear FastAPI Service**:
  - Endpoint `/predict` (predicción individual)
  - Endpoint `/batch-predict` (predicciones masivas)
  - Endpoint `/model-info` (metadata del modelo)
  - Manejo de errores y validaciones

**Entregable**: Modelo entrenado + API ML funcional + 4 notebooks documentados

---

### 🗓️ Sprint 2: Backend API (30 Dic - 5 Ene 2026)
**Objetivo**: API REST completa y robusta

#### Tareas Backend:

**Capa de Datos**:
- [ ] Crear entidades:
  ```java
  - Customer (datos del cliente)
  - Prediction (historial de predicciones)
  - ModelMetrics (métricas del modelo)
  ```
- [ ] Repositories JPA
- [ ] Migrations con Flyway/Liquibase

**Capa de Servicio**:
- [ ] `ChurnPredictionService`: integración con ML API
- [ ] `CustomerService`: CRUD de clientes
- [ ] `StatisticsService`: cálculo de métricas agregadas
- [ ] Cache con Redis (predicciones frecuentes)

**Capa de Controladores**:
- [ ] `PredictionController`:
  - `POST /api/predictions/single` - predicción individual
  - `POST /api/predictions/batch` - predicciones en lote (CSV)
  - `GET /api/predictions/history/{customerId}`
  - `GET /api/predictions/{id}`
  
- [ ] `CustomerController`:
  - `GET /api/customers` - listar con paginación
  - `GET /api/customers/{id}`
  - `POST /api/customers`
  - `PUT /api/customers/{id}`
  
- [ ] `StatsController`:
  - `GET /api/stats/overview` - estadísticas generales
  - `GET /api/stats/churn-rate` - tasa de churn
  - `GET /api/stats/top-risk-customers` - clientes en riesgo

**Seguridad y Validación**:
- [ ] Validación de DTOs con Bean Validation
- [ ] Manejo global de excepciones
- [ ] API Key simple (header-based)
- [ ] Rate limiting (Bucket4j)

**Testing**:
- [ ] Tests unitarios de servicios
- [ ] Tests de integración de controladores
- [ ] Tests del cliente HTTP al ML service
- [ ] Coverage >75%

**Documentación**:
- [ ] Swagger UI completo
- [ ] Ejemplos de requests/responses
- [ ] Postman Collection

**Entregable**: API REST documentada y testeada

---

### 🗓️ Sprint 3: Frontend & UX (6-12 Ene 2026)
**Objetivo**: Interfaz profesional y atractiva

#### Estructura de Páginas:

**1. Landing Page** (`/`)
- Hero section con propuesta de valor
- Características principales
- Call-to-action

**2. Dashboard** (`/dashboard`)
- Overview de métricas clave:
  - Total clientes evaluados
  - Tasa de churn actual
  - Clientes en riesgo alto
- Gráficos:
  - Evolución temporal del churn
  - Distribución de probabilidades
  - Top factores de riesgo

**3. Predicción Individual** (`/predict`)
- Formulario elegante con validación
- Campos organizados en secciones
- Resultado inmediato con:
  - Predicción (churn/no-churn)
  - Probabilidad numérica
  - Gauge/indicador visual
  - Top 3 factores influyentes (SHAP)
  - Recomendaciones de retención

**4. Predicción por Lote** (`/batch-predict`)
- Upload de archivo CSV
- Vista previa de datos
- Procesamiento con loading
- Tabla de resultados exportable
- Visualización de distribución

**5. Histórico** (`/history`)
- Tabla con todas las predicciones
- Filtros (fecha, riesgo, cliente)
- Ordenamiento
- Paginación
- Export a CSV/Excel

**6. Clientes** (`/customers`)
- Lista de clientes
- Búsqueda y filtros
- Detalle de cliente con historial
- Posibilidad de editar datos

**7. Analytics** (`/analytics`)
- Dashboards avanzados
- Segmentación de clientes
- Análisis de cohortes
- Comparativas temporales

#### Tareas Frontend:
- [ ] Implementar layout principal con navegación
- [ ] Crear componentes reutilizables:
  - Card, Button, Input, Select (Shadcn)
  - PredictionResult (resultado visual)
  - ChurnGauge (indicador probabilidad)
  - StatsCard (métrica con icono)
  - ChartWrapper (gráficos reutilizables)
  
- [ ] Integrar React Query para fetching
- [ ] Implementar manejo de estados de carga/error
- [ ] Diseño responsive (mobile-first)
- [ ] Animaciones sutiles (Framer Motion)
- [ ] Dark mode (opcional pero impresionante)

#### Tareas de Integración:
- [ ] Cliente API con TypeScript types
- [ ] Manejo de errores centralizado
- [ ] Toast notifications (Sonner)
- [ ] Validación de formularios (Zod)

**Entregable**: Frontend completo y conectado

---

### 🗓️ Sprint 4: Dashboard Analytics & Polish (13-19 Ene 2026)
**Objetivo**: Dashboard de analytics y mejoras

#### Analytics Dashboard (Streamlit):
- [ ] Setup proyecto Streamlit
- [ ] Conexión a API del backend
- [ ] Visualizaciones interactivas:
  - Mapa de calor de correlaciones
  - Distribución de features por segmento
  - Análisis de survival (tiempo hasta churn)
  - Simulador de impacto de retención
  - Feature importance interactivo
  
- [ ] Filtros dinámicos por fecha/segmento
- [ ] Métricas de negocio:
  - Customer Lifetime Value (CLV)
  - ROI de retención
  - Impacto financiero del churn

#### Mejoras y Polish:
- [ ] **UX/UI Refinement**:
  - Ajustes de diseño según feedback
  - Mejorar mensajes de error
  - Loading states pulidos
  - Micro-interacciones
  
- [ ] **Performance**:
  - Optimizar queries del backend
  - Lazy loading de componentes
  - Caching efectivo
  - Optimización de imágenes (Next.js Image)
  
- [ ] **Accesibilidad**:
  - ARIA labels
  - Navegación por teclado
  - Contraste de colores

- [ ] **Testing E2E**:
  - Playwright/Cypress tests críticos
  - Flujo completo de predicción

**Entregable**: Dashboard analytics + sistema pulido

---

### 🗓️ Sprint 5: Deployment & Presentation (20-26 Ene 2026)
**Objetivo**: Deploy, documentación final y presentación

#### Deployment en OCI Free Tier:

**Estrategia de recursos (importante para Free Tier)**:
- [ ] Usar instancias ARM (Always Free):
  - 4 cores, 24GB RAM (dividir entre servicios)
  - Frontend: 2GB RAM
  - Backend: 8GB RAM
  - ML Service: 6GB RAM
  - PostgreSQL: 4GB RAM
  - Redis: 2GB RAM
  - Streamlit: 2GB RAM

- [ ] Optimizaciones para OCI:
  - Build optimizado de Next.js
  - Java con memoria limitada (-Xmx)
  - Modelo ML ligero (cuantización si es necesario)
  - PostgreSQL con configuración optimizada

#### Tareas de Deployment:
- [ ] **Docker Compose Production**:
  - Todos los servicios con health checks
  - Restart policies
  - Volúmenes para persistencia
  - Redes internas
  
- [ ] **CI/CD con GitHub Actions**:
  - Build y tests automáticos
  - Deploy automático a OCI
  - Versionado semántico

- [ ] **Configuración OCI**:
  - Setup de instancia
  - Configuración de firewall
  - SSL con Let's Encrypt
  - Dominio custom (opcional: freenom.com)
  - Monitoreo básico

- [ ] **Backup y Recovery**:
  - Backup automático de BD
  - Script de restauración

#### Documentación Final:

- [ ] **README Principal** (impresionante):
  - Banner/logo del proyecto
  - Badges (build status, coverage, etc.)
  - Demo GIF/video
  - Arquitectura visual
  - Quick start
  - Features destacadas
  - Tech stack detallado
  
- [ ] **Documentación Técnica**:
  - `/docs/ARCHITECTURE.md` - arquitectura detallada
  - `/docs/API.md` - documentación de API
  - `/docs/DEPLOYMENT.md` - guía de deploy
  - `/docs/DEVELOPMENT.md` - guía de desarrollo
  - `/docs/ML_MODEL.md` - documentación del modelo
  
- [ ] **Guías de Usuario**:
  - Video tutorial (2-3 min)
  - Screenshots de funcionalidades
  - Casos de uso
  
- [ ] **Dataset Documentation**:
  - Diccionario de datos
  - Fuente y licencia
  - Estadísticas descriptivas

#### Material de Presentación:

- [ ] **Slides de Presentación** (10-15 slides):
  1. Portada con branding
  2. Problema de negocio
  3. Solución propuesta
  4. Arquitectura del sistema
  5. Demo del modelo ML (métricas)
  6. Demo del frontend (screenshots)
  7. Características destacadas
  8. Impacto de negocio
  9. Escalabilidad y futuro
  10. Equipo y agradecimientos

- [ ] **Video Demo** (3-5 min):
  - Introducción al problema
  - Walkthrough de la aplicación
  - Predicción en vivo
  - Dashboard analytics
  - Conclusión

- [ ] **Pitch Deck** (para jueces/empleadores):
  - Problema → Solución → Impacto
  - Diferenciadores técnicos
  - Roadmap futuro

**Entregable**: Sistema deployado + documentación completa + presentación lista

---

## 🎯 Estrategias para GANAR

### 1. 💎 Diferenciadores Técnicos
- **Explicabilidad con SHAP**: No solo predecir, sino explicar por qué
- **Dashboard de analytics real-time**: Insights de negocio, no solo métricas
- **Arquitectura profesional**: Separación de concerns, escalable
- **Testing robusto**: Demostrar calidad de código
- **Monitoreo del modelo**: Tracking de drift, performance

### 2. 🎨 UX Excepcional
- **Diseño moderno**: Usar Shadcn/ui con customización
- **Interactividad**: Animaciones sutiles, feedback inmediato
- **Accesibilidad**: Funciona para todos
- **Mobile responsive**: Perfecto en cualquier dispositivo

### 3. 📊 Valor de Negocio Claro
- **Métricas de impacto**: Mostrar ROI potencial
- **Casos de uso reales**: Ejemplos prácticos
- **Recomendaciones accionables**: No solo predicción, sino acción
- **Simulador de retención**: "Si retenemos X%, ahorramos Y$"

### 4. 🛠️ Calidad de Ingeniería
- **Código limpio**: Naming, estructura, patterns
- **Documentación ejemplar**: README que impresiona
- **Tests**: Coverage alto, tests significativos
- **Deployment real**: No solo local, sino en cloud

### 5. 🎤 Presentación Impactante
- **Storytelling**: Contar una historia, no listar features
- **Demo fluida**: Ensayar, ensayar, ensayar
- **Manejo de preguntas**: Anticipar y preparar respuestas
- **Confianza**: Conocer el proyecto a fondo

---

## 📋 Checklist de Entregables Finales

### Código y Repositorio:
- [ ] Monorepo bien estructurado
- [ ] README principal impresionante
- [ ] Documentación completa
- [ ] Tests con >75% coverage
- [ ] CI/CD funcional
- [ ] .gitignore apropiado
- [ ] License file

### Data Science:
- [ ] 4 notebooks documentados y ejecutables
- [ ] Modelo serializado (model.joblib)
- [ ] Metadata del modelo (JSON)
- [ ] Dataset incluido o con instrucciones
- [ ] requirements.txt completo
- [ ] FastAPI service deployado

### Backend:
- [ ] API REST funcional
- [ ] Swagger UI accesible
- [ ] Base de datos deployada
- [ ] Postman collection
- [ ] Tests pasando
- [ ] application.properties para producción

### Frontend:
- [ ] Aplicación Next.js deployada
- [ ] Todas las páginas funcionales
- [ ] Responsive design
- [ ] Manejo de errores robusto
- [ ] Build optimizado

### Analytics:
- [ ] Streamlit dashboard deployado
- [ ] Visualizaciones interactivas
- [ ] Integración con backend

### Deployment:
- [ ] Docker Compose funcional
- [ ] Servicios en OCI
- [ ] SSL configurado
- [ ] Monitoreo básico
- [ ] Backup configurado

### Presentación:
- [ ] Slides finalizados
- [ ] Video demo grabado
- [ ] Pitch deck preparado
- [ ] Demo ensayada (mínimo 3 veces)

---

## ⚠️ Riesgos y Mitigaciones

| Riesgo | Probabilidad | Impacto | Mitigación |
|--------|--------------|---------|------------|
| OCI Free Tier insuficiente | Media | Alto | Optimizar recursos, usar instancias ARM, monitorear uso |
| Modelo con bajo performance | Baja | Alto | Feature engineering robusto, probar múltiples algoritmos |
| Integración ML-Backend compleja | Media | Medio | Definir contratos temprano, tests de integración |
| Tiempo insuficiente | Alta | Alto | Priorizar MVP, dejar opcionales para el final |
| Bugs en producción | Media | Alto | Testing exhaustivo, deployment escalonado |
| Dataset inadecuado | Baja | Alto | Validar dataset en Sprint 0, tener alternativas |

---

## 🎓 Recursos y Referencias

### Datasets Recomendados:
1. **Telco Customer Churn** (Kaggle): Clásico, bien documentado
2. **Bank Customer Churn** (Kaggle): Fintech-oriented
3. **E-commerce Churn** (UCI): Retail/e-commerce

### Tutoriales y Guías:
- Spring Boot + FastAPI Integration
- SHAP Explainability Tutorial
- Next.js 14 Best Practices
- OCI Free Tier Optimization

### Herramientas de Productividad:
- **Notion/Trello**: Gestión de tareas
- **Figma**: Diseño de UI
- **Postman**: Testing de APIs
- **DBeaver**: Gestión de BD

---

## 🏆 Criterios de Evaluación (Anticipados)

### Técnicos (40%):
- Calidad del código (limpieza, estructura)
- Arquitectura del sistema
- Testing y cobertura
- Performance del modelo ML

### Funcionales (30%):
- Completitud de funcionalidades
- Robustez del sistema
- Manejo de errores
- UX/UI

### Innovación (20%):
- Diferenciadores técnicos
- Explicabilidad (SHAP)
- Dashboard de analytics
- Features extra

### Presentación (10%):
- Claridad de la presentación
- Demo efectiva
- Documentación
- Valor de negocio comunicado

---

## 🚀 Próximos Pasos Inmediatos

1. **Revisar y validar este plan** con el equipo
2. **Asignar roles**:
   - Data Scientist Lead
   - Backend Lead
   - Frontend Lead
   - DevOps/Integration
   
3. **Setup inicial**:
   - Crear repositorio
   - Configurar ambientes locales
   - Primera reunión de Sprint 0
   
4. **Seleccionar dataset** y validar calidad

5. **Crear board de Kanban** con todas las tareas

---

## 📞 Contacto y Colaboración

- **Daily standups**: 15 min diarios (async en chat o sync)
- **Sprint reviews**: Sábados 10am
- **Code reviews**: Obligatorias antes de merge
- **Retrospectivas**: Al final de cada sprint

---

**¡Éxito en el hackathon! Este plan te posiciona para ganar. 🏆**

