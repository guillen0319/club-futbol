# 🚀 Guía de Despliegue en Render

Esta guía te ayudará a desplegar tu aplicación Club de Fútbol en Render paso a paso.

## 📋 Prerrequisitos

1. Cuenta en [GitHub](https://github.com)
2. Cuenta en [Render](https://render.com) (puedes usar el plan gratuito)
3. Git instalado en tu computadora

## 🔧 Paso 1: Preparar el Repositorio en GitHub

### 1.1 Crear un nuevo repositorio en GitHub

1. Ve a [GitHub](https://github.com) e inicia sesión
2. Click en el botón "+" en la esquina superior derecha
3. Selecciona "New repository"
4. Configura:
   - **Repository name:** `club-futbol` (o el nombre que prefieras)
   - **Description:** "Sistema de gestión de club de fútbol"
   - **Visibility:** Public o Private (ambos funcionan con Render)
   - **NO** inicialices con README, .gitignore o licencia (ya los tenemos)
5. Click en "Create repository"

### 1.2 Subir el código a GitHub

Abre una terminal en la carpeta del proyecto y ejecuta:

```bash
# Inicializar repositorio Git
git init

# Agregar todos los archivos
git add .

# Hacer el primer commit
git commit -m "Initial commit - Club de Fútbol"

# Cambiar a la rama main
git branch -M main

# Agregar el repositorio remoto (reemplaza TU_USUARIO y TU_REPO)
git remote add origin https://github.com/TU_USUARIO/TU_REPO.git

# Subir el código
git push -u origin main
```

**Nota:** Reemplaza `TU_USUARIO` con tu nombre de usuario de GitHub y `TU_REPO` con el nombre de tu repositorio.

## 🌐 Paso 2: Desplegar en Render

### 2.1 Crear un nuevo Web Service

1. Ve a [Render Dashboard](https://dashboard.render.com/)
2. Click en "New +" en la parte superior
3. Selecciona "Web Service"

### 2.2 Conectar tu repositorio

1. Si es la primera vez, autoriza a Render para acceder a tu GitHub
2. Busca y selecciona tu repositorio `club-futbol`
3. Click en "Connect"

### 2.3 Configurar el servicio

Completa los siguientes campos:

**Información básica:**
- **Name:** `club-futbol` (o el nombre que prefieras)
- **Region:** Selecciona la región más cercana a ti
- **Branch:** `main`
- **Root Directory:** (dejar vacío)

**Build & Deploy:**
- **Runtime:** `Java`
- **Build Command:** 
  ```
  mvn clean package -DskipTests
  ```
- **Start Command:**
  ```
  java -jar target/club-futbol-1.0.0.jar
  ```

**Instance Type:**
- Selecciona **Free** (o el plan que prefieras)

### 2.4 Variables de entorno (opcional)

Si necesitas configurar variables adicionales:

1. Scroll hasta la sección "Environment Variables"
2. Click en "Add Environment Variable"
3. Agrega las variables necesarias (por ejemplo):
   - **Key:** `PORT`
   - **Value:** `8080`

**Nota:** Render automáticamente configura la variable `PORT`, por lo que no es estrictamente necesario agregarla.

### 2.5 Desplegar

1. Revisa toda la configuración
2. Click en "Create Web Service"
3. Render comenzará a construir y desplegar tu aplicación

## ⏱️ Paso 3: Esperar el Despliegue

El proceso de despliegue puede tomar entre 5-10 minutos la primera vez:

1. **Building:** Maven descargará las dependencias y compilará el proyecto
2. **Deploying:** Render desplegará tu aplicación
3. **Live:** Tu aplicación estará disponible

Puedes ver el progreso en tiempo real en los logs de Render.

## ✅ Paso 4: Verificar el Despliegue

Una vez que el despliegue esté completo:

1. Render te mostrará la URL de tu aplicación (algo como: `https://club-futbol-xxxx.onrender.com`)
2. Click en la URL o cópiala en tu navegador
3. Deberías ver la página principal de tu aplicación

## 🔄 Actualizaciones Futuras

Para actualizar tu aplicación después de hacer cambios:

```bash
# Hacer cambios en tu código
# ...

# Agregar los cambios
git add .

# Hacer commit
git commit -m "Descripción de los cambios"

# Subir a GitHub
git push origin main
```

Render detectará automáticamente los cambios y redesplegará tu aplicación.

## 🎨 Modificar Estilos

Para cambiar los estilos de la aplicación:

1. Edita el archivo `src/main/resources/static/css/styles.css`
2. Modifica las variables CSS en `:root` para cambiar colores:
   ```css
   :root {
       --primary-color: #1e3a8a;
       --secondary-color: #3b82f6;
       --accent-color: #10b981;
       /* ... más variables ... */
   }
   ```
3. Guarda los cambios
4. Sube los cambios a GitHub (ver sección anterior)
5. Render redesplegará automáticamente

## 🐛 Solución de Problemas

### El build falla

- Verifica que el `Build Command` sea correcto: `mvn clean package -DskipTests`
- Revisa los logs en Render para ver el error específico
- Asegúrate de que el archivo `pom.xml` esté en la raíz del proyecto

### La aplicación no inicia

- Verifica que el `Start Command` sea correcto: `java -jar target/club-futbol-1.0.0.jar`
- Revisa los logs de la aplicación en Render
- Asegúrate de que el puerto esté configurado correctamente en `application.properties`

### La aplicación se ve diferente

- Limpia la caché del navegador (Ctrl+F5 o Cmd+Shift+R)
- Verifica que los cambios en CSS se hayan subido a GitHub
- Espera a que Render complete el redespliegue

### Render dice "Service Unavailable"

- La aplicación puede estar iniciándose (espera 1-2 minutos)
- Revisa los logs para ver si hay errores
- Verifica que la instancia gratuita no esté en modo "sleep" (las instancias gratuitas se duermen después de 15 minutos de inactividad)

## 📊 Monitoreo

En el Dashboard de Render puedes:

- Ver logs en tiempo real
- Monitorear el uso de recursos
- Ver métricas de la aplicación
- Configurar alertas

## 💡 Consejos

1. **Instancias gratuitas:** Se duermen después de 15 minutos de inactividad. El primer acceso después de dormir puede tardar 30-60 segundos.

2. **Logs:** Siempre revisa los logs si algo no funciona correctamente.

3. **Variables de entorno:** Usa variables de entorno para configuraciones sensibles (nunca las incluyas en el código).

4. **Base de datos:** La aplicación usa H2 en memoria. Los datos se pierden al reiniciar. Para producción, considera usar PostgreSQL de Render.

5. **Dominio personalizado:** Puedes configurar un dominio personalizado en la configuración del servicio en Render.

## 🔗 Enlaces Útiles

- [Documentación de Render](https://render.com/docs)
- [Render Java Guide](https://render.com/docs/deploy-java)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)

## 🎉 ¡Listo!

Tu aplicación Club de Fútbol ahora está desplegada y accesible en internet. ¡Felicidades!

Si tienes problemas, revisa los logs en Render o consulta la documentación oficial.
