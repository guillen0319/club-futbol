# Club de Fútbol - Sistema de Gestión

Sistema de gestión para clubes de fútbol desarrollado con Spring Boot, Thymeleaf y H2 Database.

## 🚀 Características

- Gestión de clubes
- Gestión de jugadores
- Gestión de entrenadores
- Gestión de competiciones
- Interfaz web moderna y responsive
- Base de datos en memoria H2

## 📋 Requisitos

- Java 11 o superior
- Maven 3.6 o superior

## 🛠️ Instalación Local

### 1. Clonar o descargar el proyecto

```bash
cd club-futbol-source
```

### 2. Compilar el proyecto

```bash
mvn clean package
```

### 3. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

O ejecutar el JAR generado:

```bash
java -jar target/club-futbol-1.0.0.jar
```

### 4. Acceder a la aplicación

Abrir el navegador en: `http://localhost:8080`

## 🎨 Personalización de Estilos

Los estilos CSS se encuentran en:

```
src/main/resources/static/css/styles.css
```

Puedes modificar este archivo para personalizar:
- Colores (variables CSS en `:root`)
- Tipografía
- Espaciados
- Animaciones
- Diseño responsive

### Variables CSS principales:

```css
:root {
    --primary-color: #1e3a8a;
    --secondary-color: #3b82f6;
    --accent-color: #10b981;
    --danger-color: #ef4444;
    --warning-color: #f59e0b;
}
```

## 🌐 Despliegue en Render

### Opción 1: Despliegue desde GitHub (Recomendado)

1. **Subir el proyecto a GitHub:**

```bash
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/club-futbol.git
git push -u origin main
```

2. **Crear Web Service en Render:**

   - Ir a [Render Dashboard](https://dashboard.render.com/)
   - Click en "New +" → "Web Service"
   - Conectar tu repositorio de GitHub
   - Configurar:
     - **Name:** `club-futbol`
     - **Environment:** `Java`
     - **Build Command:** `mvn clean package`
     - **Start Command:** `java -jar target/club-futbol-1.0.0.jar`
     - **Instance Type:** Free

3. **Desplegar:**
   - Click en "Create Web Service"
   - Render automáticamente construirá y desplegará tu aplicación

### Opción 2: Despliegue Manual con Docker

1. **Crear archivo `Dockerfile` en la raíz del proyecto:**

```dockerfile
FROM maven:3.8.6-openjdk-11 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM openjdk:11-jre-slim
WORKDIR /app
COPY --from=build /app/target/club-futbol-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

2. **Crear archivo `render.yaml`:**

```yaml
services:
  - type: web
    name: club-futbol
    env: docker
    dockerfilePath: ./Dockerfile
    envVars:
      - key: PORT
        value: 8080
```

3. **Subir a GitHub y conectar con Render**

### Variables de Entorno en Render

Si necesitas configurar variables de entorno adicionales:

- En el Dashboard de Render, ve a tu servicio
- Click en "Environment"
- Agregar variables según necesites

## 📁 Estructura del Proyecto

```
club-futbol-source/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── clubfutbol/
│       │           ├── ClubFutbolApplication.java
│       │           ├── controller/
│       │           ├── model/
│       │           ├── repository/
│       │           └── service/
│       └── resources/
│           ├── static/
│           │   └── css/
│           │       └── styles.css
│           ├── templates/
│           │   ├── clubes/
│           │   ├── competiciones/
│           │   ├── entrenadores/
│           │   ├── jugadores/
│           │   └── index.html
│           └── application.properties
├── pom.xml
└── README.md
```

## 🗄️ Base de Datos

El proyecto utiliza H2 Database en memoria. Los datos se reinician cada vez que se reinicia la aplicación.

### Acceder a la consola H2:

URL: `http://localhost:8080/h2-console`

Credenciales:
- **JDBC URL:** `jdbc:h2:mem:clubfutbol`
- **User:** `sa`
- **Password:** (dejar vacío)

## 🔧 Tecnologías Utilizadas

- **Spring Boot 2.7.18**
- **Spring Data JPA**
- **Thymeleaf**
- **H2 Database**
- **Maven**
- **CSS3** con variables y animaciones modernas

## 📝 Notas Importantes

- El puerto por defecto es 8080, pero puede ser configurado mediante la variable de entorno `PORT`
- La aplicación está configurada para usar H2 en memoria, ideal para desarrollo y demos
- Para producción, considera migrar a una base de datos persistente (PostgreSQL, MySQL, etc.)

## 🤝 Soporte

Para problemas o preguntas, crear un issue en el repositorio.

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.
