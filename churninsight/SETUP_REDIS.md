# Configuración Redis en Laragon

## 🚀 Instalar Redis en Laragon

### Opción 1: Usar Redis de Laragon (Recomendado)

1. **Verificar si Redis está disponible en Laragon:**
   - Abrir Laragon
   - Menu → Quick add → Redis
   - Si aparece, hacer click para instalar

2. **Iniciar Redis:**
   - En Laragon: Click en "Start All"
   - O click derecho en Redis → Start

3. **Verificar que Redis está corriendo:**
   ```cmd
   # Desde cmd
   redis-cli ping
   # Debería responder: PONG
   ```

### Opción 2: Instalar Redis manualmente

Redis oficial no tiene versión para Windows. Opciones:

**A. Usar Memurai (Redis para Windows):**
1. Descargar: https://www.memurai.com/get-memurai
2. Instalar como servicio
3. Iniciar servicio

**B. Usar WSL2 (Windows Subsystem for Linux):**
```bash
# En WSL2
sudo apt update
sudo apt install redis-server
sudo service redis-server start
redis-cli ping
```

**C. Usar Docker (Más profesional):**
```bash
docker run -d --name redis -p 6379:6379 redis:7-alpine
```

## ⚙️ Configurar Redis en Spring Boot

Archivo: `backend/src/main/resources/application.properties`

```properties
# Redis Configuration
spring.data.redis.host=localhost
spring.data.redis.port=6379
spring.data.redis.password=
spring.data.redis.timeout=60000

# Redis Cache Configuration
spring.cache.type=redis
spring.cache.redis.time-to-live=600000
```

## 🧪 Probar Conexión Redis

```cmd
# Conectarse a Redis
redis-cli

# Dentro de redis-cli:
PING
# Debería responder: PONG

SET test "Hello Redis"
GET test
# Debería mostrar: "Hello Redis"

# Salir
exit
```

## 🔧 Alternativa: Desactivar Redis (Si tienes problemas)

Si Redis causa problemas y no lo necesitas inmediatamente:

### 1. Comentar dependencia en pom.xml:

```xml
<!-- Comentar temporalmente Redis -->
<!-- 
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>
-->
```

### 2. Comentar configuración en application.properties:

```properties
# Redis - Desactivado temporalmente
#spring.data.redis.host=localhost
#spring.data.redis.port=6379
```

### 3. Recompilar:
```bash
mvnw17.bat clean compile
```

## 📊 Monitorear Redis

```cmd
# Ver estadísticas en tiempo real
redis-cli --stat

# Ver logs
redis-cli monitor

# Ver configuración
redis-cli CONFIG GET "*"

# Ver memoria usada
redis-cli INFO memory
```

## 🎯 Para el Hackathon

### Si usas Redis (Recomendado para proyecto profesional):
- ✅ Mejora performance con caché
- ✅ Muestra arquitectura moderna
- ✅ Impresiona a los jueces

### Si NO usas Redis (OK para MVP):
- ✅ Simplifica deployment
- ✅ Menos dependencias
- ✅ Funciona igual pero sin caché

**Recomendación:** Usa Docker Redis para el hackathon (más profesional):

```yaml
# docker-compose.yml
version: '3.8'
services:
  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"
    volumes:
      - redis-data:/data

volumes:
  redis-data:
```

```bash
docker-compose up -d redis
```

## 🚨 Troubleshooting

### Error: "Connection refused"
- Verificar que Redis esté corriendo
- Verificar puerto 6379 no esté bloqueado
- Probar: `telnet localhost 6379`

### Error: "redis-cli no reconocido"
- Agregar Redis al PATH de Windows
- O usar ruta completa: `C:\laragon\bin\redis\redis-cli.exe`

### Laragon no muestra Redis
- Descargar Redis port para Windows separadamente
- O usar Docker (más recomendado)
