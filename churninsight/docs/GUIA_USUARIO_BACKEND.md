# 📘 Guía de Usuario - ChurnInsight Backend

> Una guía **FÁCIL Y CLARA** para entender cómo funciona el backend y cómo usarlo

---

## 🎯 ¿Qué es el Backend de ChurnInsight?

El backend es el "cerebro" de nuestra aplicación. Es como el corazón que bombea información:

- **Recibe** peticiones del frontend (la interfaz bonita que ves)
- **Procesa** la información de clientes
- **Consulta** la base de datos (donde guardamos todo)
- **Envía** predicciones del modelo ML
- **Devuelve** resultados

### En Términos Simples:
```
Usuario hace clic
      ↓
Frontend envía información
      ↓
Backend procesa
      ↓
Base de datos busca datos
      ↓
Modelo ML predice
      ↓
Backend organiza resultado
      ↓
Pantalla muestra predicción ✅
```

---

## 🚀 Para Empezar (Pasos Simples)

### Paso 1: Abre la Terminal

Abre tu terminal (Command Prompt, PowerShell o Bash)

### Paso 2: Navega a la Carpeta

```bash
# Entra a la carpeta del backend
cd e:\proyectos\alura\hacakton\churninsight\backend
```

### Paso 3: Descarga las Herramientas Necesarias

```bash
# Descarga todas las librerías que necesitamos
mvn clean install
```

Esto puede tardar 2-5 minutos. ☕

### Paso 4: Inicia el Servidor

```bash
# Arranca el backend
mvn spring-boot:run
```

¡Listo! Si ves algo como:
```
Started ChurninsightApplication in X.XXX seconds
```

**¡El backend está VIVO! 🎉**

---

## 📍 ¿Dónde está el Backend Ahora?

Abre tu navegador y ve a:

```
http://localhost:8080/api
```

## 📚 Ver la Documentación (Swagger UI)

Abre en tu navegador:

```
http://localhost:8080/api/swagger-ui.html
```

¡Verás todas las funciones disponibles de forma interactiva! 🎨

---

## 💾 La Base de Datos (PostgreSQL)

La base de datos es donde guardamos toda la información de los clientes.

### ¿Qué es PostgreSQL?

Es como un archivo Excel gigante, pero MUCHO más potente y seguro.

### Crear la Base de Datos

1. **Abre pgAdmin** (herramienta de PostgreSQL)
2. **Crea una nueva base de datos:**
   - Nombre: `churninsight`
   - Usuario: `postgres`
   - Contraseña: `password`

### Configuración en el Backend

El archivo `application.yml` dice al backend dónde encontrar la BD:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/churninsight
    username: postgres
    password: password
```

**¡Importante!** Cambiar `password` por tu contraseña real.

---

## 📊 Importar Datos del CSV

Tenemos un archivo CSV con datos de clientes: `WA_Fn-UseC_-Telco-Customer-Churn.csv`

### ¿Qué es un CSV?

Es un archivo Excel guardado en formato texto. Contiene filas y columnas de datos.

### Estructura del CSV

| Columna | Significado | Ejemplo |
|---------|------------|---------|
| `customerID` | ID único del cliente | 7590-VHVEG |
| `gender` | Género | Male |
| `tenure` | Meses como cliente | 24 |
| `MonthlyCharges` | Costo mensual | $65.50 |
| `TotalCharges` | Total pagado | $1,570.00 |
| `Churn` | ¿Se fue? | No |

### Importar el CSV al Backend

**Opción 1: Automáticamente al iniciar**

El backend puede cargar automáticamente el CSV. Simplemente:

1. Coloca el archivo en: `backend/dataset/telco-churn.csv`
2. Inicia el backend: `mvn spring-boot:run`
3. Irá a: `http://localhost:8080/api/customers/import`

**Opción 2: Manualmente por API**

```bash
# Subes el archivo por HTTP
curl -X POST http://localhost:8080/api/customers/import \
  -F "file=@dataset/WA_Fn-UseC_-Telco-Customer-Churn.csv"
```

---

## 🔌 Las Funciones principales (Endpoints)

Un **endpoint** es como un botón en la aplicación. Cada botón hace algo diferente.

### 1️⃣ Ver Todos los Clientes

**¿Qué hace?** Muestra una lista de todos los clientes

```bash
GET http://localhost:8080/api/customers
```

**Respuesta:**
```json
{
  "content": [
    {
      "id": 1,
      "customerId": "7590-VHVEG",
      "gender": "Male",
      "tenure": 24,
      "monthlyCharges": 65.50,
      "churn": "No"
    }
  ],
  "totalElements": 7043,
  "totalPages": 141
}
```

### 2️⃣ Ver UN Cliente por ID

**¿Qué hace?** Busca un cliente específico

```bash
GET http://localhost:8080/api/customers/7590-VHVEG
```

**Respuesta:**
```json
{
  "id": 1,
  "customerId": "7590-VHVEG",
  "gender": "Male",
  "seniorCitizen": 0,
  "tenure": 24,
  "monthlyCharges": 65.50,
  "totalCharges": 1570.00,
  "internetService": "Fiber optic",
  "contract": "Month-to-month",
  "churn": "No"
}
```

### 3️⃣ Hacer una Predicción

**¿Qué hace?** Predice si un cliente se irá o se quedará

```bash
POST http://localhost:8080/api/predictions

Body (JSON):
{
  "customerId": "7590-VHVEG",
  "tenure": 24,
  "monthlyCharges": 65.50,
  "totalCharges": 1570.00,
  "contract": "Month-to-month",
  "internetService": "Fiber optic"
}
```

**Respuesta:**
```json
{
  "id": "uuid-1234",
  "customerId": "7590-VHVEG",
  "churnProbability": 0.35,
  "churnPrediction": false,
  "confidence": 0.92,
  "topFeature1": "contract",
  "topFeature2": "tenure",
  "topFeature3": "monthlyCharges"
}
```

**¿Qué significa?**
- `churnProbability: 0.35` = 35% riesgo de irse
- `churnPrediction: false` = Predicción: **SE QUEDA** ✅
- `confidence: 0.92` = 92% confianza en el resultado

### 4️⃣ Ver Todas las Predicciones

```bash
GET http://localhost:8080/api/predictions
```

### 5️⃣ Estadísticas

**Clientes con Churn vs Sin Churn**

```bash
GET http://localhost:8080/api/predictions/stats/churn-distribution
```

---

## 🛠️ Estructura del Backend (Carpetas)

```
backend/
├── src/main/java/com/churninsight/
│   ├── entity/              👥 Datos (Customer, Prediction)
│   ├── dto/                 📦 Paquetes de datos
│   ├── controller/          🎮 Botones (endpoints)
│   ├── service/             ⚙️ Lógica (cómo funciona)
│   ├── repository/          💾 Conexión a BD
│   ├── exception/           ⚠️ Errores
│   └── util/                🔧 Utilidades
│
├── src/main/resources/
│   ├── application.yml      ⚙️ Configuración
│   └── data/
│       └── telco-churn.csv  📊 Datos
│
└── pom.xml                  📋 Dependencias

```

---

## 📝 Ejemplo Completo: Paso a Paso

### Misión: Predecir si un cliente se va a ir

**Paso 1:** El usuario llena un formulario en el frontend
```
Cliente: Juan
Contrato: Mes a mes
Tiempo con nosotros: 5 meses
Costo mensual: $45
```

**Paso 2:** Frontend envía esta información al backend
```
POST /api/predictions
{
  "customerId": "juan123",
  "tenure": 5,
  "monthlyCharges": 45.00,
  "contract": "Month-to-month"
}
```

**Paso 3:** Backend recibe, procesa y consulta el modelo ML
```
🔄 Procesando datos...
🔄 Consultando modelo ML...
🔄 Calculando confianza...
```

**Paso 4:** Backend devuelve la predicción
```json
{
  "churnPrediction": true,
  "churnProbability": 0.78,
  "confidence": 0.88,
  "mensaje": "⚠️ ALTO RIESGO: Este cliente tiene 78% de probabilidad de irse"
}
```

**Paso 5:** Frontend muestra en pantalla
```
⚠️ ALERTA: Alto riesgo de churn
Probabilidad: 78%
Confianza: 88%
Recomendación: Contactar al cliente urgentemente
```

---

## 🐛 Si Algo No Funciona

### Error: "Port 8080 already in use"

Significa que otro programa usa el puerto 8080.

**Solución:**
```bash
# Usar otro puerto
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

### Error: "Cannot connect to database"

Significa que PostgreSQL no está corriendo.

**Solución:**
1. Abre pgAdmin
2. Asegúrate que PostgreSQL esté iniciado
3. Verifica contraseña en `application.yml`

### Error: "CSV file not found"

El archivo CSV no está en la carpeta correcta.

**Solución:**
```bash
# Copia el archivo a:
backend/dataset/telco-churn.csv
```

### El backend está lento

**Soluciones:**
1. Agrega más memoria: `-Xmx1024m`
2. Verifica conexión a BD
3. Reinicia el servicio

---

## 📚 Archivos Importantes

| Archivo | ¿Para Qué? |
|---------|-----------|
| `application.yml` | Configuración (BD, puerto, etc) |
| `pom.xml` | Librerías descargadas |
| `Customer.java` | Estructura de cliente |
| `Prediction.java` | Estructura de predicción |
| `CustomerController.java` | Funciones de clientes |
| `PredictionController.java` | Funciones de predicciones |

---

## 🎓 Conceptos Clave Explicados

### REST API
Es un sistema donde tu app puede "hablar" con el backend de forma estándar.

- `GET` = Traer información
- `POST` = Enviar información
- `PUT` = Actualizar
- `DELETE` = Borrar

### JSON
Formato para enviar datos. Parece esto:
```json
{
  "nombre": "Juan",
  "edad": 30,
  "cliente": true
}
```

### Predicción
Cuando el modelo ML "adivina" si un cliente se irá o se quedará, basándose en sus datos pasados.

### Probabilidad vs Predicción
- **Probabilidad**: Un número del 0 al 100%
  - 0.35 = 35% riesgo
- **Predicción**: Sí o No
  - Si probabilidad > 0.5 = SÍ se irá
  - Si probabilidad ≤ 0.5 = NO se irá

---

## 🎯 Resumen Rápido

1. ✅ Inicia backend: `mvn spring-boot:run`
2. ✅ Abre: `http://localhost:8080/api/swagger-ui.html`
3. ✅ Importa CSV: `http://localhost:8080/api/customers/import`
4. ✅ Haz predicciones: `POST /api/predictions`
5. ✅ Ve resultados en el frontend

---

## 📞 ¿Preguntas?

Consulta los logs en la terminal donde iniciaste el backend. Ahí aparecen todos los detalles de lo que está ocurriendo.

**¡Ahora estás listo para usar el backend! 🚀**
