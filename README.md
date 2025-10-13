# Arquitectura de Microservicios con OAuth 2.0 y Apache Kafka

Este proyecto implementa una arquitectura de microservicios completa y actualizada utilizando Spring Boot, Spring Cloud, OAuth 2.0, Apache Kafka, Docker y el patrón Backend for Frontend (BFF).

## 🏗️ Arquitectura General

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   Frontend      │────│   BFF Services  │────│  Auth Service   │
│   (Web/Mobile)  │    │  (bff-web,      │    │  (OAuth 2.0)    │
│                 │    │   bff-mobile,   │    │                 │
│                 │    │   bff-atm)      │    │                 │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         └───────────────────────┼───────────────────────┘
                                 │
     ┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
     │  Config Server │    │  Eureka Server  │    │  Apache Kafka   │
     │  (Git-backed)  │    │  (Service       │    │  + Zookeeper    │
     │                │    │   Discovery)    │    │  + Kafka UI     │
     └─────────────────┘    └─────────────────┘    └─────────────────┘
                                 │                       │
                    ┌─────────────────┐──────────────────┘
                    │   Banco XYZ     │
                    │  (Core Service) │
                    │  + Kafka Events │
                    └─────────────────┘
```

## ✨ Nuevas Características Implementadas

### 🚀 Apache Kafka Integration
- **Kafka Broker** (Puerto 9092): Mensajería asíncrona y eventos
- **Zookeeper** (Puerto 2181): Coordinación distribuida para Kafka
- **Kafka UI** (Puerto 8090): Interfaz web para monitoreo de Kafka
- **Event Streaming**: Comunicación asíncrona entre servicios

### 📊 Monitoreo y Observabilidad
- Dashboard Kafka UI para visualizar topics, mensajes y consumers
- Health checks mejorados en todos los servicios
- Logging estructurado con diferentes niveles por ambiente

## 📋 Servicios

### 🔧 Infraestructura
- **Config Server** (Puerto 8888): Servidor de configuración centralizado usando Git
- **Eureka Server** (Puerto 8761): Service Discovery y Registry
- **Zookeeper** (Puerto 2181): Coordinación distribuida para Apache Kafka
- **Apache Kafka** (Puerto 9092): Message Broker para comunicación asíncrona
- **Kafka UI** (Puerto 8090): Dashboard web para monitoreo de Kafka

### 🔐 Autenticación y Autorización
- **Auth Service** (Puerto 8086): Authorization Server OAuth 2.0 con JWT

### 🎯 Backend for Frontend (BFF)
- **BFF Web** (Puerto 8081): API optimizada para aplicaciones web
- **BFF Mobile** (Puerto 8082): API optimizada para aplicaciones móviles  
- **BFF ATM** (Puerto 8083): API optimizada para cajeros automáticos

### 💼 Core Business
- **Banco XYZ** (Puerto 8080): Servicio principal con lógica de negocio bancaria integrado con Kafka

## 🚀 Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Cloud 2023.0.0**
- **Spring Security OAuth2 Authorization Server**
- **Spring Cloud Netflix Eureka**
- **Spring Cloud Config**
- **Apache Kafka 7.4.0** ✨ *Nuevo*
- **Apache Zookeeper** ✨ *Nuevo*
- **Kafka UI** ✨ *Nuevo*
- **Spring Kafka** ✨ *Nuevo*
- **Docker & Docker Compose**
- **JWT (JSON Web Tokens)**
- **Maven**

## 🔐 Configuración OAuth 2.0

### Authorization Server (Auth Service)
- **Endpoint Token:** `POST /oauth2/token`
- **Grant Types:** `client_credentials`, `authorization_code`, `refresh_token`
- **Cliente Registrado:**
  - Client ID: `client`
  - Client Secret: `secret`
  - Scopes: `openid`, `read`

### Resource Servers (BFF Services)
- Validan JWT tokens automáticamente
- JWK Set URI: `http://auth-service:8086/oauth2/jwks`
- Requieren `Authorization: Bearer <token>` header

## 🏃‍♂️ Cómo Ejecutar el Proyecto

### Prerrequisitos
- Docker y Docker Compose
- Git  
- Puertos disponibles:
  - **8080-8086**: Servicios de aplicación
  - **8761**: Eureka Server
  - **8888**: Config Server
  - **8090**: Kafka UI ✨ *Nuevo*
  - **9092**: Kafka Broker ✨ *Nuevo* 
  - **29092**: Kafka Host Access ✨ *Nuevo*
  - **2181**: Zookeeper ✨ *Nuevo*

### Pasos de Ejecución

1. **Clonar el repositorio**
   ```bash
   git clone <repository-url>
   cd backend
   ```

2. **Construir y ejecutar todos los servicios**
   ```bash
   docker-compose up --build
   ```

3. **Verificar que todos los servicios estén corriendo**
   ```bash
   docker-compose ps
   ```

5. **Comandos útiles de Docker ✨ *Nuevo***
   ```bash
   # Ver logs de un servicio específico
   docker-compose logs -f kafka
   docker-compose logs -f banco-xyz
   
   # Reiniciar un servicio
   docker-compose restart kafka
   
   # Verificar salud de Kafka
   docker-compose exec kafka kafka-topics --bootstrap-server localhost:9092 --list
   
   # Detener todos los servicios
   docker-compose down
   
   # Reconstruir y levantar servicios
   docker-compose up --build --force-recreate
   ```

4. **Verificar servicios en dashboards**
   - **Eureka Dashboard**: `http://localhost:8761` - Ver servicios registrados
   - **Kafka UI**: `http://localhost:8090` ✨ *Nuevo* - Monitorear topics y mensajes

## 🧪 Testing con Postman

### 1. Configurar Postman
- **Settings → General → SSL certificate verification: OFF**

### 2. Obtener Access Token
```
Method: POST
URL: http://localhost:8086/oauth2/token
Headers:
  Content-Type: application/x-www-form-urlencoded
Authorization:
  Type: Basic Auth
  Username: client
  Password: secret
Body (x-www-form-urlencoded):
  grant_type: client_credentials
```

**Respuesta esperada:**
```json
{
  "access_token": "eyJraWQiOiJ...",
  "token_type": "Bearer",
  "expires_in": 3600
}
```

### 3. Probar APIs BFF

#### BFF Web - Cuentas
```
Method: GET
URL: https://localhost:8081/api/web/cuentas
Authorization:
  Type: Bearer Token
  Token: <tu_access_token>
```

#### BFF Mobile - Transacciones
```
Method: GET
URL: https://localhost:8082/api/mobile/transacciones
Authorization: Bearer Token
```

#### BFF ATM - Intereses
```
Method: GET
URL: https://localhost:8083/api/atm/intereses
Authorization: Bearer Token
```

## 🎛️ Monitoreo con Kafka UI ✨ *Nuevo*

### Acceso a Kafka UI
1. **Abrir navegador**: `http://localhost:8090`
2. **Cluster**: Seleccionar "local"
3. **Explorar Topics**: Ver mensajes en tiempo real
4. **Consumers**: Monitorear grupos de consumo
5. **Brokers**: Estado del cluster Kafka

### Funcionalidades Disponibles
- 📋 **Topics**: Crear, eliminar y configurar topics
- 💬 **Mensajes**: Producir y consumir mensajes  
- 👥 **Consumer Groups**: Monitorear lag y offset
- 📊 **Métricas**: Throughput y latencia
- ⚙️ **Configuración**: Parámetros de Kafka y Zookeeper

## 📡 Endpoints Disponibles

### Auth Service
- `POST /oauth2/token` - Obtener access token
- `GET /oauth2/jwks` - JSON Web Key Set
- `POST /api/auth/login` - Login personalizado (opcional)

### BFF Web
- `GET /api/web/cuentas` - Lista completa de cuentas
- `GET /api/web/transacciones` - Lista completa de transacciones
- `GET /api/web/intereses` - Lista completa de intereses
- `GET /api/web/cuentas-anuales` - Cuentas con datos anuales

### BFF Mobile
- `GET /api/mobile/transacciones` - Transacciones filtradas para mobile
- `GET /api/mobile/cuentas` - Cuentas resumidas para mobile

### BFF ATM
- `GET /api/atm/intereses` - Intereses para cajeros
- `GET /api/atm/cuentas` - Cuentas básicas para cajeros

### Banco XYZ Core Service
- `GET /api/cuentas` - Servicio core de cuentas
- `GET /api/transacciones` - Servicio core de transacciones  
- `GET /api/intereses` - Servicio core de intereses

### Dashboards y Monitoreo
- **Eureka Server**: `http://localhost:8761` - Dashboard de servicios registrados
- **Kafka UI**: `http://localhost:8090` ✨ *Nuevo* - Monitoreo de Kafka
- **Config Server**: `http://localhost:8888/actuator/health` - Health check

### Config Server
- `GET /banco-xyz/docker` - Configuración del servicio banco-xyz
- `GET /auth-service/docker` - Configuración del auth-service
- `GET /bff-web/docker` - Configuración del bff-web

## 🔧 Configuración de Servicios

### Variables de Entorno Docker
Todos los servicios usan:
```yaml
environment:
  - SPRING_PROFILES_ACTIVE=docker
```

### Configuración Centralizada
- Repositorio Git: `./config-repo/`
- Archivos de configuración por servicio:
  - `banco-xyz.properties` - Incluye configuración Kafka ✨
  - `auth-service.properties`
  - `bff-web.properties`
  - `bff-mobile.properties`
  - `bff-atm.properties`
  - `config-server.properties`
  - `eureka-server.properties`

### Configuración Apache Kafka ✨ *Nuevo*
```properties
# En banco-xyz.properties
spring.kafka.bootstrap-servers=kafka:9092
spring.kafka.consumer.bootstrap-servers=kafka:9092
spring.kafka.producer.bootstrap-servers=kafka:9092
```

### Docker Compose Services ✨ *Actualizado*
```yaml
services:
  zookeeper:         # Coordinación Kafka
  kafka:             # Message Broker  
  kafka-ui:          # Dashboard Kafka
  config-server:     # Configuración centralizada
  eureka-server:     # Service Discovery
  banco-xyz:         # Core service + Kafka
  auth-service:      # OAuth 2.0 Server
  bff-web:          # BFF Web
  bff-mobile:       # BFF Mobile  
  bff-atm:          # BFF ATM
```

## 🐛 Problemas Comunes y Soluciones

### 1. Error 500 en BFF Services
**Problema:** `Connection refused` al conectar con banco-xyz
**Solución:** Verificar que `BASE_URL = "http://banco-xyz:8080"` en controllers

### 2. Error OAuth 2.0 Parameter: grant_type
**Problema:** Content-Type incorrecto en Postman
**Solución:** Usar `application/x-www-form-urlencoded` en body

### 3. Error ENOTFOUND {{variable}}
**Problema:** Variables de environment no configuradas en Postman
**Solución:** Crear environment en Postman o usar URLs directas

### 4. Kafka Connection Issues ✨ *Nuevo*
**Problema:** `Connection to node -1 could not be established`
**Solución:** 
- Verificar que Kafka y Zookeeper estén corriendo
- Usar `kafka:9092` dentro de Docker network
- Para acceso externo usar `localhost:29092`

### 5. Zookeeper Connection Timeout ✨ *Nuevo*
**Problema:** Kafka no puede conectar con Zookeeper
**Solución:** Esperar que Zookeeper esté completamente iniciado antes de Kafka

### 6. Servicios no registrados en Eureka
**Problema:** Servicios no aparecen en dashboard
**Solución:** Verificar configuración de Eureka client y network Docker

### 7. Kafka UI no muestra topics ✨ *Nuevo*
**Problema:** Dashboard vacío o error de conexión
**Solución:** Verificar variable `KAFKA_CLUSTERS_0_BOOTSTRAPSERVERS=kafka:9092`

## 📁 Estructura del Proyecto

```
backend/
├── docker-compose.yaml           # ✨ Actualizado con Kafka stack
├── README.md                    # ✨ Documentación actualizada
├── config-repo/                # Configuración centralizada
│   ├── banco-xyz.properties    # ✨ + Configuración Kafka
│   ├── auth-service.properties
│   ├── bff-web.properties
│   ├── bff-mobile.properties
│   ├── bff-atm.properties
│   ├── config-server.properties
│   └── eureka-server.properties
├── config-server/              # Spring Cloud Config Server
├── eureka-server/              # Netflix Eureka Server
├── auth-service/               # OAuth 2.0 Authorization Server
├── banco-xyz/                  # ✨ Core business service + Kafka
│   ├── src/main/java/com/duoc/banco_xyz/
│   │   ├── controller/         # REST Controllers
│   │   ├── model/             # Entities y DTOs
│   │   ├── service/           # Business Logic
│   │   └── config/            # Configuración Kafka
├── bff-web/                   # Backend for Web Frontend
├── bff-mobile/                # Backend for Mobile Frontend
└── bff-atm/                   # Backend for ATM Frontend
```

## 🔄 Flujos de la Aplicación

### Flujo de Autenticación OAuth 2.0
1. **Cliente solicita token** → `POST /oauth2/token`
2. **Auth Service valida credenciales** → Genera JWT
3. **Cliente recibe access_token** → Bearer token
4. **Cliente llama a BFF API** → Incluye Authorization header
5. **BFF valida token con JWK Set** → Procesa request
6. **BFF proxy a Core Service** → Devuelve respuesta

### Flujo de Mensajería con Kafka ✨ *Nuevo*
1. **Banco XYZ procesa operación** → Genera evento de negocio
2. **Producer Kafka** → Publica mensaje a topic
3. **Kafka Broker** → Almacena y distribuye mensaje
4. **Consumer Services** → Procesan eventos asíncronos
5. **Kafka UI** → Monitoreo en tiempo real

## 📈 Escalabilidad y Beneficios

- **🔄 Service Discovery:** Eureka permite escalado horizontal
- **🔒 Seguridad Centralizada:** OAuth 2.0 con JWT
- **📦 Configuración Externalizada:** Git-backed config server
- **🎯 BFF Pattern:** APIs optimizadas por cliente
- **� Mensajería Asíncrona:** Apache Kafka para eventos ✨ *Nuevo*
- **📊 Event Streaming:** Comunicación desacoplada entre servicios ✨ *Nuevo*
- **🖥️ Monitoreo Visual:** Kafka UI para observabilidad ✨ *Nuevo*
- **⚡ Alta Disponibilidad:** Kafka cluster con replicación ✨ *Nuevo*
- **�🐳 Containerización:** Docker facilita deployment
- **🔍 Observabilidad:** Health checks y métricas incluidas

## 🎯 Casos de Uso de Kafka ✨ *Nuevo*

### Event-Driven Architecture
- **Transacciones Bancarias:** Notificaciones automáticas
- **Auditoría:** Registro de eventos de negocio
- **Analytics:** Procesamiento de datos en tiempo real
- **Notificaciones:** Alertas y comunicaciones asíncronas

### Topics Sugeridos
- `banking.transactions.created`
- `banking.accounts.updated`
- `banking.auth.login-events`
- `banking.system.health-checks`

## 🤝 Contribución

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para más detalles.

## 📝 Changelog ✨ *Nuevo*

### v2.0.0 - Apache Kafka Integration (Octubre 2025)
- ✅ **Agregado**: Apache Kafka 7.4.0 para mensajería asíncrona
- ✅ **Agregado**: Zookeeper para coordinación distribuida  
- ✅ **Agregado**: Kafka UI (Puerto 8090) para monitoreo visual
- ✅ **Agregado**: Spring Kafka integration en banco-xyz
- ✅ **Mejorado**: Docker Compose con stack completo de Kafka
- ✅ **Actualizado**: Configuración centralizada con propiedades Kafka
- ✅ **Documentado**: Guías completas de Kafka y troubleshooting

### v1.0.0 - Base Microservices Architecture
- ✅ Arquitectura de microservicios con Spring Cloud
- ✅ OAuth 2.0 Authorization Server
- ✅ Backend for Frontend (BFF) pattern
- ✅ Service Discovery con Eureka
- ✅ Configuración centralizada con Config Server
- ✅ Containerización completa con Docker

## 🔮 Roadmap Futuro

- 🔄 **Circuit Breaker** con Resilience4j
- 📊 **Distributed Tracing** con Zipkin/Jaeger
- 🏗️ **API Gateway** con Spring Cloud Gateway
- 📈 **Metrics & Monitoring** con Prometheus + Grafana
- 🗄️ **Database per Service** con PostgreSQL/MongoDB
- 🔐 **Advanced Security** con mTLS y Service Mesh

---

**Desarrollado con Spring Boot, Apache Kafka y Arquitectura de Microservicios** 🚀