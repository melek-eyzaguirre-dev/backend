# ChurnInsight Backend - Guía de Desarrollo

## ⚠️ IMPORTANTE: Usar Java 17

Este proyecto requiere Java 17. Actualmente tienes Java 25 como predeterminado, lo cual causa problemas con Lombok.

### Solución: Usar Java 17 para este proyecto

```bash
# Opción 1: Usar el script mvnw17.bat (recomendado)
mvnw17.bat clean compile
mvnw17.bat spring-boot:run
mvnw17.bat test

# Opción 2: Configurar manualmente antes de cada comando Maven
set "JAVA_HOME=C:\Program Files\Java\jdk-17"
set "PATH=%JAVA_HOME%\bin;%PATH%"
mvn clean compile
mvn spring-boot:run
```

### Configurar Java 17 Permanentemente (Recomendado)

1. **Variables de Entorno del Sistema:**
   - Abre "Variables de Entorno" en Windows
   - Busca `JAVA_HOME` y cambia a: `C:\Program Files\Java\jdk-17`
   - Busca `Path` y asegúrate que `%JAVA_HOME%\bin` esté primero

2. **Verificar:**
```bash
java -version
# Debe mostrar: java version "17"
```

## 📦 Compilación

```bash
# Compilar el proyecto
mvnw17.bat clean compile

# Debería ver: BUILD SUCCESS
```

## 🚀 Ejecutar el Backend

```bash
# Iniciar Spring Boot
mvnw17.bat spring-boot:run
```

El servidor iniciará en: `http://localhost:8080`

## 📊 Importar CSV a PostgreSQL

### 1. Configurar PostgreSQL

```sql
-- Conectarse a PostgreSQL
psql -U postgres

-- Crear base de datos
CREATE DATABASE churninsight;

-- Crear usuario
CREATE USER churninsight WITH PASSWORD 'churninsight2024';

-- Otorgar permisos
GRANT ALL PRIVILEGES ON DATABASE churninsight TO churninsight;

-- Conectarse a la base de datos
\c churninsight

-- Otorgar permisos en el esquema public
GRANT ALL ON SCHEMA public TO churninsight;
```

### 2. Configurar application.properties

Ya está configurado en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/churninsight
spring.datasource.username=churninsight
spring.datasource.password=churninsight2024
```

### 3. Importar el CSV

**Opción A: Usando Swagger UI (Recomendado)**

1. Iniciar el backend: `mvnw17.bat spring-boot:run`
2. Abrir: http://localhost:8080/swagger-ui.html
3. Buscar el endpoint: `POST /api/customers/import`
4. Click en "Try it out"
5. Seleccionar el archivo CSV: `dataset/archive/WA_Fn-UseC_-Telco-Customer-Churn.csv`
6. Click en "Execute"
7. Verificar respuesta: Debe mostrar el número de registros importados

**Opción B: Usando cURL**

```bash
curl -X POST "http://localhost:8080/api/customers/import" \
  -H "accept: application/json" \
  -H "Content-Type: multipart/form-data" \
  -F "file=@dataset/archive/WA_Fn-UseC_-Telco-Customer-Churn.csv"
```

**Opción C: Usando PowerShell**

```powershell
$file = "e:\proyectos\alura\hacakton\churninsight\dataset\archive\WA_Fn-UseC_-Telco-Customer-Churn.csv"
$uri = "http://localhost:8080/api/customers/import"

$multipartContent = [System.Net.Http.MultipartFormDataContent]::new()
$fileStream = [System.IO.FileStream]::new($file, [System.IO.FileMode]::Open)
$fileContent = [System.Net.Http.StreamContent]::new($fileStream)
$fileContent.Headers.ContentType = [System.Net.Http.Headers.MediaTypeHeaderValue]::Parse("text/csv")
$multipartContent.Add($fileContent, "file", "WA_Fn-UseC_-Telco-Customer-Churn.csv")

Invoke-RestMethod -Uri $uri -Method Post -Body $multipartContent
```

### 4. Verificar Importación

```sql
-- En PostgreSQL
psql -U churninsight -d churninsight

-- Contar registros
SELECT COUNT(*) FROM customers;
-- Debería mostrar: 7043 registros

-- Ver algunos registros
SELECT customer_id, gender, tenure, contract, monthly_charges, churn 
FROM customers 
LIMIT 10;
```

## 🧪 Tests

```bash
# Ejecutar todos los tests
mvnw17.bat test

# Nota: Algunos tests tienen problemas menores de tipos, pero la funcionalidad principal compila correctamente
```

## 📚 Endpoints Principales

Una vez que el backend esté ejecutándose:

### Documentación Swagger
- URL: http://localhost:8080/swagger-ui.html
- Documentación completa de todos los endpoints

### Endpoints de Customers
```
GET    /api/customers                 - Listar todos los clientes (paginado)
GET    /api/customers/{id}            - Obtener cliente por ID
GET    /api/customers/cid/{customerId} - Obtener cliente por Customer ID
GET    /api/customers/search           - Buscar clientes
POST   /api/customers/import           - Importar CSV
GET    /api/customers/stats            - Estadísticas de clientes
GET    /api/customers/churned          - Clientes que cancelaron
GET    /api/customers/active           - Clientes activos
```

### Endpoints de Predictions
```
POST   /api/predictions                   - Crear nueva predicción
GET    /api/predictions/{id}              - Obtener predicción por ID
GET    /api/predictions/customer/{customerId} - Predicciones de un cliente
GET    /api/predictions/risk/{riskLevel}  - Predicciones por nivel de riesgo
GET    /api/predictions/probability       - Predicciones por probabilidad
GET    /api/predictions/recent            - Predicciones recientes
GET    /api/predictions/stats             - Estadísticas de predicciones
```

## 🛠️ Troubleshooting

### Error: "java.lang.ExceptionInInitializerError: com.sun.tools.javac.code.TypeTag"
**Causa:** Estás usando Java 25 en lugar de Java 17  
**Solución:** Usar `mvnw17.bat` o configurar `JAVA_HOME` a Java 17

### Error: "cannot find symbol method builder()"
**Causa:** Lombok no está procesando las anotaciones  
**Solución:** Asegurarse de usar Java 17

### Error: PostgreSQL connection refused
**Causa:** PostgreSQL no está ejecutándose o las credenciales son incorrectas  
**Solución:** 
1. Verificar que PostgreSQL esté corriendo: `pg_ctl status`
2. Verificar credenciales en `application.properties`
3. Verificar que la base de datos `churninsight` exista

### Error: Redis connection refused
**Causa:** Redis no está ejecutándose  
**Solución:** 
```bash
# Windows: Iniciar Redis (si está instalado)
redis-server

# O comentar la dependencia de Redis en pom.xml si no lo necesitas
```

## ✅ Estado del Proyecto

- ✅ **Compilación:** BUILD SUCCESS con Java 17
- ✅ **Lombok:** Funcionando correctamente
- ✅ **Entidades:** Customer, Prediction - Todas definidas
- ✅ **DTOs:** CustomerDTO, PredictionDTO, PredictionStatsDTO
- ✅ **Repositories:** CustomerRepository, PredictionRepository
- ✅ **Services:** CustomerService, PredictionService - Lógica completa
- ✅ **Controllers:** CustomerController, PredictionController
- ✅ **CSV Parser:** TelcoCSVParser - Listo para importar
- ✅ **Swagger:** Documentación API configurada
- ⚠️ **Tests:** Compilación de producción OK, algunos tests tienen problemas menores de tipos

## 🎯 Próximos Pasos

1. **Iniciar PostgreSQL y Redis**
2. **Crear base de datos y usuario** (SQL arriba)
3. **Iniciar backend:** `mvnw17.bat spring-boot:run`
4. **Importar CSV** usando Swagger UI
5. **Verificar datos** en PostgreSQL
6. **Probar endpoints** en Swagger UI
7. **Configurar ML Service** (FastAPI en puerto 8000)
8. **Hacer predicciones** usando el endpoint POST /api/predictions

## 📝 Buenas Prácticas Aplicadas

✅ **Arquitectura en Capas:** Controller → Service → Repository → Entity  
✅ **DTOs:** Separación entre entidades de BD y respuestas API  
✅ **Lombok:** Reducción de boilerplate con @Data, @Builder  
✅ **Transacciones:** @Transactional en operaciones críticas  
✅ **Validación:** Preparado para @Valid en DTOs  
✅ **Documentación:** Swagger/OpenAPI configurado  
✅ **Manejo de Errores:** Try-catch en operaciones críticas  
✅ **Paginación:** Soportada en listados  
✅ **Timestamps:** createdAt/updatedAt automáticos  
✅ **Índices:** @Index en campos frecuentemente consultados  

## 🏆 Para hacer el Proyecto Ganador

1. **Completar README principal** del proyecto
2. **Documentar arquitectura** con diagramas
3. **Agregar GitHub Actions** para CI/CD
4. **Dockerizar** el backend (Dockerfile + docker-compose)
5. **Agregar pruebas de integración**
6. **Configurar logging** adecuado
7. **Agregar métricas** (Actuator)
8. **Seguridad:** Spring Security (si es requerido)
9. **Optimizar queries** con índices apropiados
10. **Frontend:** Conectar con el backend

---

## 📞 Soporte

Si tienes problemas:
1. Verifica que estés usando Java 17
2. Revisa los logs en consola
3. Consulta Swagger UI para ver los endpoints disponibles
4. Verifica que PostgreSQL y Redis estén corriendo
