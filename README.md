# the-sorting-hat-experience-backend
Requiere **Java 17+** instalado.

```bash
cd backend
./mvnw spring-boot:run
```

El proyecto incluye Maven Wrapper (`mvnw`), no necesitas instalar Maven. La primera ejecución descargará Maven automáticamente.

El API estará en `http://localhost:8080`. Endpoint de salud: `GET /api/health`

Si el puerto 8080 está en uso, detén el proceso con: `lsof -ti:8080 | xargs kill -9`
