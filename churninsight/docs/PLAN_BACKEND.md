# 📋 Plan de Desarrollo - Backend ChurnInsight

> Plan DETALLADO con cronograma, tareas y clases necesarias

---

## 🎯 Objetivo General

Crear un Backend REST API robusto, escalable y profesional usando Spring Boot 3 que:
- ✅ Gestione información de clientes
- ✅ Realice predicciones de churn
- ✅ Integre con ML Service (FastAPI)
- ✅ Persista en PostgreSQL
- ✅ Implemente caché con Redis
- ✅ Tenga documentación automática (Swagger)

---

## 📊 Stack Tecnológico

| Componente | Tecnología | Versión | Propósito |
|-----------|-----------|---------|----------|
| Framework | Spring Boot | 3.2.0 | API REST |
| ORM | Hibernate/JPA | 6.0+ | Mapeo a BD |
| BD | PostgreSQL | 15+ | Persistencia |
| Caché | Redis | 7+ | Performance |
| Validación | Bean Validation | 3.0 | Integridad datos |
| Documentación | Springdoc/Swagger | 2.0 | API docs |
| Logging | SLF4J | Latest | Trazabilidad |
| Testing | JUnit 5 + Mockito | Latest | Calidad |
| Build | Maven | 3.8+ | Empaquetado |

---

## 📅 Cronograma

### Semana 1 (17-22 Dic): Setup & Estructura

#### 🎯 Objetivo
Preparar ambiente y estructura base del backend

#### ✅ Tareas

| ID | Tarea | Estado | Responsable | Deadline |
|----|-------|--------|------------|----------|
| T1.1 | Crear proyecto Maven base | ✅ HECHO | Backend Dev | 18 Dic |
| T1.2 | Configurar application.yml | ✅ HECHO | Backend Dev | 18 Dic |
| T1.3 | Crear estructura de carpetas | ✅ HECHO | Backend Dev | 18 Dic |
| T1.4 | Agregar dependencias pom.xml | ✅ HECHO | Backend Dev | 18 Dic |
| T1.5 | Crear Entidad Customer | ✅ HECHO | Backend Dev | 19 Dic |
| T1.6 | Crear Entidad Prediction | ✅ HECHO | Backend Dev | 19 Dic |
| T1.7 | Crear DTOs base | ✅ HECHO | Backend Dev | 20 Dic |
| T1.8 | Setup PostgreSQL local | 🔄 EN CURSO | Backend Dev | 20 Dic |
| T1.9 | Crear documentación usuario | ✅ HECHO | Tech Writer | 21 Dic |
| T1.10 | Crear documentación técnica | ✅ HECHO | Tech Writer | 21 Dic |

#### 🏗️ Clases a Crear

**Entidades (Entity Layer)**
```
entity/
├── Customer.java          ✅ HECHO
├── Prediction.java        ✅ HECHO
└── AuditEntity.java       (Base para auditoría)
```

**DTOs (Data Transfer Layer)**
```
dto/
├── CustomerDTO.java                ✅ HECHO
├── PredictionDTO.java              ✅ HECHO
├── PredictionRequestDTO.java       ✅ HECHO
└── ResponseDTO.java                (Respuesta genérica)
```

#### 📋 Archivos de Configuración

- ✅ `pom.xml` - Dependencias Maven
- ✅ `application.yml` - Configuración Spring
- 🔄 `.env` - Variables de entorno
- 📝 `Dockerfile` - Containerización

---

### Semana 2 (23-29 Dic): Repositories & Services

#### 🎯 Objetivo
Implementar capa de acceso a datos y lógica de negocio

#### ✅ Tareas

| ID | Tarea | Estado | Dificultad | Horas Est. |
|----|-------|--------|-----------|-----------|
| T2.1 | Crear CustomerRepository | ⏳ PENDIENTE | 🟢 Fácil | 1 |
| T2.2 | Crear PredictionRepository | ⏳ PENDIENTE | 🟢 Fácil | 1 |
| T2.3 | Crear CustomerService | ⏳ PENDIENTE | 🟠 Media | 3 |
| T2.4 | Crear PredictionService | ⏳ PENDIENTE | 🔴 Difícil | 4 |
| T2.5 | Integrar ML Service Client | ⏳ PENDIENTE | 🔴 Difícil | 3 |
| T2.6 | Implementar CSV Importer | ⏳ PENDIENTE | 🟠 Media | 2 |
| T2.7 | Crear validadores custom | ⏳ PENDIENTE | 🟢 Fácil | 2 |
| T2.8 | Escribir tests unitarios | ⏳ PENDIENTE | 🟠 Media | 3 |

#### 🏗️ Clases a Crear

**Repositories (Data Access)**
```
repository/
├── CustomerRepository.java
│   ├── findByCustomerId(String)
│   ├── findByChurn(String)
│   ├── findAll(Pageable)
│   └── countByChurn()
│
├── PredictionRepository.java
│   ├── findByCustomerId(String)
│   ├── findAll(Pageable)
│   └── countByChurnPrediction(Boolean)
│
└── CustomRepositories (Queries personalizadas)
```

**Services (Business Logic)**
```
service/
├── CustomerService.java
│   ├── getAllCustomers(Pageable)
│   ├── getCustomerById(String)
│   ├── importCustomersFromCSV(File)
│   ├── validateCustomerData(CustomerDTO)
│   └── getChurnStatistics()
│
└── PredictionService.java
    ├── predictChurn(PredictionRequestDTO)
    ├── getPredictionHistory(String customerId)
    ├── callMLService(CustomerData)
    ├── savePrediction(Prediction)
    └── getPredictionStatistics()
```

#### 📝 Código Ejemplo: CustomerRepository

```java
// repository/CustomerRepository.java

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    /**
     * Buscar cliente por ID único
     * 
     * @param customerId ID del cliente (ej: "7590-VHVEG")
     * @return Customer si existe, null si no
     * @throws EmptyResultDataAccessException si no existe
     */
    Customer findByCustomerId(String customerId);
    
    /**
     * Buscar todos los clientes con paginación
     * 
     * @param pageable Información de página (página, tamaño, ordenamiento)
     * @return Página de clientes
     */
    Page<Customer> findAll(Pageable pageable);
    
    /**
     * Contar clientes por estado de churn
     * 
     * @param churn "Yes" o "No"
     * @return Cantidad de clientes
     */
    long countByChurn(String churn);
    
    /**
     * Buscar clientes de un género específico
     * 
     * @param gender "Male" o "Female"
     * @param pageable Paginación
     * @return Página de clientes
     */
    Page<Customer> findByGender(String gender, Pageable pageable);
    
    /**
     * Buscar clientes por rango de antigüedad
     * 
     * @param minTenure Meses mínimos
     * @param maxTenure Meses máximos
     * @return Lista de clientes
     */
    @Query("SELECT c FROM Customer c WHERE c.tenure BETWEEN :min AND :max")
    List<Customer> findByTenureRange(@Param("min") Integer minTenure, 
                                      @Param("max") Integer maxTenure);
}
```

#### 📝 Código Ejemplo: CustomerService

```java
// service/CustomerService.java

@Service
@Slf4j  // Logger automático
@RequiredArgsConstructor  // Constructor con inyección
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CSVParser csvParser;
    private final CustomerValidator validator;
    private final CacheManager cacheManager;

    /**
     * Obtener todos los clientes con paginación
     * 
     * Logica:
     * 1. Crear PageRequest con número, tamaño y ordenamiento
     * 2. Llamar al repository
     * 3. Log de acceso
     * 4. Retornar página
     * 
     * @param page Número de página (0-indexed)
     * @param size Cantidad por página
     * @param sort Campo para ordenar
     * @return Page<Customer>
     */
    public Page<Customer> getAllCustomers(int page, int size, String sort) {
        log.info("Obteniendo clientes - page: {}, size: {}", page, size);
        
        Sort.Direction direction = Sort.Direction.ASC;
        if (sort.startsWith("-")) {
            direction = Sort.Direction.DESC;
            sort = sort.substring(1);
        }
        
        PageRequest pageRequest = PageRequest.of(
            page, 
            size, 
            Sort.by(direction, sort)
        );
        
        return customerRepository.findAll(pageRequest);
    }

    /**
     * Obtener cliente por ID
     * 
     * Incluye:
     * - Búsqueda en BD
     * - Manejo de excepciones
     * - Logging
     * 
     * @param customerId ID del cliente
     * @return Customer encontrado
     * @throws CustomerNotFoundException si no existe
     */
    public Customer getCustomerById(String customerId) {
        log.debug("Buscando cliente: {}", customerId);
        
        Customer customer = customerRepository.findByCustomerId(customerId);
        
        if (customer == null) {
            log.warn("Cliente no encontrado: {}", customerId);
            throw new CustomerNotFoundException(
                "Cliente " + customerId + " no encontrado"
            );
        }
        
        log.debug("Cliente encontrado: {}", customer);
        return customer;
    }

    /**
     * Importar clientes desde archivo CSV
     * 
     * Proceso:
     * 1. Parsear CSV
     * 2. Validar datos
     * 3. Transformar a entidades
     * 4. Guardar en BD por lotes
     * 5. Invalidar caché
     * 
     * @param file Archivo CSV
     * @return ImportResult con estadísticas
     * @throws CSVParseException si hay error al leer
     */
    @Transactional
    public ImportResult importCustomersFromCSV(MultipartFile file) {
        log.info("Iniciando importación de CSV: {}", file.getOriginalFilename());
        
        ImportResult result = new ImportResult();
        
        try {
            // Parsear CSV
            List<Map<String, String>> records = csvParser.parse(file);
            result.setTotalRecords(records.size());
            
            List<Customer> customersToSave = new ArrayList<>();
            
            // Procesar cada fila
            for (Map<String, String> record : records) {
                try {
                    // Validar
                    validator.validate(record);
                    
                    // Convertir a entidad
                    Customer customer = convertToEntity(record);
                    customersToSave.add(customer);
                    result.incrementSuccessful();
                    
                } catch (ValidationException e) {
                    log.warn("Fila inválida: {}", e.getMessage());
                    result.addError(record, e.getMessage());
                }
            }
            
            // Guardar en lotes para mejor performance
            if (!customersToSave.isEmpty()) {
                customerRepository.saveAll(customersToSave);
                log.info("Guardados {} clientes", customersToSave.size());
            }
            
            // Invalidar caché
            cacheManager.getCache("customers").clear();
            
            result.setStatus(ImportStatus.SUCCESS);
            log.info("Importación completada: {}", result);
            
        } catch (Exception e) {
            log.error("Error en importación", e);
            result.setStatus(ImportStatus.FAILED);
            result.setErrorMessage(e.getMessage());
        }
        
        return result;
    }

    /**
     * Obtener estadísticas de churn
     * 
     * @return Objeto con métricas
     */
    public ChurnStatistics getChurnStatistics() {
        log.info("Calculando estadísticas de churn");
        
        long totalCustomers = customerRepository.count();
        long churnedCustomers = customerRepository.countByChurn("Yes");
        long activeCustomers = customerRepository.countByChurn("No");
        
        double churnRate = (double) churnedCustomers / totalCustomers * 100;
        
        return ChurnStatistics.builder()
            .totalCustomers(totalCustomers)
            .churnedCustomers(churnedCustomers)
            .activeCustomers(activeCustomers)
            .churnRate(churnRate)
            .build();
    }

    /**
     * Convertir mapa CSV a entidad Customer
     * 
     * @param record Mapa de datos del CSV
     * @return Customer
     */
    private Customer convertToEntity(Map<String, String> record) {
        return Customer.builder()
            .customerId(record.get("customerID"))
            .gender(record.get("gender"))
            .seniorCitizen(Integer.parseInt(record.get("SeniorCitizen")))
            .partner(record.get("Partner"))
            .dependents(record.get("Dependents"))
            .tenure(Integer.parseInt(record.get("tenure")))
            .phoneService(record.get("PhoneService"))
            .internetService(record.get("InternetService"))
            .onlineSecurity(record.get("OnlineSecurity"))
            .onlineBackup(record.get("OnlineBackup"))
            .deviceProtection(record.get("DeviceProtection"))
            .techSupport(record.get("TechSupport"))
            .streamingTv(record.get("StreamingTV"))
            .streamingMovies(record.get("StreamingMovies"))
            .contract(record.get("Contract"))
            .paperlessBilling(record.get("PaperlessBilling"))
            .paymentMethod(record.get("PaymentMethod"))
            .monthlyCharges(new BigDecimal(record.get("MonthlyCharges")))
            .totalCharges(new BigDecimal(record.get("TotalCharges")))
            .churn(record.get("Churn"))
            .build();
    }
}
```

---

### Semana 3 (30 Dic - 5 Ene): Controllers & Integration

#### 🎯 Objetivo
Implementar REST API y integración con ML Service

#### ✅ Tareas

| ID | Tarea | Estado | Dificultad | Horas Est. |
|----|-------|--------|-----------|-----------|
| T3.1 | Crear CustomerController | ⏳ PENDIENTE | 🟠 Media | 2 |
| T3.2 | Crear PredictionController | ⏳ PENDIENTE | 🔴 Difícil | 3 |
| T3.3 | Integrar WebClient para ML Service | ⏳ PENDIENTE | 🔴 Difícil | 3 |
| T3.4 | Implementar Error Handling | ⏳ PENDIENTE | 🟠 Media | 2 |
| T3.5 | Crear excepciones personalizadas | ⏳ PENDIENTE | 🟢 Fácil | 1 |
| T3.6 | Configurar CORS | ⏳ PENDIENTE | 🟢 Fácil | 1 |
| T3.7 | Implementar validaciones | ⏳ PENDIENTE | 🟠 Media | 2 |

#### 🏗️ Endpoints REST

```
┌─────────────────────────────────────────────────────────┐
│              CUSTOMERCONTROLLER                          │
├─────────────────────────────────────────────────────────┤
│ GET    /api/customers                Get all            │
│ GET    /api/customers/{id}           Get by ID          │
│ GET    /api/customers/search         Search             │
│ POST   /api/customers/import         Import CSV         │
│ GET    /api/customers/stats/*        Estadísticas       │
└─────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────┐
│           PREDICTIONCONTROLLER                           │
├─────────────────────────────────────────────────────────┤
│ POST   /api/predictions              Predict churn      │
│ GET    /api/predictions              Get all            │
│ GET    /api/predictions/{id}         Get prediction     │
│ GET    /api/predictions/customer/{id} Get history       │
│ GET    /api/predictions/stats/*      Estadísticas       │
└─────────────────────────────────────────────────────────┘
```

#### 📝 Código Ejemplo: PredictionController

```java
// controller/PredictionController.java

@RestController
@RequestMapping("/api/predictions")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Predictions", description = "Predicciones de Churn")
public class PredictionController {

    private final PredictionService predictionService;
    private final PredictionMapper predictionMapper;

    /**
     * Realizar predicción de churn para un cliente
     * 
     * Flujo:
     * 1. Validar request
     * 2. Obtener datos del cliente
     * 3. Llamar ML Service
     * 4. Guardar predicción
     * 5. Retornar resultado
     * 
     * HTTP: POST /api/predictions
     * Content-Type: application/json
     * 
     * Request:
     * {
     *   "customerId": "7590-VHVEG",
     *   "tenure": 24,
     *   "monthlyCharges": 65.50,
     *   ...
     * }
     * 
     * Response:
     * {
     *   "id": "uuid-123",
     *   "customerId": "7590-VHVEG",
     *   "churnProbability": 0.35,
     *   "churnPrediction": false,
     *   "confidence": 0.92,
     *   "topFeatures": ["contract", "tenure", "charges"]
     * }
     * 
     * @param request Datos para predicción
     * @return Predicción realizada
     * @throws CustomerNotFoundException si cliente no existe
     * @throws MLServiceException si el ML Service falla
     */
    @PostMapping
    @Operation(
        summary = "Predecir churn",
        description = "Realiza una predicción de churn para un cliente"
    )
    @ApiResponse(responseCode = "200", description = "Predicción exitosa")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @ApiResponse(responseCode = "503", description = "ML Service no disponible")
    public ResponseEntity<PredictionDTO> predictChurn(
            @Valid @RequestBody PredictionRequestDTO request) {
        
        log.info("Nueva solicitud de predicción: {}", request.getCustomerId());
        
        try {
            Prediction prediction = predictionService.predictChurn(request);
            PredictionDTO response = predictionMapper.toDTO(prediction);
            
            log.info("Predicción completada: {}", prediction.getId());
            
            return ResponseEntity.ok(response);
            
        } catch (CustomerNotFoundException e) {
            log.warn("Cliente no encontrado: {}", request.getCustomerId());
            throw e;
        } catch (Exception e) {
            log.error("Error en predicción", e);
            throw new PredictionException("Error al realizar predicción", e);
        }
    }

    /**
     * Obtener todas las predicciones con paginación
     * 
     * Query params:
     * - page: número de página (0-indexed)
     * - size: registros por página
     * - sort: campo para ordenar (ej: "-createdAt")
     * 
     * @param pageable Información de paginación
     * @return Página de predicciones
     */
    @GetMapping
    @Operation(summary = "Listar predicciones")
    public ResponseEntity<Page<PredictionDTO>> getAllPredictions(
            @ParameterObject Pageable pageable) {
        
        log.debug("Obteniendo predicciones - page: {}, size: {}", 
                  pageable.getPageNumber(), pageable.getPageSize());
        
        Page<Prediction> predictions = predictionService.getAllPredictions(pageable);
        Page<PredictionDTO> response = predictions.map(predictionMapper::toDTO);
        
        return ResponseEntity.ok(response);
    }

    /**
     * Obtener predicción por ID
     * 
     * @param id ID de la predicción (UUID)
     * @return Predicción
     * @throws PredictionNotFoundException si no existe
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener predicción")
    public ResponseEntity<PredictionDTO> getPredictionById(
            @PathVariable String id) {
        
        log.debug("Buscando predicción: {}", id);
        
        Prediction prediction = predictionService.getPredictionById(id);
        PredictionDTO response = predictionMapper.toDTO(prediction);
        
        return ResponseEntity.ok(response);
    }

    /**
     * Obtener historial de predicciones para un cliente
     * 
     * @param customerId ID del cliente
     * @param pageable Paginación
     * @return Página con historial
     */
    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Historial de predicciones del cliente")
    public ResponseEntity<Page<PredictionDTO>> getPredictionHistory(
            @PathVariable String customerId,
            @ParameterObject Pageable pageable) {
        
        log.debug("Obteniendo historial: {}", customerId);
        
        Page<Prediction> history = predictionService
            .getPredictionHistory(customerId, pageable);
        Page<PredictionDTO> response = history.map(predictionMapper::toDTO);
        
        return ResponseEntity.ok(response);
    }

    /**
     * Estadísticas de predicciones
     * 
     * @return Objeto con estadísticas
     */
    @GetMapping("/stats/distribution")
    @Operation(summary = "Distribución de predicciones")
    public ResponseEntity<PredictionStatistics> getPredictionStats() {
        
        log.debug("Calculando estadísticas");
        
        PredictionStatistics stats = predictionService.getStatistics();
        
        return ResponseEntity.ok(stats);
    }
}
```

---

### Semana 4 (6-12 Ene): Testing & Optimization

#### 🎯 Objetivo
Asegurar calidad de código y performance

#### ✅ Tareas

| ID | Tarea | Estado | Dificultad | Horas Est. |
|----|-------|--------|-----------|-----------|
| T4.1 | Tests unitarios (Service) | ⏳ PENDIENTE | 🟠 Media | 3 |
| T4.2 | Tests de integración | ⏳ PENDIENTE | 🔴 Difícil | 4 |
| T4.3 | Tests E2E | ⏳ PENDIENTE | 🔴 Difícil | 3 |
| T4.4 | Implementar caché Redis | ⏳ PENDIENTE | 🟠 Media | 2 |
| T4.5 | Optimizar queries BD | ⏳ PENDIENTE | 🟠 Media | 2 |
| T4.6 | Análisis de cobertura | ⏳ PENDIENTE | 🟢 Fácil | 1 |
| T4.7 | Performance testing | ⏳ PENDIENTE | 🟠 Media | 2 |

#### 🧪 Estrategia de Testing

```
Unit Tests (Servicios)
  ├── CustomerService
  │   ├── getAllCustomers
  │   ├── getCustomerById
  │   └── importFromCSV
  │
  └── PredictionService
      ├── predictChurn
      ├── callMLService
      └── savePrediction

Integration Tests (API)
  ├── GET /api/customers
  ├── POST /api/predictions
  └── GET /api/predictions/{id}

E2E Tests (Flujo completo)
  └── Usuario → Frontend → Backend → BD → ML → Respuesta
```

---

### Semana 5 (13-26 Ene): Deploy & Documentation

#### 🎯 Objetivo
Desplegar en producción y documentar

#### ✅ Tareas

| ID | Tarea | Estado | Dificultad | Horas Est. |
|----|-------|--------|-----------|-----------|
| T5.1 | Crear Dockerfile | ⏳ PENDIENTE | 🟢 Fácil | 1 |
| T5.2 | Crear docker-compose.yml | ⏳ PENDIENTE | 🟠 Media | 2 |
| T5.3 | Deploy a OCI Free Tier | ⏳ PENDIENTE | 🔴 Difícil | 4 |
| T5.4 | Configurar CI/CD (GitHub Actions) | ⏳ PENDIENTE | 🔴 Difícil | 3 |
| T5.5 | Documentación de API (OpenAPI) | ⏳ PENDIENTE | 🟠 Media | 2 |
| T5.6 | Crear guía de deployment | ⏳ PENDIENTE | 🟠 Media | 2 |
| T5.7 | Testing en producción | ⏳ PENDIENTE | 🟠 Media | 2 |

---

## 📦 Estructura Final de Carpetas

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/churninsight/
│   │   │   ├── ChurninsightApplication.java      Main de Spring Boot
│   │   │   ├── config/                           Configuración
│   │   │   │   ├── WebConfig.java               CORS, WebClient
│   │   │   │   ├── CacheConfig.java             Redis
│   │   │   │   └── SecurityConfig.java          (Futuro)
│   │   │   ├── entity/                          Modelos JPA
│   │   │   │   ├── Customer.java                ✅
│   │   │   │   ├── Prediction.java              ✅
│   │   │   │   └── AuditEntity.java
│   │   │   ├── dto/                             Transfer Objects
│   │   │   │   ├── CustomerDTO.java             ✅
│   │   │   │   ├── PredictionDTO.java           ✅
│   │   │   │   ├── PredictionRequestDTO.java    ✅
│   │   │   │   └── ResponseDTO.java
│   │   │   ├── controller/                      REST Endpoints
│   │   │   │   ├── CustomerController.java      (Por completar)
│   │   │   │   └── PredictionController.java    (Por completar)
│   │   │   ├── service/                         Business Logic
│   │   │   │   ├── CustomerService.java         (Por completar)
│   │   │   │   └── PredictionService.java       (Por completar)
│   │   │   ├── repository/                      Data Access
│   │   │   │   ├── CustomerRepository.java
│   │   │   │   └── PredictionRepository.java
│   │   │   ├── exception/                       Excepciones
│   │   │   │   ├── ApiException.java
│   │   │   │   ├── CustomerNotFoundException.java
│   │   │   │   ├── PredictionException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── util/                            Utilidades
│   │   │   │   ├── CSVParser.java
│   │   │   │   ├── CustomerValidator.java
│   │   │   │   └── Constants.java
│   │   │   └── mapper/                          Conversión entidades-DTO
│   │   │       ├── CustomerMapper.java
│   │   │       └── PredictionMapper.java
│   │   └── resources/
│   │       ├── application.yml                  ✅ Config
│   │       ├── application-dev.yml
│   │       ├── application-prod.yml
│   │       └── data/
│   │           └── telco-churn.csv             📊 Dataset
│   └── test/
│       ├── java/com/churninsight/
│       │   ├── service/
│       │   ├── controller/
│       │   ├── repository/
│       │   └── util/
│       └── resources/
│           └── application-test.yml
├── pom.xml                                      ✅ Dependencias
├── Dockerfile                                   (Por crear)
├── .dockerignore                                (Por crear)
├── docker-compose.yml                          (Por crear)
├── README.md                                    ✅ Documentación
└── .gitignore
```

---

## 🔗 Integración con ML Service

### Flujo de Predicción

```
1. Usuario solicita predicción
   ↓
2. Backend recibe datos del cliente
   ↓
3. Backend valida datos
   ↓
4. Backend llama ML Service (FastAPI)
   ↓ POST http://ml-service:8000/api/predict
   {
     "customerId": "7590-VHVEG",
     "tenure": 24,
     "monthlyCharges": 65.50,
     ...
   }
   ↓
5. ML Service ejecuta modelo XGBoost
   ↓
6. ML Service retorna predicción
   {
     "churnProbability": 0.35,
     "churnPrediction": false,
     "confidence": 0.92,
     "topFeatures": ["contract", "tenure", ...]
   }
   ↓
7. Backend guarda en BD
   ↓
8. Backend retorna al cliente ✅
```

### Configuración

En `application.yml`:
```yaml
ml-service:
  url: http://localhost:8000
  timeout: 30s
  retry-attempts: 3
```

---

## 🧪 Criterios de Aceptación

### Para Completar Semana 2

- ✅ Repositories funcionando
- ✅ Services con lógica implementada
- ✅ CSV parser completamente funcional
- ✅ Tests unitarios con cobertura > 80%
- ✅ Conexión a PostgreSQL estable

### Para Completar Semana 3

- ✅ Todos los endpoints REST probados
- ✅ Integración con ML Service funcional
- ✅ Error handling completo
- ✅ Documentación Swagger actualizada
- ✅ CORS configurado correctamente

### Para Completar Semana 4

- ✅ Tests de integración implementados
- ✅ Redis caché funcional
- ✅ Queries optimizadas
- ✅ Cobertura de tests > 85%
- ✅ Load testing aprobado

### Para Completar Semana 5

- ✅ Docker funcionando
- ✅ Deployment a OCI exitoso
- ✅ CI/CD configurado
- ✅ Documentación completa
- ✅ Sistema en producción estable

---

## 🎯 Métricas de Éxito

| Métrica | Objetivo | Criterio |
|---------|----------|----------|
| Performance | Respuesta < 500ms | 95% de requests |
| Disponibilidad | 99.9% uptime | Máximo 45 min downtime/mes |
| Cobertura Tests | > 85% | Antes de release |
| Load Testing | 1000 req/s | Sin errores |
| API Response | Consistente | ± 10% variación |
| DB Queries | < 100ms | Para fetch 1000 registros |

---

## 📚 Referencias y Recursos

### Documentación
- [Spring Boot Official](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [PostgreSQL Docs](https://www.postgresql.org/docs/)
- [Redis Commands](https://redis.io/commands)

### Tutoriales
- Building RESTful Web Service with Spring Boot
- Spring Data JPA Tutorial
- PostgreSQL Best Practices

---

## ✨ Notas Importantes

- ✅ Agregar @Slf4j a todas las clases para logging
- ✅ Usar @Transactional para operaciones críticas
- ✅ Implementar paginación en todos los GET
- ✅ Documentar todos los endpoints con @Operation
- ✅ Validar siempre entrada con @Valid
- ✅ Manejar excepciones correctamente
- ✅ Usar nombres significativos en variables
- ✅ Escribir comentarios en lógica compleja

---

**Última actualización:** 18 de diciembre de 2025

**Creado por:** ChurnInsight Team

**Estado:** En Desarrollo ⏳
