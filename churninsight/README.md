# 🎯 ChurnInsight - Solución de Predicción de Churn

![Status](https://img.shields.io/badge/Status-En%20Desarrollo-yellow)
![Hackathon](https://img.shields.io/badge/Hackathon-Alura-blue)
![Fecha Límite](https://img.shields.io/badge/Deadline-26%20Enero%202026-red)

## 📋 Descripción del Proyecto

ChurnInsight es una solución **end-to-end de predicción de customer churn** que combina:
- 🎨 **Frontend moderno** con Next.js 14 y Shadcn/ui
- ⚙️ **Backend robusto** con Spring Boot 3
- 🤖 **Servicio ML** con Python FastAPI y XGBoost
- 📊 **Dashboard interactivo** con Streamlit
- 🗄️ **Base de datos** PostgreSQL + Redis

## 🏗️ Arquitectura del Proyecto

```
churninsight/
├── backend/               # Spring Boot 3 - API REST
├── ml-service/           # FastAPI + XGBoost - Predicción de churn
├── frontend/             # Next.js 14 - UI moderna
├── dataset/              # Datos de entrada (Telco Customer Churn)
└── docs/                 # Documentación completa
```

## 🚀 Inicio Rápido

### Requisitos Previos
- Java 17+ (para Spring Boot)
- Python 3.10+ (para ML Service)
- Node.js 18+ (para Frontend)
- Docker (opcional, para containerización)
- PostgreSQL 15+

### Instalación

#### 1️⃣ Backend (Spring Boot)
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

#### 2️⃣ ML Service (FastAPI)
```bash
cd ml-service
python -m venv venv
source venv/bin/activate  # En Windows: venv\Scripts\activate
pip install -r requirements.txt
uvicorn app.main:app --reload
```

#### 3️⃣ Frontend (Next.js)
```bash
cd frontend
npm install
npm run dev
```

## 📅 Plan de Desarrollo

| Semana | Objetivo | Estado |
|--------|----------|--------|
| 1 (17-22 Dic) | Setup & Planning | 🔄 En curso |
| 2 (23-29 Dic) | Backend + ML base | ⏳ Por iniciar |
| 3 (30 Dic-5 Ene) | Frontend + Integración | ⏳ Por iniciar |
| 4 (6-12 Ene) | Refinamiento | ⏳ Por iniciar |
| 5 (13-26 Ene) | Testing & Deploy | ⏳ Por iniciar |

## 📚 Documentación

- [📖 Inicio Rápido](docs/GUIA_INICIO_RAPIDO.md)
- [🏗️ Arquitectura Técnica](docs/ARQUITECTURA_TECNICA.md)
- [📊 Resumen Ejecutivo](docs/RESUMEN_EJECUTIVO.md)
- [📋 Plan de Desarrollo](docs/PLAN_DESARROLLO_CHURNINSIGHT.md)
- [🎯 Estrategias Ganadoras](docs/ESTRATEGIAS_GANADORAS.md)

## 🔗 Stack Tecnológico

| Componente | Tecnología | Versión |
|-----------|-----------|---------|
| Frontend | Next.js | 14+ |
| Backend | Spring Boot | 3.0+ |
| ML | FastAPI | 0.100+ |
| Database | PostgreSQL | 15+ |
| Cache | Redis | 7+ |
| Analytics | Streamlit | 1.28+ |
| Deploy | Docker | Latest |

## 🤝 Contribuciones

Para contribuir:
1. Crear rama feature: `git checkout -b feature/nombre-feature`
2. Commit cambios: `git commit -m 'feat: descripción'`
3. Push: `git push origin feature/nombre-feature`
4. Abrir Pull Request

## 📞 Contacto & Soporte

Para preguntas o soporte, contacta al equipo de ChurnInsight.

---

**Última actualización:** 18 de diciembre de 2025
