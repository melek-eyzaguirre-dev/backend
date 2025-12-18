# Configuración PostgreSQL para ChurnInsight

## 🔐 Recuperar/Resetear Password de PostgreSQL

### Método 1: Editar pg_hba.conf (Más seguro)

1. **Localizar archivo pg_hba.conf:**
   ```
   # PostgreSQL 18 (Laragon):
   C:\laragon\bin\postgresql\postgresql-18\data\pg_hba.conf
   
   # PostgreSQL 17 (Local):
   C:\Program Files\PostgreSQL\17\data\pg_hba.conf
   ```

2. **Editar pg_hba.conf:**
   - Abrir como Administrador
   - Buscar estas líneas:
   ```
   # IPv4 local connections:
   host    all             all             127.0.0.1/32            scram-sha-256
   ```
   
   - Cambiar temporalmente `scram-sha-256` a `trust`:
   ```
   host    all             all             127.0.0.1/32            trust
   ```

3. **Reiniciar PostgreSQL:**
   
   **En Laragon:**
   - Abrir Laragon → Click derecho en PostgreSQL → Stop
   - Click derecho en PostgreSQL → Start
   
   **En Servicio Windows (PostgreSQL 17):**
   ```cmd
   # Ejecutar como Administrador
net stop postgresql-x64-17
   net start postgresql-x64-17
   ```

4. **Conectarse sin password:**
   ```cmd
   # PostgreSQL 18 (Laragon)
   cd C:\laragon\bin\postgresql\postgresql-18\bin
   psql-U postgres
   
   # PostgreSQL 17 (Local)
   psql -U postgres
   ```

5. **Cambiar password:**
   ```sql
   ALTER USER postgres WITH PASSWORD 'Z1*78&juv';
   \q
   ```

6. **IMPORTANTE: Revertir pg_hba.conf:**
   - Cambiar `trust` de vuelta a `scram-sha-256`
   - Reiniciar PostgreSQL nuevamente

### Método 2: Variable de Entorno (Temporal)

```cmd
set PGPASSWORD=Z1*78&juv
psql -U postgres
```

## 🎯 Crear Usuario y Base de Datos para ChurnInsight

```sql
-- Conectarse como postgres
psql -U postgres

-- Crear base de datos
CREATE DATABASE churninsight;

-- Crear usuario con password seguro
CREATE USER churninsight WITH PASSWORD 'Churn2024!Secure';

-- Otorgar todos los privilegios
GRANT ALL PRIVILEGES ON DATABASE churninsight TO churninsight;

-- Conectarse a la base de datos
\c churninsight

-- Otorgar permisos en el esquema public
GRANT ALL ON SCHEMA public TO churninsight;
GRANT ALL ON ALL TABLES IN SCHEMA public TO churninsight;
GRANT ALL ON ALL SEQUENCES IN SCHEMA public TO churninsight;
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO churninsight;
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO churninsight;

-- Verificar
\du
\l
```

## ⚙️ Configurar application.properties

Archivo: `backend/src/main/resources/application.properties`

```properties
# PostgreSQL 18 (Laragon) - Puerto 5432
spring.datasource.url=jdbc:postgresql://localhost:5432/churninsight
spring.datasource.username=churninsight
spring.datasource.password=Churn2024!Secure

# O si usas PostgreSQL 17 local con otro puerto:
# spring.datasource.url=jdbc:postgresql://localhost:5433/churninsight
```
   
## 🔍 Verificar Conexión

```cmd
# Desde cmd
psql -U churninsight -d churninsight
# Password: Churn2024!Secure

# Una vez dentro:
\dt
# Debería mostrar las tablas después de que Spring Boot inicie
```

## 📊 Verificar Puerto de PostgreSQL

```cmd
# Ver servicios PostgreSQL activos
netstat -ano | findstr :5432
netstat -ano | findstr :5433

# Si Laragon usa otro puerto, verificar en:
# Laragon → PostgreSQL → Settings → Port
```

## 🚨 Troubleshooting

### Error: "password authentication failed"
- Verificar que usaste el password correcto al crear el usuario
- Verificar pg_hba.conf tiene `scram-sha-256` (no `trust`)

### Error: "database does not exist"
- Crear la base de datos primero: `CREATE DATABASE churninsight;`

### Error: "could not connect to server"
- Verificar que PostgreSQL esté corriendo
- En Laragon: Menu → PostgreSQL → Start
- Verificar puerto correcto (5432 o 5433)

### Múltiples versiones de PostgreSQL
Si tienes PostgreSQL 17 y 18:
- Usa solo UNA para el proyecto
- Recomiendo: **PostgreSQL 18 de Laragon** (más fácil de gestionar)
- Detén PostgreSQL 17 si está corriendo:
  ```cmd
  net stop postgresql-x64-17
  ```
