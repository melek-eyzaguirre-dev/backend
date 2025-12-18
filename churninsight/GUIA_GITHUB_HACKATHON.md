# 🚀 Guía Completa: GitHub y Configuración para Hackathon

## 📦 PARTE 1: Subir Proyecto a GitHub

### Paso 1: Crear .gitignore

Primero, evitemos subir archivos innecesarios:

```bash
cd e:\proyectos\alura\hacakton
```

Crear archivo `.gitignore` en la raíz del proyecto:

```gitignore
# Compiled class files
*.class
target/
*.log

# Package Files
*.jar
*.war
*.nar
*.ear
*.zip
*.tar.gz
*.rar

# IDE
.idea/
.vscode/
*.iml
.DS_Store

# Maven
.mvn/
mvnw
mvnw.cmd

# Python
__pycache__/
*.py[cod]
*$py.class
*.so
.Python
venv/
env/
*.egg-info/
.pytest_cache/

# Node
node_modules/
npm-debug.log*
yarn-debug.log*
yarn-error.log*
dist/
build/

# Secrets y Configuración Local
*.env
*.local
application-local.properties
pg_hba.conf

# Documentos temporales
~$*
*.tmp

# Dataset (muy grande para GitHub)
dataset/archive/*.csv
dataset/*.zip

# Credenciales
**/root*.txt
**/*password*.txt
```

### Paso 2: Agregar archivos nuevos

```bash
git add .
git add SETUP_POSTGRESQL.md
git add SETUP_REDIS.md
```

### Paso 3: Hacer primer commit

```bash
git commit -m "feat: Backend completo con PostgreSQL y Redis configurados

- ✅ Backend Spring Boot 3.2.0 con Java 17
- ✅ Lombok funcionando correctamente
- ✅ Entidades: Customer, Prediction
- ✅ DTOs completos con validación
- ✅ Repositories con queries personalizados
- ✅ Services con lógica de negocio
- ✅ Controllers con documentación Swagger
- ✅ CSV Parser para importar datos Telco
- ✅ Configuración PostgreSQL 18
- ✅ Configuración Redis para caché
- ✅ Documentación completa de setup
"
```

### Paso 4: Crear repositorio en GitHub

1. **Ir a GitHub:** https://github.com
2. **Click en el botón "+"** (arriba derecha) → New repository
3. **Configurar:**
   - Repository name: `churninsight-hackathon-alura`
   - Description: `🏆 Sistema de predicción de churn con ML para Hackathon Alura - Backend Spring Boot + ML FastAPI`
   - Visibilidad: **Public** (para el hackathon)
   - ❌ NO marcar "Add a README" (ya tienes uno)
   - ❌ NO marcar ".gitignore" (ya tienes uno)
4. **Click "Create repository"**

### Paso 5: Conectar y subir

GitHub te mostrará comandos. Usa estos (reemplaza con TU nombre de usuario):

```bash
# Agregar remote (reemplaza YOUR-USERNAME)
git remote add origin https://github.com/YOUR-USERNAME/churninsight-hackathon-alura.git

# Subir código
git branch -M main
git push -u origin main
```

**Si pide autenticación:**
- Username: tu_usuario_github
- Password: **Necesitas un Personal Access Token** (ver abajo)

---

## 🔑 PARTE 2: Configurar GitHub Authentication

### Opción A: Personal Access Token (Recomendado)

1. **Ir a:** https://github.com/settings/tokens
2. **Click "Generate new token"** → "Generate new token (classic)"
3. **Configurar:**
   - Note: `ChurnInsight Hackathon Dev`
   - Expiration: `90 days`
   - Seleccionar scopes:
     - ✅ `repo` (acceso completo a repositorios)
     - ✅ `workflow` (para GitHub Actions)
     - ✅ `read:org` (leer organizaciones)
4. **Click "Generate token"**
5. **COPIAR EL TOKEN** (solo se muestra una vez!)

**Guardar el token de forma segura:**
```
Token: ghp_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
```

**Usar el token:**
```bash
# Al hacer git push, usar como password:
Username: tu_usuario_github
Password: ghp_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
```

### Opción B: GitHub CLI (gh)

```bash
# Instalar GitHub CLI
winget install --id GitHub.cli

# Autenticar
gh auth login
# Seguir las instrucciones interactivas

# Ahora git push funcionará automáticamente
git push -u origin main
```

### Opción C: Caché de Credenciales

```bash
# Configurar Git para recordar credenciales
git config --global credential.helper wincred

# Primera vez pedirá credenciales, luego las recordará
git push -u origin main
```

---

## 👤 PARTE 3: Login en GitHub Copilot (VS Code)

### Paso 1: Verificar extensión instalada

1. Abrir VS Code
2. Ir a Extensions (Ctrl+Shift+X)
3. Buscar: `GitHub Copilot`
4. Si no está instalado: **Install**

### Paso 2: Login en Copilot

1. **Presionar F1** o **Ctrl+Shift+P**
2. Escribir: `GitHub Copilot: Sign In`
3. Se abrirá navegador
4. **Autorizar GitHub Copilot**
5. Volver a VS Code

### Paso 3: Verificar que funciona

1. Abrir cualquier archivo `.java`
2. Escribir un comentario:
   ```java
   // Función para calcular el promedio de una lista
   ```
3. Copilot debería sugerir el código

### Troubleshooting Copilot

**Si no funciona:**

1. **Verificar suscripción:**
   - Ir a: https://github.com/settings/copilot
   - Verificar que tienes acceso (estudiantes/trial/suscripción)

2. **Recargar VS Code:**
   ```
   Ctrl+Shift+P → Developer: Reload Window
   ```

3. **Ver logs:**
   ```
   Ctrl+Shift+P → GitHub Copilot: Show Output
   ```

---

## 🎯 PARTE 4: Preparar Proyecto para Hackathon

### README.md Principal (Para GitHub)

```markdown
# 🏆 ChurnInsight - Sistema Inteligente de Predicción de Churn

<div align="center">
  <img src="https://img.shields.io/badge/Hackathon-Alura%202026-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java" />
  <img src="https://img.shields.io/badge/Spring%20Boot-3.2.0-green?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/Python-3.12-yellow?style=for-the-badge&logo=python" />
  <img src="https://img.shields.io/badge/PostgreSQL-18-blue?style=for-the-badge&logo=postgresql" />
</div>

## 📋 Descripción

Sistema de predicción de abandono de clientes (churn) para empresas de telecomunicaciones, utilizando Machine Learning y análisis predictivo. Desarrollado para el Hackathon Alura 2026.

### 🎯 Problema que Resuelve

Las empresas de telecomunicaciones pierden hasta el 30% de sus clientes anualmente. ChurnInsight predice qué clientes están en riesgo de cancelar su servicio, permitiendo acciones preventivas que:

- 💰 Reducen pérdida de ingresos
- 🎯 Optimizan estrategias de retención
- 📊 Mejoran satisfacción del cliente
- 🚀 Aumentan ROI en marketing

## ✨ Características Principales

- ✅ **Predicción ML en tiempo real** - API FastAPI con modelo entrenado
- ✅ **Análisis de 7,043 clientes** - Dataset Telco Customer Churn
- ✅ **Dashboard interactivo** - Visualización de métricas clave
- ✅ **Importación CSV** - Carga masiva de datos
- ✅ **API REST completa** - Documentación Swagger
- ✅ **Cache Redis** - Performance optimizada
- ✅ **Arquitectura escalable** - Microservicios

## 🏗️ Arquitectura

```
┌─────────────────┐      ┌──────────────────┐      ┌─────────────────┐
│   Frontend      │──────│   Backend API    │──────│  ML Service     │
│   React.js      │ HTTP │  Spring Boot     │ HTTP │  FastAPI        │
│   Dashboard     │◄─────│  PostgreSQL      │◄─────│  Scikit-learn   │
└─────────────────┘      │  Redis Cache     │      └─────────────────┘
                         └──────────────────┘
```

## 🚀 Tecnologías

### Backend
- **Java 17** + **Spring Boot 3.2.0**
- **PostgreSQL 18** - Base de datos principal
- **Redis 7** - Caché y sesiones
- **Lombok** - Reducción de boilerplate
- **Swagger/OpenAPI** - Documentación API

### ML Service
- **Python 3.12** + **FastAPI**
- **Scikit-learn** - Modelo RandomForest
- **Pandas** - Procesamiento de datos
- **Pydantic** - Validación

### DevOps
- **Docker** - Contenedorización
- **Maven** - Build automation
- **Git** - Control de versiones

## 📊 Dataset

**Telco Customer Churn Dataset**
- 7,043 clientes
- 21 features
- Tasa de churn: 26.5%
- Fuente: IBM Sample Data Sets

## 🎮 Demo Rápido

### 1. Clonar Repositorio
\`\`\`bash
git clone https://github.com/YOUR-USERNAME/churninsight-hackathon-alura.git
cd churninsight-hackathon-alura
\`\`\`

### 2. Configurar PostgreSQL
\`\`\`sql
CREATE DATABASE churninsight;
CREATE USER churninsight WITH PASSWORD 'Churn2024!Secure';
GRANT ALL PRIVILEGES ON DATABASE churninsight TO churninsight;
\`\`\`

### 3. Iniciar Backend
\`\`\`bash
cd backend
mvnw17.bat spring-boot:run
\`\`\`

### 4. Importar Datos
- Abrir: http://localhost:8080/swagger-ui.html
- Endpoint: `POST /api/customers/import`
- Subir: `dataset/WA_Fn-UseC_-Telco-Customer-Churn.csv`

### 5. Hacer Predicción
\`\`\`bash
curl -X POST http://localhost:8080/api/predictions \
  -H "Content-Type: application/json" \
  -d '{"customerId": "7590-VHVEG"}'
\`\`\`

## 📖 Documentación

- 📘 [Setup Completo](SETUP_COMPLETO_HACKATHON.md)
- 🔧 [Configuración PostgreSQL](SETUP_POSTGRESQL.md)
- ⚡ [Configuración Redis](SETUP_REDIS.md)
- 🎯 [Guía de Desarrollo](backend/README_DESARROLLO.md)
- 📊 [Arquitectura Técnica](docs/ARQUITECTURA_TECNICA.md)

## 🎥 Video Demo

[Enlace al video demo]

## 👥 Equipo

- **Tu Nombre** - Full Stack Developer & ML Engineer
- [LinkedIn](tu_linkedin) | [GitHub](tu_github)

## 🏆 Hackathon Alura 2026

Proyecto desarrollado para el Hackathon Alura, categoría Data Science & Machine Learning.

## 📄 Licencia

MIT License - ver [LICENSE](LICENSE) para más detalles.

---

<div align="center">
  <sub>Desarrollado con ❤️ para el Hackathon Alura 2026</sub>
</div>
```

### Estructura de Carpetas Ideal

```
churninsight-hackathon-alura/
├── .github/
│   ├── workflows/
│   │   └── ci.yml
│   └── copilot-instructions.md
├── backend/
│   ├── src/
│   ├── pom.xml
│   ├── mvnw17.bat
│   └── README_DESARROLLO.md
├── ml-service/
│   ├── app/
│   ├── models/
│   ├── requirements.txt
│   └── README.md
├── frontend/
│   ├── src/
│   ├── package.json
│   └── README.md
├── dataset/
│   ├── README.md
│   └── .gitkeep
├── docs/
│   ├── ARQUITECTURA_TECNICA.md
│   ├── GUIA_USUARIO.md
│   └── VIDEO_DEMO.md
├── .gitignore
├── README.md
├── SETUP_POSTGRESQL.md
├── SETUP_REDIS.md
├── SETUP_COMPLETO_HACKATHON.md
└── LICENSE
```

---

## 📝 Checklist Final para Hackathon

### Código
- [ ] ✅ Backend compila sin errores
- [ ] ✅ Todos los endpoints funcionan
- [ ] ✅ PostgreSQL configurado
- [ ] ✅ Redis funcionando (o removido si no se usa)
- [ ] ✅ CSV se importa correctamente
- [ ] ✅ Predicciones funcionan
- [ ] ✅ Swagger UI accesible

### Documentación
- [ ] README.md principal atractivo
- [ ] Setup instructions claras
- [ ] Video demo grabado
- [ ] Screenshots del sistema
- [ ] Arquitectura documentada

### GitHub
- [ ] Repositorio público
- [ ] Commits descriptivos
- [ ] .gitignore configurado
- [ ] LICENSE agregado
- [ ] Tags/Releases creados

### Presentación
- [ ] Slides preparados
- [ ] Demo funcional
- [ ] Métricas de impacto
- [ ] Problema claramente definido
- [ ] Solución explicada
- [ ] Próximos pasos definidos

---

## 🆘 Comandos Útiles

### Git
```bash
# Ver estado
git status

# Agregar cambios
git add .

# Commit
git commit -m "feat: descripción del cambio"

# Subir a GitHub
git push

# Ver historial
git log --oneline

# Crear tag
git tag v1.0.0
git push --tags
```

### PostgreSQL
```bash
# Conectar
psql -U churninsight -d churninsight

# Ver tablas
\dt

# Ver datos
SELECT COUNT(*) FROM customers;

# Salir
\q
```

### Redis
```bash
# Ping
redis-cli ping

# Monitor
redis-cli monitor

# Stats
redis-cli INFO
```

### Backend
```bash
# Compilar
mvnw17.bat clean compile

# Ejecutar
mvnw17.bat spring-boot:run

# Tests (opcional)
mvnw17.bat test -DskipTests
```

---

## 🎬 Próximos Pasos

1. **Ahora:** Subir código a GitHub
2. **Configurar PostgreSQL y Redis**
3. **Iniciar backend y probar CSV import**
4. **Implementar ML Service (FastAPI)**
5. **Crear dashboard básico**
6. **Grabar video demo**
7. **Preparar presentación**
8. **¡Ganar el Hackathon! 🏆**
