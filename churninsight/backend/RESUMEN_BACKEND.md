# 📊 Resumen Backend - ChurnInsight

> Estado actual y documentación disponible

---

## ✅ Completado

### 🏗️ Estructura del Proyecto
- ✅ Carpetas Maven creadas
- ✅ Dependencias configuradas en pom.xml
- ✅ application.yml configurado
- ✅ Índices de base de datos definidos

### 📚 Entidades JPA
- ✅ **Customer.java** - Entidad de cliente con 30+ campos
  - Datos demográficos
  - Información de vivienda
  - Servicios contratados
  - Información contractual y financiera
  - Auditoría (timestamps)
  
- ✅ **Prediction.java** - Entidad de predicción
  - Resultado de predicción ML
  - Confianza y probabilidad
  - Features importantes
  - Auditoría

### 📦 DTOs
- ✅ **CustomerDTO.java** - Transfer object para clientes
- ✅ **PredictionDTO.java** - Transfer object para predicciones
- ✅ **PredictionRequestDTO.java** - Request de predicción

### 💾 Repositorios
- ✅ **CustomerRepository** - Acceso a datos de clientes
- ✅ **PredictionRepository** - Acceso a predicciones

### ⚙️ Servicios
- ✅ **CustomerService** - Lógica de clientes
- ✅ **PredictionService** - Lógica de predicciones

### 🎮 Controladores REST
- ✅ **CustomerController** - Endpoints de clientes
- ✅ **PredictionController** - Endpoints de predicciones

### 📖 Documentación

#### Guías de Usuario (Lenguaje Simple)
| Archivo | Descripción | Audiencia |
|---------|------------|----------|
| [GUIA_USUARIO_BACKEND.md](../docs/GUIA_USUARIO_BACKEND.md) | Guía completa para usuarios | Todos |
| Incluye | Inicio rápido en 4 pasos | Principiantes |
| | Explicación de endpoints | Usuarios |
| | Manejo de errores común | Support |

#### Guías Técnicas (Para Desarrolladores)
| Archivo | Descripción |
|---------|------------|
| [GUIA_TECNICA_BACKEND.md](../docs/GUIA_TECNICA_BACKEND.md) | Guía completa de instalación y configuración |
| | Requisitos previos detallados |
| | Setup PostgreSQL paso a paso |
| | Configuración avanzada |
| | Troubleshooting técnico |
| | Deployment en producción |

#### Plan de Desarrollo
| Archivo | Descripción |
|---------|------------|
| [PLAN_BACKEND.md](../docs/PLAN_BACKEND.md) | Plan detallado 5 semanas |
| | Cronograma con tareas específicas |
| | Clases Java a crear |
| | Ejemplos de código |
| | Criterios de aceptación |
| | Métricas de éxito |

#### Referencia Rápida
| Archivo | Descripción |
|---------|------------|
| [CHEAT_SHEET.md](CHEAT_SHEET.md) | Referencia rápida para desarrolladores |
| | Comandos Maven comunes |
| | Patrones de código |
| | SQL queries útiles |
| | Troubleshooting rápido |
| | Anotaciones frecuentes |

---

## 📊 Dataset (CSV)

### Ubicación
```
dataset/archive/WA_Fn-UseC_-Telco-Customer-Churn.csv
```

### Características
- **Registros:** 7,043 clientes
- **Columnas:** 21 atributos
- **Tamaño:** ~1.3 MB

### Estructura de Datos

| Campo | Tipo | Ejemplo | Descripción |
|-------|------|---------|------------|
| customerID | String | 7590-VHVEG | ID único del cliente |
| gender | String | Male | Género |
| SeniorCitizen | Integer | 0 | ¿Es senior? |
| Partner | String | Yes | ¿Tiene pareja? |
| Dependents | String | No | ¿Tiene dependientes? |
| tenure | Integer | 1 | Meses como cliente |
| PhoneService | String | No | ¿Tiene teléfono? |
| InternetService | String | DSL | Tipo de internet |
| OnlineSecurity | String | No | Seguridad online |
| OnlineBackup | String | Yes | Backup online |
| DeviceProtection | String | No | Protección dispositivo |
| TechSupport | String | No | Soporte técnico |
| StreamingTV | String | No | Streaming TV |
| StreamingMovies | String | No | Streaming películas |
| Contract | String | Month-to-month | Tipo contrato |
| PaperlessBilling | String | Yes | Facturación sin papel |
| PaymentMethod | String | Electronic check | Método pago |
| MonthlyCharges | Float | 29.85 | Costo mensual |
| TotalCharges | Float | 29.85 | Total pagado |
| **Churn** | String | No | **VARIABLE TARGET** |

### Importar CSV

**Opción 1: Automático (Recomendado)**
```bash
# Colocar archivo en: backend/dataset/
# Iniciar backend y se importa automáticamente
mvn spring-boot:run
```

**Opción 2: Vía API**
```bash
curl -X POST http://localhost:8080/api/customers/import \
  -F "file=@dataset/WA_Fn-UseC_-Telco-Customer-Churn.csv"
```

**Opción 3: Vía SQL**
```bash
# Usar script de importación SQL
psql -U postgres churninsight < dataset/import.sql
```

---

## 🚀 Próximos Pasos (Semana 2)

### Tareas Inmediatas

#### 1. Completar los Services (Semana 2)
```
[ ] CustomerService
    [ ] getAllCustomers() - paginado
    [ ] getCustomerById() - con excepciones
    [ ] importCSV() - procesar archivo
    [ ] getStatistics() - estadísticas de churn
    
[ ] PredictionService
    [ ] predictChurn() - llamar ML Service
    [ ] savePrediction() - guardar en BD
    [ ] getPredictionHistory() - historial cliente
    [ ] getStatistics() - métricas predicciones
```

#### 2. Integración ML Service
```
[ ] Crear WebClient para HTTP
[ ] Configurar endpoint ML Service
[ ] Manejo de timeouts
[ ] Reintentos automáticos
[ ] Fallback si no disponible
```

#### 3. CSV Importer
```
[ ] Crear CSVParser
[ ] Validador de campos
[ ] Manejo de errores
[ ] Importación por lotes
[ ] Reportes de importación
```

#### 4. Tests
```
[ ] Tests unitarios (Services)
[ ] Tests de integración (Controllers)
[ ] Tests E2E
[ ] Cobertura > 80%
```

---

## 📋 Endpoints Disponibles

### Clientes

```
GET  /api/customers                    # Listar (paginado)
GET  /api/customers/{id}               # Obtener por ID
POST /api/customers/import             # Importar CSV
GET  /api/customers/stats              # Estadísticas
```

### Predicciones

```
POST /api/predictions                  # Crear predicción
GET  /api/predictions                  # Listar (paginado)
GET  /api/predictions/{id}             # Obtener predicción
GET  /api/predictions/customer/{id}    # Historial cliente
GET  /api/predictions/stats            # Estadísticas
```

---

## 🔧 Configuración Importante

### application.yml
```yaml
# Ubicación: backend/src/main/resources/application.yml

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/churninsight
    username: postgres           # Cambiar si es diferente
    password: password           # CAMBIAR EN PRODUCCIÓN
  
  jpa:
    hibernate:
      ddl-auto: update           # Crear tablas automáticamente
    show-sql: false              # No mostrar SQL en consola

server:
  port: 8080                     # Puerto del backend
  servlet:
    context-path: /api           # Ruta base

ml-service:
  url: http://localhost:8000     # URL del ML Service
  timeout: 30s                   # Timeout de conexión
```

### Variables de Entorno (Producción)
```bash
# Windows PowerShell
$env:SPRING_DATASOURCE_PASSWORD = "tu_contraseña"
$env:ML_SERVICE_URL = "https://ml-service.prod"

# Linux/Mac
export SPRING_DATASOURCE_PASSWORD="tu_contraseña"
export ML_SERVICE_URL="https://ml-service.prod"
```

---

## 📚 Archivos Importantes

### Carpeta Backend

| Archivo | Propósito |
|---------|----------|
| `pom.xml` | Dependencias Maven |
| `src/main/resources/application.yml` | Configuración Spring |
| `src/main/java/.../entity/` | Entidades JPA |
| `src/main/java/.../dto/` | Data Transfer Objects |
| `src/main/java/.../repository/` | Acceso a datos |
| `src/main/java/.../service/` | Lógica de negocio |
| `src/main/java/.../controller/` | Endpoints REST |
| `dataset/` | Archivos de datos |
| `CHEAT_SHEET.md` | Referencia rápida |
| `README.md` | Documentación backend |

---

## 🧪 Testing

### Ejecutar Tests
```bash
# Todos los tests
mvn test

# Tests de una clase
mvn test -Dtest=CustomerServiceTest

# Con cobertura
mvn test jacoco:report
```

### Cobertura Esperada
- Entidades: 100%
- Servicios: 80%+
- Controllers: 70%+
- Repositorios: 80%+

---

## 🐳 Docker

### Construir Imagen
```bash
docker build -t churninsight-backend:latest .
```

### Ejecutar Contenedor
```bash
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/churninsight \
  churninsight-backend:latest
```

### Docker Compose
```bash
docker-compose up -d
```

---

## 📞 Soporte y FAQ

### ¿Cómo importo el CSV?

**Respuesta:** Ver sección "Dataset" arriba o guía de usuario

### ¿El backend no inicia?

**Solución:**
1. Verificar que PostgreSQL está corriendo
2. Verificar credentials en application.yml
3. Ver logs: `mvn spring-boot:run | grep ERROR`

### ¿Cómo cambio el puerto?

**Solución:**
```bash
# Opción 1: Via parámetro
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"

# Opción 2: application.yml
server:
  port: 8081
```

### ¿Cómo veo los logs?

**Respuesta:**
- En consola donde ejecutas `mvn spring-boot:run`
- En archivo: `logs/churninsight.log`

### ¿Cómo integro con el Frontend?

**Respuesta:**
Frontend debe llamar a:
- Base URL: `http://localhost:8080/api`
- Endpoints: Ver sección "Endpoints Disponibles"

---

## 📈 Métricas de Calidad

| Métrica | Target | Status |
|---------|--------|--------|
| Cobertura Tests | > 80% | 🔄 En progreso |
| Performance | < 500ms | 🔄 Por medir |
| Uptime | 99.9% | ⏳ En producción |
| Error Rate | < 1% | ⏳ En producción |
| Load Capacity | 1000 req/s | 🔄 Por medir |

---

## 🔗 Enlaces Importantes

### Documentación
- [Guía de Usuario](../docs/GUIA_USUARIO_BACKEND.md)
- [Guía Técnica](../docs/GUIA_TECNICA_BACKEND.md)
- [Plan de Desarrollo](../docs/PLAN_BACKEND.md)
- [Cheat Sheet](CHEAT_SHEET.md)

### APIs Locales
- Swagger UI: http://localhost:8080/api/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api/v3/api-docs
- Health Check: http://localhost:8080/actuator/health

### Herramientas
- pgAdmin: http://localhost:5050 (si está corriendo)
- Postman: Para testing de APIs
- DBeaver: Para gestión de BD

---

## 💡 Tips Importantes

- ✅ Siempre usar `@Transactional` para operaciones críticas
- ✅ Agregar logs con `@Slf4j` en todas las clases
- ✅ Validar inputs con `@Valid`
- ✅ Usar paginación en GET
- ✅ Documentar endpoints con `@Operation`
- ✅ Manejar excepciones correctamente
- ✅ No hardcodear contraseñas (usar variables de entorno)
- ✅ Escribir comentarios en lógica compleja

---

## 📅 Próxima Revisión

- **Fecha:** 22 de diciembre de 2025
- **Objetivo:** Revisar progreso Semana 1
- **Actualizar:** PLAN_BACKEND.md con avances

---

**Última actualización:** 18 de diciembre de 2025

**Creado por:** ChurnInsight Development Team

**Status:** ✅ Semana 1 - COMPLETADA

**Próxima:** ⏳ Semana 2 - Services & CSV
