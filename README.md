# Foro Hub API

API REST desarrollada con Spring Boot como solución al reto Backend del programa Oracle Next Education (Alura).  
La aplicación permite gestionar tópicos de un foro con autenticación basada en JWT y persistencia en base de datos MySQL.

---

## Descripción del Proyecto

Foro Hub es una API que permite:

- Registrar usuarios
- Autenticarse mediante JWT
- Crear, listar, consultar y eliminar tópicos
- Proteger endpoints mediante Spring Security

El proyecto implementa arquitectura en capas, validaciones con Jakarta Validation y control de acceso con JWT.

---

## Tecnologías Utilizadas

- Java 17  
- Spring Boot  
- Spring Web  
- Spring Data JPA  
- Spring Security  
- JWT (JSON Web Token)  
- MySQL  
- Maven  
- Lombok  
- Swagger / OpenAPI  

---

## Arquitectura del Proyecto

El proyecto está organizado en las siguientes capas:

- `controller` → Manejo de endpoints REST  
- `domain` → Entidades JPA y repositorios  
- `service` → Lógica de negocio  
- `config` → Configuración de seguridad y filtro JWT  
- `dto` → Objetos de transferencia de datos  

---

## Configuración del Proyecto

### 1. Clonar el repositorio

```bash
git clone https://github.com/tuusuario/foro-hub-api.git
cd foro-hub-api
```

### 2. Crear base de datos en MySQL

```sql
CREATE DATABASE forohub;
```

### 3. Configurar application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost/forohub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

api.security.secret=tu_clave_secreta_jwt
```

### 4. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

La aplicación se ejecutará en:

```
http://localhost:8080
```

---

## Autenticación

La API utiliza autenticación basada en JWT.

### Flujo de autenticación:

1. El usuario inicia sesión.
2. El sistema genera un token JWT.
3. El token debe enviarse en cada petición protegida en el header:

```
Authorization: Bearer TOKEN_AQUI
```

---

## Endpoints Principales

### Autenticación

```
POST /login
```

Body ejemplo:

```json
{
  "username": "usuario",
  "password": "123456"
}
```

---

### Tópicos

Crear tópico:

```
POST /topicos
```

Listar tópicos:

```
GET /topicos
```

Detalle de tópico:

```
GET /topicos/{id}
```

Eliminar tópico:

```
DELETE /topicos/{id}
```

Todos los endpoints de tópicos requieren token JWT.

---

## Documentación Swagger

Si Swagger está habilitado:

```
http://localhost:8080/swagger-ui/index.html
```

---

## Validaciones Implementadas

- Validación de campos obligatorios
- Seguridad mediante Spring Security
- Filtro personalizado JWT
- Protección de rutas privadas

---

## Mejoras Futuras

- Implementar actualización de tópicos (PUT)
- Implementar paginación
- Implementar manejo global de excepciones
- Implementar roles de usuario
- Implementar respuestas HTTP con ResponseEntity

---

## Autor

Edgar Mojica  
Desarrollador Backend en formación  
Programa Oracle Next Education – Alura
