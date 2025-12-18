# 🚀 Setup Completo ChurnInsight - Hackathon Ready

## 1️⃣ PostgreSQL con Laragon

### Iniciar PostgreSQL
1. Abrir **Laragon**
2. Click derecho → **PostgreSQL** → **Start**
3. Verificar estado: **Running ✅**

### Crear Base de Datos y Usuario

```bash
# En Laragon, click derecho → Terminal
# Luego ejecutar:
cd C:\laragon\bin\postgresql\postgresql-XX\bin
psql -U postgres

# En el prompt de PostgreSQL:
```

```sql
-- Crear base de datos
CREATE DATABASE churninsight;

-- Crear usuario
CREATE USER churninsight_user WITH PASSWORD 'ChurnInsight2024!';

-- Otorgar permisos
ALTER DATABASE churninsight OWNER TO churninsight_user;
GRANT ALL PRIVILEGES ON DATABASE churninsight TO churninsight_user;

-- Conectarse a la base
\c churninsight

-- Permisos en esquema
GRANT ALL ON SCHEMA public TO churninsight_user;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO churninsight_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO churninsight_user;

-- Verificar
\l

-- Salir
\q
```

### Probar Conexión

```bash
psql -U churninsight_user -d churninsight -h localhost
# Contraseña: ChurnInsight2024!
```

---

## 2️⃣ Redis con Laragon

### Opción A: Redis en Laragon (Si está disponible)
1. **Laragon** → Click derecho → **Redis** → **Start**
2. Verificar: **Redis (Running) ✅**

### Opción B: Desactivar Redis Temporalmente

Si no tienes Redis, puedes comentarlo en el backend:

**En `backend/pom.xml`:**
```xml
<!-- Comentar esta dependencia -->
<!--
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>
-->
```

**En `backend/src/main/resources/application.properties`:**
```properties
# Comentar estas líneas
# spring.data.redis.host=localhost
# spring.data.redis.port=6379
```

---

## 3️⃣ Actualizar application.properties del Backend

```bash
cd E:\proyectos\alura\hacakton\churninsight\backend\src\main\resources
```

Editar `application.properties`:

```properties
# PostgreSQL (Laragon)
spring.datasource.url=jdbc:postgresql://localhost:5432/churninsight
spring.datasource.username=churninsight_user
spring.datasource.password=ChurnInsight2024!
spring.datasource.driver-class-name=org.postgresql.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true

# Redis (comentar si no está disponible)
spring.data.redis.host=localhost
spring.data.redis.port=6379

# ML Service URL
ml.service.url=http://localhost:8000

# Server
server.port=8080

# Swagger
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html

# Logging
logging.level.com.churninsight=DEBUG
logging.level.org.springframework.web=INFO
```

---

## 4️⃣ Iniciar Backend

```bash
cd E:\proyectos\alura\hacakton\churninsight\backend

# Compilar
mvnw17.bat clean compile

# Ejecutar
mvnw17.bat spring-boot:run
```

**Verificar:**
- ✅ Ver: "Started ChurnInsightApplication"
- ✅ Abrir: http://localhost:8080/swagger-ui.html
- ✅ No errores de conexión PostgreSQL

---

## 5️⃣ Importar CSV

### Usando Swagger UI (Recomendado)

1. Abrir: http://localhost:8080/swagger-ui.html
2. Buscar: **customer-controller** → **POST /api/customers/import**
3. Click: **Try it out**
4. **Choose File:** `E:\proyectos\alura\hacakton\churninsight\dataset\archive\WA_Fn-UseC_-Telco-Customer-Churn.csv`
5. Click: **Execute**
6. Verificar respuesta: `"Successfully imported 7043 customers"`

### Verificar en PostgreSQL

```sql
-- Conectarse
psql -U churninsight_user -d churninsight -h localhost

-- Contar registros
SELECT COUNT(*) FROM customers;
-- Resultado: 7043

-- Ver datos
SELECT customer_id, gender, tenure, contract, churn FROM customers LIMIT 5;

-- Estadísticas
SELECT 
    COUNT(*) as total,
    SUM(CASE WHEN churn = 'Yes' THEN 1 ELSE 0 END) as churned,
    ROUND(AVG(monthly_charges), 2) as avg_monthly
FROM customers;
```

---

## 6️⃣ Configurar ML Service (FastAPI)

### Crear Estructura

```bash
cd E:\proyectos\alura\hacakton\churninsight
mkdir ml-service
cd ml-service
```

### Crear `requirements.txt`

```txt
fastapi==0.104.1
uvicorn[standard]==0.24.0
pydantic==2.5.0
numpy==1.26.2
```

### Instalar

```bash
# Crear entorno virtual
python -m venv venv

# Activar
venv\Scripts\activate

# Instalar
pip install -r requirements.txt
```

### Crear `main.py`

Archivo creado aparte con el código completo del servicio de ML.

### Iniciar ML Service

```bash
cd E:\proyectos\alura\hacakton\churninsight\ml-service
venv\Scripts\activate
uvicorn main:app --reload --port 8000
```

**Verificar:**
- ✅ http://localhost:8000
- ✅ http://localhost:8000/docs
- ✅ http://localhost:8000/health

---

## 7️⃣ Script de Demo para Hackathon

### Antes de Presentar (5 min)

```bash
# Terminal 1: ML Service
cd E:\proyectos\alura\hacakton\churninsight\ml-service
venv\Scripts\activate
uvicorn main:app --reload --port 8000

# Terminal 2: Backend
cd E:\proyectos\alura\hacakton\churninsight\backend
mvnw17.bat spring-boot:run
```

### Abrir en Navegador

1. http://localhost:8080/swagger-ui.html (Backend API)
2. http://localhost:8000/docs (ML API)
3. pgAdmin o DBeaver con conexión a BD

### Orden de Demo (15 min)

**1. Introducción (2 min)**
- Problema: Empresas pierden clientes sin saber por qué
- Solución: ChurnInsight predice quién abandonará

**2. Importar Datos (3 min)**
- Mostrar CSV (7,043 clientes)
- POST /api/customers/import
- Verificar en PostgreSQL

**3. Consultar Clientes (3 min)**
- GET /api/customers (listar)
- GET /api/customers/stats (estadísticas)
- GET /api/customers/cid/{customerId} (buscar uno)

**4. Predicción de Churn (5 min) ⭐**
- Seleccionar cliente activo
- POST /api/predictions (hacer predicción)
- Mostrar resultado:
  - Probabilidad de churn
  - Nivel de riesgo (HIGH/MEDIUM/LOW)
  - Top 3 factores que influyen
- GET /api/predictions/risk/HIGH (clientes en riesgo)

**5. Cierre (2 min)**
- Valor: Identificación temprana → Acción preventiva → Retención
- Próximos pasos: Dashboard, modelo avanzado, integración CRM

---

## 8️⃣ Checklist Pre-Presentación

### 1 Día Antes
- [ ] Probar demo completo 3 veces
- [ ] Verificar todas las dependencias
- [ ] Backup de BD con datos
- [ ] Preparar slides (opcional)

### 1 Hora Antes
- [ ] Cargar laptop
- [ ] Iniciar Laragon (PostgreSQL)
- [ ] Ejecutar demo 1 vez más
- [ ] Preparar agua 😊

### Durante
- [ ] Respirar profundo
- [ ] Hablar despacio
- [ ] Mostrar pasión
- [ ] Sonreír

---

## 🚨 Plan B (Si algo falla)

### PostgreSQL no conecta
- Verificar Laragon está corriendo
- Verificar puerto 5432 libre: `netstat -ano | findstr :5432`
- Usar H2 en memoria (cambiar en properties)

### ML Service falla
- Mostrar /health endpoint
- Explicar arquitectura de microservicios
- Continuar con datos mockeados

### Backend no inicia
- Verificar Java 17: `java -version`
- Ver logs en consola
- Tener screenshots de respaldo

---

## 💡 Tips para Impresionar

### Técnicos
- "Arquitectura de microservicios escalable"
- "API RESTful con documentación Swagger automática"
- "Separación de responsabilidades: Backend + ML Service"
- "Base de datos relacional optimizada con índices"

### De Negocio
- "Retener 1 cliente cuesta 5x menos que adquirir uno nuevo"
- "Reducción de 5% en churn = millones en revenue"
- "Predicción en tiempo real <100ms"
- "ROI positivo en 3-6 meses"

---

## 📦 Archivos a Entregar

```
churninsight/
├── backend/
├── ml-service/
├── dataset/
├── docs/
├── SETUP_COMPLETO_HACKATHON.md (este archivo)
├── DEMO_SCRIPT.md
└── README.md
```

---

## ✨ ¡Éxito en el Hackathon!

**Recuerda:**
- Sé auténtico
- Muestra pasión
- Disfruta el momento
- Ya hiciste un gran trabajo 🚀
