# 🏢 ChurnInsight Backend - Spring Boot 3

Backend API REST construido con Spring Boot 3 para gestionar:
- 👥 Gestión de clientes
- 📊 Consultas de predicciones
- 🔗 Integración con ML Service
- 💾 Persistencia en PostgreSQL
- ⚡ Cache con Redis

## 🚀 Inicio Rápido

### Requisitos
- Java 17+
- Maven 3.8+
- PostgreSQL 15+
- Redis (opcional, para caché)

### Instalación

```bash
# 1. Configurar BD PostgreSQL
createdb churninsight

# 2. Compilar proyecto
mvn clean install

# 3. Ejecutar aplicación
mvn spring-boot:run
```

La API estará disponible en `http://localhost:8080/api`

## 📚 Documentación API

Accede a Swagger UI después de iniciar:
- **URL**: http://localhost:8080/api/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api/v3/api-docs

## 🏗️ Estructura del Proyecto

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/churninsight/
│   │   │   ├── controller/      # REST Controllers
│   │   │   ├── service/         # Lógica de negocio
│   │   │   ├── repository/      # Data Access
│   │   │   ├── entity/          # Modelos JPA
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── exception/       # Excepciones personalizadas
│   │   │   └── ChurninsightApplication.java
│   │   └── resources/
│   │       └── application.yml
│   └── test/
├── pom.xml
└── README.md
```

## 🔌 Endpoints Principales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/customers` | Listar clientes |
| GET | `/api/customers/{id}` | Obtener cliente por ID |
| POST | `/api/predictions` | Realizar predicción de churn |
| GET | `/api/predictions/{id}` | Obtener predicción |

## 🔧 Configuración

Editar `application.yml` para:
- Conexión a BD PostgreSQL
- Parámetros de Redis
- Nivel de logging
- Puerto del servidor

## 🧪 Testing

```bash
# Ejecutar tests
mvn test

# Con cobertura
mvn test jacoco:report
```

## 🔗 Integración con ML Service

El backend consumirá el ML Service en:
```
http://localhost:8000/api/predict
```

Configurar en `application.yml`:
```yaml
ml-service:
  url: http://localhost:8000
  timeout: 30s
```

## 📦 Dependencias Principales

- Spring Boot 3.2.0
- Spring Data JPA
- Spring Data Redis
- PostgreSQL Driver
- Lombok
- SpringDoc OpenAPI (Swagger)
- WebFlux (para llamadas HTTP)

## 🐛 Troubleshooting

**Error de conexión a BD:**
```bash
# Verificar que PostgreSQL está corriendo
pg_isready -h localhost -p 5432
```

**Error de port 8080 en uso:**
```bash
# Cambiar puerto en application.yml
server.port: 8081
```

---

Para más información, ver [documentación principal](../docs/ARQUITECTURA_TECNICA.md)
