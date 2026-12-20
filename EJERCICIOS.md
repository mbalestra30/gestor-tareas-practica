# Ejercicios de la charla 2: el gestor de tareas como API web

| Ejercicio | Dónde |
|---|---|
| 1. Listar y crear tareas | En la charla, juntos |
| 2. Buscar, completar y borrar una tarea | **De tarea** (si sobra tiempo, lo arrancamos en la charla) |

Antes de empezar, seguí los pasos del [README](README.md): traer la rama y correr la aplicación.

**Cómo seguir esta guía:**
- Hacé los pasos **en orden**. Cada uno dice en qué archivo trabajar y qué código poner.
- Escribí el código vos: así se aprende.
- En los pasos que dicen **▶ Probalo**: frená la app (■), volvé a darle ▶ y probá en el navegador.
- Las tareas se guardan **en memoria**: cada vez que reiniciás la app, la lista vuelve a estar vacía. Es normal.
- Si algo queda en rojo porque falta un `import`, poné el cursor encima y apretá **Alt+Enter → Import class**.

## Lo que ya tenés hecho

El `TareaService` de la charla 1 ya sabe hacer todo: `listar()`, `crear(titulo)`, `buscarPorId(id)`,
`completar(id)` y `eliminar(id)`. **No hay que tocarlo.**

Lo único que falta es la "puerta de entrada" web: un **controller**. Es lo que antes hacía el menú del `Main`:
recibe un pedido y llama al service.

| Menú de la charla 1 | Pedido web de hoy |
|---|---|
| 1. Agregar tarea | `POST /tareas` |
| 2. Listar tareas | `GET /tareas` |
| Buscar una tarea | `GET /tareas/1` |
| Completar una tarea | `PUT /tareas/1/completar` |
| Eliminar una tarea | `DELETE /tareas/1` |

---

## Ejercicio 1: listar y crear tareas

### Qué queremos lograr

Que al entrar a `http://localhost:8080/tareas` se vea la lista de tareas, y que desde Swagger se pueda
**crear** una tarea nueva.

**Qué vas a usar:** `@RestController` · `@RequestMapping` · `@GetMapping` · `@PostMapping` · `@RequestBody`

### Paso 1: crear la clase

En el panel de la izquierda, hacé clic derecho en la carpeta `controller` → **New → Java Class** →
escribí `TareaController` → **Enter**.

> Mirá `InicioController`, que está en la misma carpeta: el tuyo va a ser parecido.

### Paso 2: decirle a Spring que es un controller

Arriba de `public class TareaController`, agregá las dos anotaciones:

```java
@RestController
@RequestMapping("/tareas")
public class TareaController {
}
```

- `@RestController`: esta clase atiende pedidos web y responde JSON.
- `@RequestMapping("/tareas")`: todos sus métodos empiezan con la dirección `/tareas`.

### Paso 3: pedirle el service a Spring

Adentro de la clase, agregá el atributo y el constructor:

```java
    private final TareaService service;

    public TareaController(TareaService service) {
        this.service = service;
    }
```

Fijate que **no hacemos** `new TareaService(...)`. Spring ve que el constructor necesita un `TareaService`
y nos pasa el que ya creó (porque tiene `@Service`).

### Paso 4: listar las tareas (GET)

Debajo del constructor, agregá:

```java
    @GetMapping
    public List<Tarea> listar() {
        return service.listar();
    }
```

`@GetMapping` quiere decir: cuando alguien **pide** `GET /tareas`, ejecutá este método.
Lo que devuelve (una lista de tareas) Spring lo convierte en JSON solo.

**▶ Probalo:** reiniciá la app y entrá a **http://localhost:8080/tareas**. Tiene que aparecer `[]`
(una lista vacía: todavía no hay tareas).

### Paso 5: crear una tarea (POST)

Debajo de `listar`, agregá:

```java
    @PostMapping
    public Tarea crear(@RequestBody Tarea tarea) {
        return service.crear(tarea.titulo());
    }
```

- `@PostMapping`: cuando alguien **manda** `POST /tareas`, ejecutá este método.
- `@RequestBody`: la tarea viene en el cuerpo del pedido, en JSON. Spring la convierte en un objeto `Tarea`.
- Del JSON solo usamos el `titulo`: el `id` lo pone el repository.

**▶ Probalo en Swagger:**
1. Reiniciá la app y entrá a **http://localhost:8080/swagger-ui.html**.
2. Abrí **POST /tareas**. En **Request body**, dejá solo el título:
   ```json
   { "titulo": "Estudiar Spring Boot" }
   ```
3. Apretá **Execute**. Abajo, en **Response body**, tiene que aparecer la tarea con `"id": 1`.
4. Creá otra tarea más.
5. Ahora abrí **GET /tareas** → **Execute**: tienen que aparecer las dos.
   (También lo podés ver en **http://localhost:8080/tareas**.)

### Así queda la clase

```java
package com.curso.tareas.controller;

import com.curso.tareas.model.Tarea;
import com.curso.tareas.service.TareaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tareas")
public class TareaController {

    private final TareaService service;

    public TareaController(TareaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Tarea> listar() {
        return service.listar();
    }

    @PostMapping
    public Tarea crear(@RequestBody Tarea tarea) {
        return service.crear(tarea.titulo());
    }
}
```

### Commit

```bash
git add .
git commit -m "Ejercicio 1: listar y crear tareas"
```

---

## Ejercicio 2: buscar, completar y borrar una tarea

### Qué queremos lograr

Poder trabajar con **una** tarea en particular, indicando su número en la dirección:

- `GET /tareas/1` → muestra la tarea 1
- `PUT /tareas/1/completar` → marca la tarea 1 como hecha
- `DELETE /tareas/1` → borra la tarea 1

Y si la tarea no existe, que responda **404** (esto ya funciona solo, por el `@ResponseStatus`
que tiene `TareaNoEncontradaException`).

**Qué vas a usar:** `@PathVariable` · `@PutMapping` · `@DeleteMapping`

### Paso 1: buscar una tarea por su id

En `TareaController`, debajo de `crear`, agregá:

```java
    @GetMapping("/{id}")
    public Tarea buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
```

- `"/{id}"`: la dirección es `/tareas/` y después un número. El `{id}` es un "hueco" que cambia.
- `@PathVariable Long id`: Spring toma el número de la dirección y lo pone en la variable `id`.

**▶ Probalo:** reiniciá la app, creá una tarea en Swagger y entrá a **http://localhost:8080/tareas/1**.
Después probá **http://localhost:8080/tareas/99**: tiene que responder `404` con el mensaje "No existe la tarea 99".

### Paso 2: completar una tarea (PUT)

```java
    @PutMapping("/{id}/completar")
    public Tarea completar(@PathVariable Long id) {
        return service.completar(id);
    }
```

`PUT` se usa para **modificar** algo que ya existe.

**▶ Probalo en Swagger:** creá una tarea, abrí **PUT /tareas/{id}/completar**, poné `1` en `id` y
apretá **Execute**. La respuesta tiene que mostrar `"hecha": true`.

### Paso 3: borrar una tarea (DELETE)

```java
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
```

Devuelve `void` porque no hay nada que mostrar: si salió bien, la respuesta es `200`.

**▶ Probalo en Swagger:** creá dos tareas, borrá la 1 con **DELETE /tareas/{id}** y después mirá
**GET /tareas**: tiene que quedar solo la 2.

> Faltan los `import` de `PathVariable`, `PutMapping` y `DeleteMapping`: **Alt+Enter** en cada uno.

### Commit y push

```bash
git add .
git commit -m "Ejercicio 2: buscar, completar y borrar una tarea"
git push -u origin charla2-ejercicios
```

¡Listo! Pasale al tutor el link de tu rama:
`https://github.com/<tu-usuario>/gestor-tareas-practica/tree/charla2-ejercicios`
