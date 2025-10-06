# Proyecto BFF para Banco XYZ

> **Nota:** Por motivos de tiempo y alcance, este proyecto implementa únicamente los BFF para los canales Web y Móvil. El BFF para cajero automático no fue desarrollado, pero la arquitectura y el código están preparados para su futura extensión.

## Objetivo
Implementar una arquitectura Backend For Frontend (BFF) para un banco, optimizando la experiencia de usuario en diferentes canales (Web y Móvil) y gestionando la seguridad, autenticación y autorización de manera específica para cada canal.

## Arquitectura
- **banco_xyz**: Microservicio central que expone los datos de cuentas, transacciones e intereses a partir de archivos CSV.
- **bff-web**: Backend optimizado para navegadores web, entrega datos completos y soporte para interfaces complejas.
- **bff-mobile**: Backend optimizado para dispositivos móviles, entrega respuestas ligeras y datos esenciales.

```
[Cliente Web] ---> [BFF Web] ---> [Microservicio banco_xyz]
[Cliente Móvil] ---> [BFF Móvil] ---> [Microservicio banco_xyz]
```

## Estructura del Proyecto

- `/banco_xyz`: Microservicio central
  - `/src/main/resources/data/`: Archivos CSV con datos de cuentas, transacciones e intereses
  - `/src/main/java/com/duoc/banco_xyz/`: Código fuente (modelos, servicios, controladores)
- `/bff-web`: Backend para canal web
  - `/src/main/java/com/duoc/bffweb/`: Código fuente (controladores, configuración de seguridad)
- `/bff-mobile`: Backend para canal móvil
  - `/src/main/java/com/duoc/bff_mobile/`: Código fuente (controladores, configuración de seguridad)

## Configuración y Ejecución

### Prerrequisitos
- Java 17+
- Maven 3.8+

### Ejecución de los servicios

1. **Microservicio banco_xyz**
   ```sh
   cd banco_xyz
   mvn spring-boot:run
   ```
   Por defecto, expone los endpoints en `http://localhost:8080/api/`

2. **BFF Web**
   ```sh
   cd bff-web
   mvn spring-boot:run
   ```
   Por defecto, expone los endpoints en `https://localhost:8081/api/`

3. **BFF Móvil**
   ```sh
   cd bff-mobile
   mvn spring-boot:run
   ```
   Por defecto, expone los endpoints en `https://localhost:8082/api/mobile/`

### Seguridad
- Todos los BFF usan HTTPS (certificados autofirmados para desarrollo).
- Autenticación y autorización basada en JWT.
- Roles diferenciados por canal.

## Endpoints Principales

### Microservicio banco_xyz
- `GET /api/cuentas` — Lista de cuentas
- `GET /api/transacciones` — Lista de transacciones
- `GET /api/intereses` — Lista de intereses

### BFF Web
- `GET /api/cuentas` — Datos completos de cuentas
- `GET /api/transacciones` — Datos completos de transacciones
- `GET /api/intereses` — Datos completos de intereses

### BFF Móvil
- `GET /api/mobile/cuentas` — Datos esenciales de cuentas (nombre, saldo, tipo)
- `GET /api/mobile/transacciones` — Últimas 10 transacciones

## Ejemplo de Uso Paso a Paso (con Postman)

### 1. Importar los Endpoints
Puedes crear una nueva colección en Postman y agregar los siguientes endpoints manualmente, o importar el archivo OpenAPI/Swagger si lo generas.

### 2. Obtener un Token JWT
1. Selecciona el método `POST` y la URL de login del BFF correspondiente:
   - Para Web: `https://localhost:8081/auth/login`
   - Para Móvil: `https://localhost:8082/api/auth/login`
2. En la pestaña **Body**, selecciona `raw` y elige `JSON`.
3. Ingresa las credenciales de prueba, por ejemplo:
   ```json
   {
     "username": "usuario",
     "password": "password"
   }
   ```
4. Haz clic en **Send**. Si las credenciales son correctas, recibirás un token JWT en la respuesta.

### 3. Usar el Token para Consultar Endpoints Protegidos
1. Copia el token JWT recibido (sin las comillas).
2. En cada petición a los endpoints protegidos, ve a la pestaña **Headers** y agrega:
   - Key: `Authorization`
   - Value: `Bearer <tu_token_aquí>`
3. Realiza la petición al endpoint deseado, por ejemplo:
   - `GET https://localhost:8081/api/cuentas` (BFF Web)
   - `GET https://localhost:8081/api/transacciones` (BFF Web)
   - `GET https://localhost:8081/api/intereses` (BFF Web)
   - `GET https://localhost:8082/api/mobile/cuentas` (BFF Móvil)
   - `GET https://localhost:8082/api/mobile/transacciones` (BFF Móvil)

### 4. Ignorar advertencias de certificado
Como se usan certificados autofirmados, Postman puede mostrar advertencias de seguridad. Ve a **Settings > General** y activa la opción "SSL certificate verification: OFF".

### 5. Interpretar las Respuestas
- Las respuestas serán en formato JSON.
- Si el token es inválido o falta, recibirás un error 401 (Unauthorized).
- Si la petición es correcta, recibirás los datos solicitados según el endpoint.

### 6. Ejemplo de flujo completo
1. Inicia los tres servicios (banco_xyz, bff-web, bff-mobile) en terminales separadas.
2. Realiza login en el BFF correspondiente y copia el token.
3. Usa el token para consultar los endpoints protegidos desde Postman.
4. Verifica que los datos retornados correspondan a los archivos CSV cargados.

## Notas Técnicas
- Los datos se cargan desde archivos CSV al iniciar el microservicio.
- La seguridad JWT está implementada en ambos BFF.
- Puedes personalizar los roles y la lógica de autorización en los archivos `SecurityConfig.java` de cada BFF.

## Autores
- [Tu Nombre]
- [Colaboradores]

---

Este proyecto es solo para fines educativos y de demostración.
