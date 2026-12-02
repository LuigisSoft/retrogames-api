# 🎮 RetroGames API

API REST desarrollada con **Java 21 y Spring Boot** para gestionar una colección de videojuegos retro y usuarios.

Este proyecto forma parte de mi aprendizaje en desarrollo backend y tiene como objetivo aplicar los principales conceptos de construcción de APIs REST utilizando el ecosistema Spring.

## 🚀 Funcionalidades

### Gestión de videojuegos

- Crear videojuegos.
- Consultar todos los videojuegos.
- Consultar un videojuego por su identificador.
- Actualizar videojuegos.
- Eliminar videojuegos.
- Buscar videojuegos por título.
- Filtrar por plataforma.
- Filtrar por estado.
- Filtrar por rango de precios.
- Consultar videojuegos mediante paginación.

### Gestión de usuarios

- Crear usuarios.
- Consultar todos los usuarios.
- Consultar usuarios por identificador.
- Actualizar usuarios.
- Eliminar usuarios.

### Otras características

- Validación de datos mediante Jakarta Bean Validation.
- Gestión global de excepciones.
- Respuestas HTTP adecuadas para cada operación.
- Transferencia de datos mediante DTOs.
- Documentación de endpoints mediante Swagger / OpenAPI.

## 🛠️ Tecnologías utilizadas

- **Java 21**
- **Spring Boot 4.1.1**
- **Spring Web MVC**
- **Spring Data JPA**
- **Hibernate**
- **MySQL**
- **Maven**
- **Jakarta Bean Validation**
- **Swagger / OpenAPI**
- **Git y GitHub**

## 🏗️ Arquitectura del proyecto

El proyecto sigue una arquitectura por capas para separar las responsabilidades y facilitar el mantenimiento del código.

```text
src
├── main
│   ├── java
│   │   └── com.luigisback.retrogames_api
│   │       ├── Controller
│   │       ├── Entity
│   │       ├── Service
│   │       ├── Repository
│   │       ├── Exception
│   │       └── dto
│   │
│   └── resources
│       └── application.properties
│
└── test
```

### Responsabilidades de cada capa

- **Controller:** recibe las peticiones HTTP y devuelve las respuestas.
- **Service:** contiene la lógica de negocio.
- **Repository:** gestiona el acceso a la base de datos mediante Spring Data JPA.
- **Entity:** representa las entidades almacenadas en la base de datos.
- **DTO:** define los datos que se reciben y se envían a través de la API.
- **Exception:** centraliza el tratamiento de errores y excepciones.

## 🗄️ Base de datos

La aplicación utiliza MySQL para almacenar la información.

Se gestionan dos entidades principales:

- **Videojuego:** almacena información como título, plataforma, año, precio, estado y URL de la portada (imagenUrl).
- **Usuario:** almacena información de los usuarios registrados.

## 📖 Documentación de la API

La documentación interactiva de los endpoints está disponible mediante Swagger UI.

Con la aplicación en ejecución, se puede acceder desde:

http://localhost:8080/swagger-ui/index.html

## ⚙️ Instalación y ejecución

### Requisitos previos

- Java 21.
- MySQL.
- Maven Wrapper (incluido en el proyecto).

### Pasos para ejecutar el proyecto

**1. Clonar el repositorio**

```bash
git clone https://github.com/LuigisSoft/retrogames-api.git
```

**2. Entrar en la carpeta del proyecto**

```bash
cd retrogames-api
```

**3. Crear la base de datos MySQL**

```sql
CREATE DATABASE retrigames;
```

Si ya tienes creada esta base de datos, no necesitas volver a crearla.

**4. Configurar las variables de entorno**

La aplicación utiliza las siguientes variables de entorno para conectarse a MySQL:

- `DB_URL`: dirección de conexión a la base de datos.
- `DB_USERNAME`: usuario de MySQL.
- `DB_PASSWORD`: contraseña de MySQL.

No es necesario escribir las credenciales directamente en `application.properties`.

**5. Ejecutar la aplicación**

Una vez configuradas las variables de entorno y comprobada la conexión con MySQL, ejecuta el siguiente comando desde la carpeta del proyecto:

```bash
./mvnw spring-boot:run
```

En Windows puedes utilizar:

```bash
.\mvnw.cmd spring-boot:run
```

**6. Acceder a Swagger**

Con la aplicación en ejecución, abre el navegador y accede a:

http://localhost:8080/swagger-ui/index.html

Desde Swagger podrás consultar y probar los diferentes endpoints de la API.

## 🧪 Pruebas

Para ejecutar las pruebas automatizadas del proyecto:

```bash
.\mvnw.cmd clean test
```

## 👨‍💻 Autor

Proyecto desarrollado por **LuigisSoft** como parte de mi aprendizaje en desarrollo backend con Java y Spring Boot.

GitHub: https://github.com/LuigisSoft