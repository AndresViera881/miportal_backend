# MiPortal Backend

Backend REST desarrollado con **Spring Boot 3.5** y **Java 25**, que expone los servicios del portal institucional de la Corporación GPF. Implementa **Clean Architecture** (puertos y adaptadores) con autenticación delegada a **Keycloak** mediante OAuth2/JWT.

---

## Tabla de contenidos

1. [Requisitos previos](#1-requisitos-previos)
2. [Clonar el repositorio](#2-clonar-el-repositorio)
3. [Configuración del entorno](#3-configuración-del-entorno)
4. [Levantar en local (sin Docker)](#4-levantar-en-local-sin-docker)
5. [Levantar con Docker](#5-levantar-con-docker)
6. [Perfiles disponibles](#6-perfiles-disponibles)
7. [Variables de entorno y propiedades clave](#7-variables-de-entorno-y-propiedades-clave)
8. [Estructura del proyecto](#8-estructura-del-proyecto)
9. [Solución de problemas comunes](#9-solución-de-problemas-comunes)

---

## 1. Requisitos previos

Antes de comenzar asegúrate de tener instalado lo siguiente:

| Herramienta | Versión mínima | Notas |
|---|---|---|
| JDK | 25 | Se recomienda [Eclipse Temurin 25](https://adoptium.net/) |
| Maven | 3.9+ | O usar el wrapper incluido `./mvnw` |
| Oracle Database | 10g+ | Base de datos `workflow` accesible desde tu máquina |
| Keycloak | 22+ | Con el realm `nuestroportal` configurado |
| Docker | 24+ | Solo si vas a levantar con contenedor |
| Git | cualquier | Para clonar el repo |

> **Java 25 + Lombok:** el `pom.xml` ya incluye la configuración especial con `--add-opens` necesaria para que Lombok funcione con Java 25. No necesitas configurar nada extra.

---

## 2. Clonar el repositorio

```bash
git clone https://github.com/<tu-org>/miportal_backend.git
cd miportal_backend
```

---

## 3. Configuración del entorno

### 3.1 Perfil activo

El archivo `src/main/resources/application.properties` define qué perfil se usa:

```properties
spring.profiles.active=dev
```

Cámbialo a `test` o `prod` según el entorno donde vayas a desplegar.

### 3.2 Crear tu archivo de configuración local

Los archivos de propiedades por perfil están en:

```
src/main/resources/
├── application.properties          ← define el perfil activo
├── application-dev.properties      ← configuración de desarrollo
├── application-test.properties     ← configuración de pruebas
└── application-prod.properties     ← configuración de producción
```

Para desarrollo local, edita `application-dev.properties` y ajusta los valores a tu entorno:

```properties
# ── Base de datos Oracle ──────────────────────────────────────────────
spring.datasource.url=jdbc:oracle:thin:@<HOST>:<PUERTO>:<SID>
spring.datasource.username=workflow
spring.datasource.password=<tu-password>
spring.datasource.driver-class-name=oracle.jdbc.driver.OracleDriver

# ── JPA / Hibernate ───────────────────────────────────────────────────
spring.jpa.show-sql=false
spring.jpa.database-platform=org.hibernate.community.dialect.Oracle10gDialect
spring.jpa.properties.hibernate.dialect=org.hibernate.community.dialect.Oracle10gDialect
spring.jpa.properties.hibernate.jdbc.batch_size=100

# ── Puerto del servidor ───────────────────────────────────────────────
server.port=8081

# ── Keycloak / OAuth2 ─────────────────────────────────────────────────
CLIENT_ID=nuestro-portal-backend
CLIENT_SECRET=<client-secret-de-keycloak>
REALM_NAME=nuestroportal
spring.security.oauth2.resourceserver.jwt.issuer-uri=https://<keycloak-host>/realms/nuestroportal
spring.security.oauth2.resourceserver.jwt.jwk-set-uri=https://<keycloak-host>/realms/nuestroportal/protocol/openid-connect/certs

# ── URLs de servicios externos ────────────────────────────────────────
URL_LOGIN=http://<host>:8081/auth/login
URLDOCTEMPLATER=http://<doc-service-host>:3300/document/create
URL_CLOSE_SESSION=http://<host>:8081/api/closeSessions/

# ── Logs ──────────────────────────────────────────────────────────────
logging.file.name=/data/apps/miportal/logs/miportal.log
```

> ⚠️ **Nunca subas al repositorio** los archivos de propiedades con contraseñas reales. Agrega `application-dev.properties` al `.gitignore` si manejas credenciales sensibles.

---

## 4. Levantar en local (sin Docker)

### Paso 1 — Compilar el proyecto

```bash
# Con el wrapper de Maven incluido (recomendado)
./mvnw clean install -DskipTests

# O con Maven instalado globalmente
mvn clean install -DskipTests
```

En Windows:
```cmd
mvnw.cmd clean install -DskipTests
```

Una compilación exitosa termina con:
```
[INFO] BUILD SUCCESS
```

### Paso 2 — Ejecutar la aplicación

```bash
./mvnw spring-boot:run
```

O ejecutar el JAR generado directamente:

```bash
java -jar target/miportal_backend-0.0.1-SNAPSHOT.jar
```

Para forzar un perfil específico en tiempo de ejecución:

```bash
java -jar target/miportal_backend-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
```

### Paso 3 — Verificar que levantó

La aplicación estará disponible en:

```
http://localhost:8081
```

Puedes hacer una petición de prueba a cualquier endpoint público, o revisar los logs en la consola para confirmar el arranque:

```
Started MiportalBackendApplication in X.XXX seconds
```

---

## 5. Levantar con Docker

### Paso 1 — Compilar el JAR primero

```bash
./mvnw clean package -DskipTests
```

### Paso 2 — Construir la imagen

```bash
docker build -t miportal-backend:latest .
```

### Paso 3 — Ejecutar el contenedor

```bash
docker run -d \
  --name miportal-backend \
  -p 8081:8081 \
  -e SPRING_PROFILES_ACTIVE=dev \
  miportal-backend:latest
```

Para pasar propiedades sensibles como variables de entorno sin tocar el JAR:

```bash
docker run -d \
  --name miportal-backend \
  -p 8081:8081 \
  -e SPRING_PROFILES_ACTIVE=dev \
  -e SPRING_DATASOURCE_URL=jdbc:oracle:thin:@<HOST>:1521:<SID> \
  -e SPRING_DATASOURCE_USERNAME=workflow \
  -e SPRING_DATASOURCE_PASSWORD=<password> \
  miportal-backend:latest
```

### Paso 4 — Ver logs del contenedor

```bash
docker logs -f miportal-backend
```

---

## 6. Perfiles disponibles

| Perfil | Archivo | Uso |
|---|---|---|
| `dev` | `application-dev.properties` | Desarrollo local, BD de desarrollo |
| `test` | `application-test.properties` | Ambiente de pruebas/QA |
| `prod` | `application-prod.properties` | Producción, BD RAC Oracle con failover |

El perfil de **producción** usa una conexión Oracle RAC con balanceo de carga y failover automático. El de **desarrollo** apunta directamente a una instancia Oracle por IP.

---

## 7. Variables de entorno y propiedades clave

| Propiedad | Descripción |
|---|---|
| `spring.datasource.url` | URL de conexión JDBC a Oracle |
| `spring.datasource.username` | Usuario de la base de datos |
| `spring.datasource.password` | Contraseña de la base de datos |
| `server.port` | Puerto HTTP (`8081` en dev, `8080` en prod) |
| `CLIENT_ID` | Client ID registrado en Keycloak |
| `CLIENT_SECRET` | Secret del cliente en Keycloak |
| `REALM_NAME` | Nombre del realm de Keycloak (`nuestroportal`) |
| `spring.security.oauth2.resourceserver.jwt.issuer-uri` | URL del issuer JWT de Keycloak |
| `spring.security.oauth2.resourceserver.jwt.jwk-set-uri` | URL del endpoint de claves públicas JWT |
| `URL_LOGIN` | Endpoint de autenticación |
| `URLDOCTEMPLATER` | Servicio generador de documentos |
| `URL_CLOSE_SESSION` | Endpoint de cierre de sesión |
| `logging.file.name` | Ruta del archivo de logs |

---

## 8. Estructura del proyecto

```
miportal_backend/
├── src/main/java/ec/gpf/adm/miportal_backend/
│   ├── MiportalBackendApplication.java     ← Clase principal Spring Boot
│   └── modules/                            ← Módulos por dominio (Clean Architecture)
│       ├── ab/                             ← Módulo Ahorros/Beneficios
│       ├── administracion/                 ← Módulo Administración
│       ├── administracionHome/             ← Módulo Home administrativo
│       ├── bpm/                            ← Módulo BPM (flujos de proceso)
│       └── redesHospitalarias/             ← Módulo Redes Hospitalarias
│           ├── application/
│           │   ├── dto/                    ← DTOs de aplicación
│           │   ├── ports/in/               ← Casos de uso (interfaces)
│           │   ├── ports/out/              ← Puertos de salida (repositorios)
│           │   └── services/               ← Implementación de casos de uso
│           ├── domain/
│           │   └── model/                  ← Entidades de dominio puras
│           └── infrastructure/
│               └── adapters/
│                   ├── persistence/        ← Adaptadores JPA, repositorios, mappers
│                   └── rest/               ← Controllers, DTOs REST, mappers HTTP
├── src/main/resources/
│   ├── application.properties              ← Perfil activo
│   ├── application-dev.properties
│   ├── application-test.properties
│   └── application-prod.properties
├── Dockerfile
├── pom.xml
└── README.md
```

Cada módulo sigue la misma estructura de **Clean Architecture**:
- `ports/in` → interfaces que exponen los casos de uso al exterior
- `ports/out` → interfaces que el dominio necesita de la infraestructura
- `services` → lógica de negocio, sin dependencia de frameworks
- `infrastructure` → todo lo que toca BD, HTTP, o frameworks externos

---

## 9. Solución de problemas comunes

**`cannot find symbol: class RedesHospitalariasResponse`**
Algún archivo tiene un import apuntando al paquete incorrecto. La clase correcta es una projection JPA que vive en:
```
...infrastructure.adapters.persistence.adapter.jpa.projection.RedesHospitalariasResponse
```
Verifica que ningún archivo importe desde `...rest.dto.response.RedesHospitalariasResponse`.

---

**`sun.misc.Unsafe:objectFieldOffset` — warning de Lombok**
Es una advertencia conocida de compatibilidad entre Lombok y Java 25. No bloquea el build. El `pom.xml` ya incluye los `--add-opens` necesarios para mitigarlo.

---

**`ORA-01017: invalid username/password`**
Las credenciales de la base de datos en el perfil activo son incorrectas. Verifica `spring.datasource.username` y `spring.datasource.password` en el archivo `application-<perfil>.properties`.

---

**`Connection refused` al arrancar**
La aplicación no puede conectarse a Oracle o a Keycloak. Verifica:
- Que la BD Oracle esté levantada y accesible desde tu máquina
- Que el `issuer-uri` de Keycloak sea alcanzable (puede requerir VPN en entornos corporativos)
- Que el puerto `1521` no esté bloqueado por firewall

---

**El build falla con `BUILD FAILURE` sin errores de código**
Prueba limpiar la caché de Maven:
```bash
./mvnw clean install -DskipTests -U
```
O elimina la carpeta `.m2/repository/ec/gpf` y vuelve a compilar.
