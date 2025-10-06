# Arquitectura de Microservicios con OAuth 2.0

Este proyecto implementa una arquitectura de microservicios completa utilizando Spring Boot, Spring Cloud, OAuth 2.0, Docker y el patrón Backend for Frontend (BFF).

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
                    ┌─────────────────┐    ┌─────────────────┐
                    │  Config Server │    │  Eureka Server  │
                    │  (Git-backed)  │    │  (Service       │
                    │                │    │   Discovery)    │
                    └─────────────────┘    └─────────────────┘
                                 │
                    ┌─────────────────┐
                    │   Banco XYZ     │
                    │  (Core Service) │
                    │                 │
                    └─────────────────┘
```

## 📋 Servicios

### 🔧 Infraestructura
- **Config Server** (Puerto 8888): Servidor de configuración centralizado usando Git
- **Eureka Server** (Puerto 8761): Service Discovery y Registry

### 🔐 Autenticación y Autorización
- **Auth Service** (Puerto 8086): Authorization Server OAuth 2.0 con JWT

### 🎯 Backend for Frontend (BFF)
- **BFF Web** (Puerto 8081 HTTPS): API optimizada para aplicaciones web
- **BFF Mobile** (Puerto 8082 HTTPS): API optimizada para aplicaciones móviles
- **BFF ATM** (Puerto 8083 HTTPS): API optimizada para cajeros automáticos

### 💼 Core Business
- **Banco XYZ** (Puerto 8080): Servicio principal con lógica de negocio bancaria

## 🚀 Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Cloud 2023.0.0**
- **Spring Security OAuth2 Authorization Server**
- **Spring Cloud Netflix Eureka**
- **Spring Cloud Config**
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
- Puerto 8080-8086, 8761, 8888 disponibles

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

4. **Acceder al Eureka Dashboard**
   - URL: `http://localhost:8761`
   - Deberías ver todos los servicios registrados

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

## 📡 Endpoints Disponibles

### Auth Service
- `POST /oauth2/token` - Obtener access token
- `GET /oauth2/jwks` - JSON Web Key Set
- `POST /api/auth/login` - Login personalizado (opcional)

### BFF Web (HTTPS)
- `GET /api/web/cuentas` - Lista completa de cuentas
- `GET /api/web/transacciones` - Lista completa de transacciones
- `GET /api/web/intereses` - Lista completa de intereses
- `GET /api/web/cuentas-anuales` - Cuentas con datos anuales

### BFF Mobile (HTTPS)
- `GET /api/mobile/transacciones` - Transacciones filtradas para mobile
- `GET /api/mobile/cuentas` - Cuentas resumidas para mobile

### BFF ATM (HTTPS)
- `GET /api/atm/intereses` - Intereses para cajeros
- `GET /api/atm/cuentas` - Cuentas básicas para cajeros

### Eureka Server
- `GET /` - Dashboard de servicios registrados
- `GET /eureka/apps` - Lista de aplicaciones registradas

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
  - `banco-xyz.properties`
  - `auth-service.properties`
  - `bff-web.properties`
  - `bff-mobile.properties`
  - `bff-atm.properties`

### SSL Configuration (BFF Services)
```properties
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=changeit
server.ssl.keyStoreType=PKCS12
server.ssl.keyAlias=tomcat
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

### 4. Error SSL Certificate
**Problema:** Certificados auto-firmados en BFF services
**Solución:** Deshabilitar SSL verification en Postman settings

### 5. Servicios no registrados en Eureka
**Problema:** Servicios no aparecen en dashboard
**Solución:** Verificar configuración de Eureka client y network Docker

## 📁 Estructura del Proyecto

```
backend/
├── docker-compose.yaml
├── config-repo/           # Configuración centralizada
│   ├── banco-xyz.properties
│   ├── auth-service.properties
│   ├── bff-web.properties
│   ├── bff-mobile.properties
│   └── bff-atm.properties
├── config-server/         # Spring Cloud Config Server
├── eureka-server/         # Netflix Eureka Server
├── auth-service/          # OAuth 2.0 Authorization Server
├── banco-xyz/            # Core business service
├── bff-web/              # Backend for Web Frontend
├── bff-mobile/           # Backend for Mobile Frontend
└── bff-atm/              # Backend for ATM Frontend
```

## 🔄 Flujo de Autenticación OAuth 2.0

1. **Cliente solicita token** → `POST /oauth2/token`
2. **Auth Service valida credenciales** → Genera JWT
3. **Cliente recibe access_token** → Bearer token
4. **Cliente llama a BFF API** → Incluye Authorization header
5. **BFF valida token con JWK Set** → Procesa request
6. **BFF proxy a Core Service** → Devuelve respuesta

## 📈 Escalabilidad y Beneficios

- **🔄 Service Discovery:** Eureka permite escalado horizontal
- **🔒 Seguridad Centralizada:** OAuth 2.0 con JWT
- **📦 Configuración Externalizada:** Git-backed config server
- **🎯 BFF Pattern:** APIs optimizadas por cliente
- **🐳 Containerización:** Docker facilita deployment
- **🔍 Observabilidad:** Health checks y métricas incluidas

## 🤝 Contribución

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo [LICENSE](LICENSE) para más detalles.

---

**Desarrollado con Spring Boot y Arquitectura de Microservicios**