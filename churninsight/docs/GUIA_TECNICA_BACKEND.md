# 🛠️ Guía Técnica - Instalación y Configuración del Backend

> Guía **PROFESIONAL Y DETALLADA** para desarrolladores

---

## 📋 Requisitos Previos

### Obligatorios

| Software | Versión | Descargar |
|----------|---------|----------|
| Java JDK | 17+ | https://adoptium.net/ |
| Maven | 3.8.1+ | https://maven.apache.org/download.cgi |
| PostgreSQL | 15+ | https://www.postgresql.org/download/ |
| Git | Latest | https://git-scm.com/download |

### Opcionales (Recomendados)

| Software | Propósito |
|----------|----------|
| IntelliJ IDEA | IDE de desarrollo |
| pgAdmin 4 | Interfaz gráfica para PostgreSQL |
| Postman | Testing de APIs |
| DBeaver | Cliente de BD avanzado |

---

## ⚙️ Configuración del Ambiente

### 1. Verificar Java

```bash
# Verificar que Java está instalado
java -version

# Salida esperada:
# openjdk version "17.0.x" ...
```

### 2. Verificar Maven

```bash
# Verificar Maven
mvn --version

# Salida esperada:
# Maven 3.8.1 ...
```

### 3. Verificar PostgreSQL

```bash
# Verificar PostgreSQL
psql --version

# Salida esperada:
# psql (PostgreSQL) 15.x ...
```

---

## 🗄️ Configuración de PostgreSQL

### Paso 1: Crear Usuario (Opcional)

```bash
# Conectarse a PostgreSQL como superuser
psql -U postgres

# Crear usuario (dentro de psql)
CREATE USER churninsight WITH PASSWORD 'churninsight123';

# Dar permisos
ALTER USER churninsight CREATEDB;

# Salir
\q
```

### Paso 2: Crear Base de Datos

```bash
# Método 1: Usando psql
psql -U postgres -c "CREATE DATABASE churninsight OWNER churninsight;"

# Método 2: Usando pgAdmin
# 1. Abre pgAdmin
# 2. Clic derecho en "Databases"
# 3. Create > Database
# 4. Nombre: churninsight
# 5. Owner: postgres
# 6. Save
```

### Paso 3: Verificar Conexión

```bash
# Conectarse a la BD
psql -U churninsight -d churninsight -h localhost

# Si se conecta correctamente, salir con:
\q
```

---

## 🚀 Instalación del Backend

### Paso 1: Clonar o Descargar el Proyecto

```bash
# Navegar a la carpeta
cd e:\proyectos\alura\hacakton\churninsight

# Si usas Git (opcional)
git clone <tu-repo> churninsight
cd churninsight
```

### Paso 2: Navegar a Backend

```bash
cd backend
```

### Paso 3: Descargar Dependencias

```bash
# Descargar todas las librerías necesarias
mvn clean install

# Este comando:
# - "clean" = Limpia compilaciones previas
# - "install" = Descarga y compila librerías
# Toma 2-5 minutos la primera vez
```

### Paso 4: Verificar Construcción

```bash
# Construir sin ejecutar
mvn clean package

# Debería aparecer:
# BUILD SUCCESS
```

---

## ⚙️ Configuración Avanzada

### Archivo application.yml

Ubicación: `backend/src/main/resources/application.yml`

```yaml
# ==================== SERVIDOR ====================
server:
  port: 8080                          # Puerto donde corre el backend
  servlet:
    context-path: /api               # Ruta base de la API
  error:
    include-message: always          # Mostrar mensajes de error
    include-stacktrace: on-param     # Stack trace si lo pido

# ==================== BASE DE DATOS ====================
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/churninsight
    username: postgres               # Usuario BD (cambiar si es diferente)
    password: password              # Contraseña (CAMBIAR EN PRODUCCIÓN)
    driver-class-name: org.postgresql.Driver
    hikari:
      maximum-pool-size: 20         # Máximas conexiones simultáneas
      minimum-idle: 5               # Mínimas conexiones en espera
  
  jpa:
    hibernate:
      ddl-auto: update              # Crear/actualizar tablas automáticamente
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true            # Formatear SQL en logs
        use_sql_comments: true       # Comentarios en SQL generado
    show-sql: false                 # No mostrar SQL en consola (mucho spam)
  
  # ==================== REDIS (CACHÉ) ====================
  redis:
    host: localhost                 # Servidor Redis
    port: 6379                      # Puerto Redis
    database: 0                     # Número de base de datos
    timeout: 60000                  # Timeout en ms

# ==================== DOCUMENTACIÓN API ====================
springdoc:
  swagger-ui:
    path: /swagger-ui.html          # URL de Swagger
    enabled: true                    # Habilitar documentación
    tags-sorter: alpha              # Ordenar tags alfabéticamente
    operations-sorter: alpha         # Ordenar operaciones alfabéticamente
  api-docs:
    path: /v3/api-docs              # URL de OpenAPI JSON

# ==================== LOGGING ====================
logging:
  level:
    root: INFO                       # Nivel global
    com.churninsight: DEBUG         # Debug para nuestro código
    org.hibernate: WARN             # Hibernate en WARN
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
  file:
    name: logs/churninsight.log     # Archivo de logs
```

---

## 🔐 Variables de Entorno (Producción)

Para mayor seguridad, usar variables de entorno:

### Windows (PowerShell)

```powershell
# Establecer variables
$env:SPRING_DATASOURCE_PASSWORD = "tu_contraseña_real"
$env:SPRING_REDIS_HOST = "redis.tu-servidor.com"
$env:SERVER_PORT = "8080"

# Iniciar backend
mvn spring-boot:run
```

### Linux/Mac

```bash
# Establecer variables
export SPRING_DATASOURCE_PASSWORD="tu_contraseña_real"
export SPRING_REDIS_HOST="redis.tu-servidor.com"
export SERVER_PORT="8080"

# Iniciar backend
mvn spring-boot:run
```

### Archivo .env (con Maven Plugin)

Crear archivo `backend/.env`:
```env
SPRING_DATASOURCE_PASSWORD=mi_contraseña
SPRING_DATASOURCE_USERNAME=churninsight
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/churninsight
```

---

## 🚀 Ejecutar el Backend

### Opción 1: Con Maven

```bash
# Opción A: Desarrollo (con recarga automática)
mvn spring-boot:run

# Opción B: Con propiedades adicionales
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"

# Opción C: Con debug
mvn spring-boot:run -X
```

### Opción 2: JAR Ejecutable

```bash
# Construir JAR
mvn clean package

# Ejecutar JAR
java -jar target/churninsight-backend-1.0.0.jar

# Con parámetros
java -Xmx1024m -jar target/churninsight-backend-1.0.0.jar --server.port=8081
```

### Opción 3: Docker

```bash
# Construir imagen
docker build -t churninsight-backend:latest .

# Ejecutar contenedor
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/churninsight \
  -e SPRING_DATASOURCE_PASSWORD=password \
  churninsight-backend:latest
```

---

## ✅ Verificar que Funciona

### 1. Backend Activo

```bash
# En otra terminal, verificar que responde
curl http://localhost:8080/api/swagger-ui.html

# O abre en navegador
http://localhost:8080/api/swagger-ui.html
```

### 2. Base de Datos Conectada

```bash
# Ver en los logs (debe aparecer):
# "HikariPool-1 - Starting..."
# "Database initialization completed"
```

### 3. Actuator (Health Check)

```bash
# Verificar salud del backend
curl http://localhost:8080/actuator/health

# Respuesta esperada:
# {"status":"UP"}
```

---

## 📊 Importar Datos (CSV)

### Paso 1: Preparar Archivo CSV

Ubicación: `backend/dataset/WA_Fn-UseC_-Telco-Customer-Churn.csv`

El archivo debe tener estas columnas:
```
customerID, gender, SeniorCitizen, Partner, Dependents, tenure, 
PhoneService, MultipleLines, InternetService, OnlineSecurity, 
OnlineBackup, DeviceProtection, TechSupport, StreamingTV, 
StreamingMovies, Contract, PaperlessBilling, PaymentMethod, 
MonthlyCharges, TotalCharges, Churn
```

### Paso 2: Importar por API

```bash
# Método 1: Auto-import al iniciar
# El backend cargará automáticamente si existe el archivo

# Método 2: Por endpoint HTTP
curl -X POST http://localhost:8080/api/customers/import \
  -F "file=@dataset/WA_Fn-UseC_-Telco-Customer-Churn.csv"

# Método 3: Script SQL directo
psql -U postgres churninsight < dataset/customers_dump.sql
```

### Paso 3: Verificar Importación

```bash
# Contar clientes
curl http://localhost:8080/api/customers?page=0&size=1

# Debería retornar el total de clientes
```

---

## 🔌 Integración con ML Service

### Configuración en application.yml

```yaml
ml-service:
  url: http://localhost:8000                    # URL del servicio ML
  timeout: 30s                                  # Timeout de conexión
  endpoints:
    predict: /api/predict                       # Endpoint predicción
    batch: /api/predict-batch                  # Endpoint batch
```

### Consumir ML Service desde Backend

```java
// En un Service
@Value("${ml-service.url}")
private String mlServiceUrl;

// Hacer llamada HTTP
WebClient webClient = WebClient.create();
webClient.post()
    .uri(mlServiceUrl + "/api/predict")
    .bodyValue(predictionRequest)
    .retrieve()
    .bodyToMono(PredictionResponse.class);
```

---

## 🧪 Testing

### Tests Unitarios

```bash
# Ejecutar tests
mvn test

# Tests de una clase específica
mvn test -Dtest=CustomerServiceTest

# Con reporte de cobertura
mvn test jacoco:report
```

### Testing Manual con Postman

1. Descargar Postman
2. Crear collection "ChurnInsight"
3. Agregar requests:

```
GET http://localhost:8080/api/customers
GET http://localhost:8080/api/customers/7590-VHVEG
POST http://localhost:8080/api/predictions
```

---

## 🐛 Troubleshooting

### Error: "Caused by: java.net.ConnectException: Connection refused"

**Significado:** No puede conectar a PostgreSQL

**Solución:**
```bash
# Verificar que PostgreSQL está corriendo
pg_isready -h localhost -p 5432

# Si no funciona, reiniciar PostgreSQL
# Windows
net start postgresql-x64-15

# Linux
sudo service postgresql restart
```

### Error: "Column does not exist"

**Significado:** Nombre de columna incorrecto en BD

**Solución:**
```bash
# Recrear tablas
# En application.yml cambiar:
ddl-auto: create-drop  # Borra y recrea todas las tablas
# Ejecutar backend una vez
# Cambiar de vuelta a:
ddl-auto: update       # Actualiza sin borrar
```

### Error: "java.sql.SQLException: FATAL: role does not exist"

**Solución:**
```bash
# El usuario no existe. Crear usuario:
psql -U postgres -c "CREATE USER churninsight WITH PASSWORD 'churninsight123';"
```

### Error: "java.sql.SQLException: FATAL: database does not exist"

**Solución:**
```bash
# La base de datos no existe. Crearla:
psql -U postgres -c "CREATE DATABASE churninsight OWNER postgres;"
```

### Error: "Unable to build EntityManagerFactory"

**Significado:** Problema con Hibernate/JPA

**Solución:**
1. Verificar que `application.yml` está correcto
2. Verificar conectividad a BD
3. Limpiar y reconstruir:
```bash
mvn clean install
```

---

## 📈 Monitoreo

### Ver Logs

```bash
# Logs en tiempo real
tail -f logs/churninsight.log

# Últimas 100 líneas
tail -100 logs/churninsight.log

# Con grep (buscar)
grep "ERROR" logs/churninsight.log
```

### Actuator Endpoints

```bash
# Health check
http://localhost:8080/actuator/health

# Métricas
http://localhost:8080/actuator/metrics

# Info de la aplicación
http://localhost:8080/actuator/info

# Variables de entorno
http://localhost:8080/actuator/env
```

---

## 🔒 Seguridad

### NO HACER EN PRODUCCIÓN

❌ Dejar `show-sql: true` (muestra queries en logs)
❌ Usar `ddl-auto: create-drop` (borra datos)
❌ Contraseña hardcodeada
❌ CORS abierto a todos (`*`)

### Hacer en Producción

✅ Usar variables de entorno para secretos
✅ `ddl-auto: validate` (solo valida)
✅ CORS restringido a dominios conocidos
✅ HTTPS habilitado
✅ Authentication/Authorization
✅ Rate limiting

---

## 📦 Deployment

### A OCI Free Tier

```bash
# 1. Crear JAR
mvn clean package

# 2. Crear Dockerfile
# (Ver Dockerfile en root)

# 3. Push a Docker Registry
docker build -t churninsight-backend:1.0.0 .
docker tag churninsight-backend:1.0.0 ocir.io/tu-namespace/churninsight-backend:1.0.0
docker push ocir.io/tu-namespace/churninsight-backend:1.0.0

# 4. Desplegar en OCI
# (Usar OCI CLI o consola web)
```

---

## 📚 Estructura del Código

### Entity (Modelo de Datos)

```java
@Entity
@Table(name = "customers")
public class Customer {
    // Representa una fila en la BD
    // Cada atributo = una columna
}
```

### DTO (Data Transfer Object)

```java
public class CustomerDTO {
    // Datos que viajan entre frontend-backend
    // No expone detalles internos de la BD
}
```

### Repository (Acceso a BD)

```java
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // Métodos para consultar BD
    Customer findByCustomerId(String customerId);
}
```

### Service (Lógica de Negocio)

```java
@Service
public class CustomerService {
    // Contiene la lógica: procesar, validar, calcular
    // Usa Repository para acceder a datos
}
```

### Controller (API REST)

```java
@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    // Recibe peticiones HTTP
    // Llama a Service
    // Retorna respuesta
}
```

---

## 🎓 Flujo Completo de una Petición

```
1. Usuario hace clic en Frontend
   ↓
2. Frontend envía POST /api/customers
   ↓
3. Spring Router → CustomerController
   ↓
4. Controller llama → CustomerService
   ↓
5. Service procesa lógica
   ↓
6. Service llama → CustomerRepository
   ↓
7. Repository consulta → PostgreSQL
   ↓
8. BD retorna datos → Repository
   ↓
9. Repository → Service
   ↓
10. Service procesa resultado
   ↓
11. Service → Controller
   ↓
12. Controller convierte → JSON
   ↓
13. JSON respuesta → Frontend
   ↓
14. Frontend muestra en pantalla ✅
```

---

## ✨ Tips y Trucos

### Recargar automáticamente cambios

Agregar dependencia en pom.xml:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <scope>runtime</scope>
</dependency>
```

### Aumentar memoria para Maven

```bash
export MAVEN_OPTS="-Xmx1024m -XX:MaxPermSize=512m"
mvn clean install
```

### Ejecutar con más verbosidad

```bash
mvn clean install -X
```

### Crear Build optimizado

```bash
mvn clean package -DskipTests -U
```

---

## 📞 Soporte

Para problemas:
1. Revisar los logs
2. Consultar documentación oficial de Spring Boot
3. Ver stack overflow si es error común
4. Pedir ayuda al equipo

---

**¡Ahora estás listo para desarrollar! 🚀**
