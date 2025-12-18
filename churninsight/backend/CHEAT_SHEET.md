# 🚀 Cheat Sheet - Backend ChurnInsight

> Referencia rápida para desarrolladores - Copiar y pegar comandos

---

## ⚡ Comandos Esenciales

### Inicio Rápido

```bash
# 1. Clonar/Navegar al proyecto
cd e:\proyectos\alura\hacakton\churninsight\backend

# 2. Descargar dependencias
mvn clean install

# 3. Iniciar backend
mvn spring-boot:run

# 4. Verificar (otra terminal)
curl http://localhost:8080/api/swagger-ui.html
```

### Maven Útiles

```bash
# Compilar sin ejecutar
mvn clean compile

# Ejecutar tests
mvn test

# Build JAR
mvn clean package

# Skip tests
mvn clean package -DskipTests

# Build y ejecutar directamente
mvn spring-boot:run

# Con puerto diferente
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"

# Limpiar
mvn clean

# Ver dependencias
mvn dependency:tree
```

### PostgreSQL

```bash
# Conectar a BD
psql -U postgres churninsight

# Listar tablas
\dt

# Ver estructura tabla
\d+ customers

# Ejecutar SQL
SELECT * FROM customers LIMIT 10;

# Contar registros
SELECT COUNT(*) FROM customers;

# Salir
\q

# Backup
pg_dump -U postgres churninsight > backup.sql

# Restore
psql -U postgres churninsight < backup.sql
```

### Redis

```bash
# Conectar a Redis
redis-cli

# Ver todas las claves
KEYS *

# Ver valor de clave
GET nombre_clave

# Borrar caché
FLUSHDB

# Monitor
MONITOR

# Salir
EXIT
```

---

## 🎯 Patrones de Código

### Entity

```java
@Entity
@Table(name = "tabla")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MiEntidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nombre;
    
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
```

### Repository

```java
@Repository
public interface MiRepository extends JpaRepository<MiEntidad, Long> {
    // Custom queries aquí
    @Query("SELECT m FROM MiEntidad m WHERE m.estado = :estado")
    List<MiEntidad> findByEstado(@Param("estado") String estado);
}
```

### Service

```java
@Service
@Slf4j
@RequiredArgsConstructor
public class MiService {
    
    private final MiRepository repository;
    
    public List<MiEntidad> getAll() {
        log.info("Obteniendo todos");
        return repository.findAll();
    }
    
    @Transactional
    public MiEntidad save(MiEntidad entidad) {
        log.info("Guardando: {}", entidad);
        return repository.save(entidad);
    }
}
```

### Controller

```java
@RestController
@RequestMapping("/api/mi-entidad")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "MiEntidad")
public class MiController {
    
    private final MiService service;
    
    @GetMapping
    @Operation(summary = "Obtener todos")
    public ResponseEntity<List<MiEntidad>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
    
    @PostMapping
    @Operation(summary = "Crear")
    public ResponseEntity<MiEntidad> create(@Valid @RequestBody MiEntidad entidad) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.save(entidad));
    }
}
```

### DTO

```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MiDTO {
    @NotBlank(message = "Campo requerido")
    private String nombre;
    
    @NotNull
    @Min(value = 0)
    private Integer edad;
}
```

### Exception Handler

```java
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            EntityNotFoundException e) {
        log.error("Entity not found: {}", e.getMessage());
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponse("NOT_FOUND", e.getMessage()));
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException e) {
        String message = e.getBindingResult()
            .getAllErrors()
            .get(0)
            .getDefaultMessage();
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(new ErrorResponse("VALIDATION_ERROR", message));
    }
}
```

---

## 📊 SQL Queries Comunes

```sql
-- Contar clientes por churn
SELECT churn, COUNT(*) as count FROM customers GROUP BY churn;

-- Clientes con alto riesgo (probabilidad > 0.7)
SELECT c.customer_id, c.monthly_charges, p.churn_probability 
FROM customers c 
JOIN predictions p ON c.id = p.customer_id 
WHERE p.churn_probability > 0.7 
ORDER BY p.churn_probability DESC;

-- Promedio de antiguedad por género
SELECT gender, AVG(tenure) as avg_tenure FROM customers GROUP BY gender;

-- Clientes que se fueron
SELECT * FROM customers WHERE churn = 'Yes' LIMIT 20;

-- Tendencia de churn por contrato
SELECT contract, churn, COUNT(*) 
FROM customers 
GROUP BY contract, churn 
ORDER BY contract;

-- Top 10 clientes con mayor gasto
SELECT customer_id, total_charges 
FROM customers 
ORDER BY total_charges DESC 
LIMIT 10;

-- Clientes activos con poco tiempo
SELECT * FROM customers 
WHERE churn = 'No' AND tenure < 6 
ORDER BY tenure;

-- Predicciones recientes
SELECT c.customer_id, p.churn_probability, p.created_at 
FROM predictions p 
JOIN customers c ON p.customer_id = c.customer_id 
ORDER BY p.created_at DESC 
LIMIT 20;
```

---

## 🔧 Troubleshooting Rápido

| Problema | Solución |
|----------|----------|
| Port 8080 en uso | `mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"` |
| Cannot connect DB | `pg_isready -h localhost -p 5432` |
| Column not found | Verificar nombres en `application.yml` |
| Dependency conflicts | `mvn dependency:tree \| grep nombre` |
| Build fails | `mvn clean install -U` |
| Tests fail | `mvn clean test` |
| Caché issue | `redis-cli FLUSHDB` |
| Slow queries | Agregar índices en BD |
| Out of memory | Aumentar `MAVEN_OPTS="-Xmx1024m"` |

---

## 🐳 Docker Quick Commands

```bash
# Build imagen
docker build -t churninsight-backend:latest .

# Ejecutar contenedor
docker run -p 8080:8080 churninsight-backend:latest

# Con BD conectada
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/churninsight \
  -e SPRING_DATASOURCE_PASSWORD=password \
  churninsight-backend:latest

# Docker Compose
docker-compose up -d

# Ver logs
docker logs nombre-contenedor

# Entrar a contenedor
docker exec -it nombre-contenedor /bin/bash
```

---

## 📋 Checklist Antes de Commit

```bash
# 1. Tests pasando
mvn test ✅

# 2. Build exitoso
mvn clean package ✅

# 3. Sin warnings importantes
mvn clean compile 2>&1 | grep -i warning ✅

# 4. Código formateado
# (Depende del formatter configurado)

# 5. Comentarios en código complejo ✅

# 6. No hay hardcoded passwords ✅

# 7. Logs apropiados ✅

# 8. Error handling completo ✅

# 9. Validaciones en inputs ✅

# 10. Tests con Good coverage ✅
```

---

## 🔌 Llamadas HTTP Comunes

### Con curl

```bash
# GET - Obtener todos
curl http://localhost:8080/api/customers

# GET - Con paginación
curl "http://localhost:8080/api/customers?page=0&size=10&sort=-createdAt"

# GET - Por ID
curl http://localhost:8080/api/customers/7590-VHVEG

# POST - Crear predicción
curl -X POST http://localhost:8080/api/predictions \
  -H "Content-Type: application/json" \
  -d '{
    "customerId":"7590-VHVEG",
    "tenure":24,
    "monthlyCharges":65.50
  }'

# POST - Import CSV
curl -X POST http://localhost:8080/api/customers/import \
  -F "file=@dataset/telco-churn.csv"

# DELETE
curl -X DELETE http://localhost:8080/api/customers/1

# PUT - Actualizar
curl -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"nombre":"nuevo"}'
```

### Con Postman

1. Crear collection "ChurnInsight"
2. GET request: `{{baseUrl}}/api/customers`
3. Agregar variable: `baseUrl = http://localhost:8080`
4. Pre-script: Logging, etc
5. Post-script: Assertions

---

## 📝 Logging Niveles

```java
@Slf4j
public class MiClase {
    
    // DEBUG - Detalles para debugging
    log.debug("Valor de variable: {}", variable);
    
    // INFO - Información importante
    log.info("Usuario {} accedió", userId);
    
    // WARN - Advertencias
    log.warn("Caché lleno: {}", cacheSize);
    
    // ERROR - Errores
    log.error("Falló la conexión", exception);
}
```

---

## 🎨 Anotaciones Frecuentes

```java
@RestController           // Controlador REST
@RequestMapping           // Mapeo de ruta
@GetMapping              // Mapeo GET
@PostMapping             // Mapeo POST
@PutMapping              // Mapeo PUT
@DeleteMapping           // Mapeo DELETE

@Entity                  // JPA Entity
@Table                   // Nombre tabla
@Column                  // Columna BD
@Id                      // Primary Key
@GeneratedValue          // Auto-increment
@OneToMany               // Relación 1-N
@ManyToOne               // Relación N-1

@Service                 // Servicio
@Repository              // Repositorio
@Component               // Componente Spring
@Autowired               // Inyección de dependencias
@RequiredArgsConstructor // Constructor con fields final

@Valid                   // Validar objeto
@NotNull                 // No puede ser null
@NotBlank                // No puede estar vacío
@Min(value)              // Mínimo valor
@Max(value)              // Máximo valor
@Email                   // Formato email

@Transactional           // Transacción DB
@Cacheable               // Cachear resultado
@CacheEvict              // Limpiar caché

@Slf4j                   // Logger automático
@Data                    // Getters/setters/toString
@Builder                 // Patrón Builder
@NoArgsConstructor       // Constructor vacío
```

---

## 🌐 URLs Importantes

| URL | Descripción |
|-----|------------|
| http://localhost:8080/api/swagger-ui.html | Documentación API |
| http://localhost:8080/api/v3/api-docs | OpenAPI JSON |
| http://localhost:8080/actuator | Actuator endpoints |
| http://localhost:8080/actuator/health | Health check |
| http://localhost:8080/actuator/metrics | Métricas |
| http://localhost:5432 | PostgreSQL |
| http://localhost:6379 | Redis |
| http://localhost:3000 | Frontend (Next.js) |
| http://localhost:8000 | ML Service (FastAPI) |

---

## 📚 Recursos Rápidos

```bash
# Spring Boot Docs
https://docs.spring.io/spring-boot/

# Spring Data JPA
https://docs.spring.io/spring-data/jpa/docs/

# PostgreSQL Docs
https://www.postgresql.org/docs/current/

# Redis Commands
https://redis.io/commands/

# Postman Learning
https://learning.postman.com/

# Swagger/OpenAPI
https://swagger.io/

# Maven Central
https://mvnrepository.com/
```

---

## 💡 Tips Avanzados

```bash
# Ejecutar con debug mode
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug"

# Perfil diferente
mvn clean install -Pproduction

# Con propiedades externas
mvn spring-boot:run --spring.config.location=file:///path/application.yml

# Ver árbol de dependencias
mvn dependency:tree

# Actualizar todas las dependencias
mvn versions:use-latest-releases

# Generar reporte de tests
mvn test jacoco:report

# FindBugs análisis
mvn spotbugs:check

# Linter
mvn checkstyle:check
```

---

## 🎯 Próximas Tareas

- [ ] Completar CustomerService
- [ ] Completar PredictionService  
- [ ] Implementar CSV Importer
- [ ] Integrar ML Service
- [ ] Crear Global Exception Handler
- [ ] Tests unitarios
- [ ] Tests de integración
- [ ] Docker build
- [ ] Deploy a producción

---

**Última actualización:** 18 de diciembre de 2025

**Próxima actualización:** Después de completar Semana 2
