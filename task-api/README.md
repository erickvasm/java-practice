# task-api

API REST básica en Spring Boot para gestionar Tareas ("Task"). Los datos se guardan en memoria (un `Map` dentro de `TaskRepository`) — **no hay conexión a ninguna base de datos real** y todo se pierde al reiniciar la aplicación.

## Ejecutar

Desde la raíz del repositorio:

```bash
./gradlew :task-api:bootRun
```

La API queda disponible en `http://localhost:8081`.

## Ejecutar los tests

```bash
./gradlew :task-api:test
```

Incluye tests unitarios de `TaskService` (`src/test/java/com/taskapi/service/TaskServiceTest.java`) y tests de integración del controlador con `MockMvc` (`src/test/java/com/taskapi/controller/TaskControllerTest.java`) que cubren los flujos CRUD completos, incluyendo casos de error (404 y 400).

## Endpoints

Base path: `/api/tasks`

| Método | Ruta              | Body           | Éxito                  | Error           |
|--------|-------------------|----------------|-------------------------|-----------------|
| GET    | `/api/tasks`      | —              | 200, lista de tareas    | —               |
| GET    | `/api/tasks/{id}` | —              | 200, tarea              | 404             |
| POST   | `/api/tasks`      | `TaskRequest`  | 201, tarea + `Location` | 400 (validación)|
| PUT    | `/api/tasks/{id}` | `TaskRequest`  | 200, tarea actualizada  | 404 / 400       |
| DELETE | `/api/tasks/{id}` | —              | 204                     | 404             |

`TaskRequest`:

```json
{
  "title": "Comprar leche",
  "description": "2 litros",
  "completed": false
}
```

`title` es obligatorio (máx. 120 caracteres); `description` es opcional (máx. 500 caracteres).

## Documentación / pruebas con Postman

En la carpeta `postman/` hay una colección y un entorno listos para importar en Postman:

- `TaskApi.postman_collection.json`
- `TaskApi.postman_environment.json`

Pasos:

1. Abrir Postman → **Import** → seleccionar ambos archivos.
2. Elegir el entorno **"task-api local"** (define `baseUrl = http://localhost:8081`).
3. Levantar la aplicación (`./gradlew :task-api:bootRun`).
4. Ejecutar las requests de la carpeta **Tasks** en orden: `Create task` primero (guarda automáticamente el `id` creado en la variable `taskId`), luego `List tasks`, `Get task by id`, `Update task` y `Delete task`.

Cada request incluye un test script básico que valida el código de estado de la respuesta.
