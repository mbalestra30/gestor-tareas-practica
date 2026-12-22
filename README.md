# Gestor de tareas: práctica de la ruta de Java

Este es el proyecto que vamos construyendo charla a charla. En la **charla 1** hicimos un gestor de tareas
en consola, con un menú y capas (service y repository).

Hoy, **charla 2**: el mismo gestor, pero como una **API web** con **Spring Boot**. El menú de consola se va,
y en su lugar las tareas se manejan desde el navegador.

## Qué necesitás

- JDK 17 o superior
- IntelliJ IDEA
- Tu fork de este repositorio (lo hicimos en la charla 1). Si no lo tenés, mirá [Si no tenés fork](#si-no-tenés-fork).

No hace falta instalar Maven: el proyecto trae `mvnw`, que lo descarga solo.

## Qué cambió desde la charla 1

Partimos de la solución de la charla 1 (los 5 ejercicios resueltos) y le agregamos Spring Boot:

| Qué | Para qué |
|---|---|
| `pom.xml` con Spring Boot, el starter web y Swagger | Que el proyecto sea una aplicación web |
| `GestorTareasApplication` | Reemplaza al `Main`: al darle ▶ levanta un servidor en `http://localhost:8080` |
| Se borró el `Main` con el menú | Ya no usamos la consola |
| `@Service` en `TareaService` y `@Repository` en `TareaRepositoryEnMemoria` | Spring crea esos objetos solo (ya no hacemos `new`) |
| `@ResponseStatus(NOT_FOUND)` en `TareaNoEncontradaException` | Si una tarea no existe, la API responde **404** |
| `InicioController` | Un ejemplo de controller: responde en `http://localhost:8080` |
| `application.properties` | La configuración de la app (puerto, Swagger) |

## Cómo empezar

### 1. Traé la rama `charla2` a tu proyecto

Tu fork solo tiene la rama `charla1`. La `charla2` está en el repositorio original, así que hay que traerla.

1. Abrí en IntelliJ el proyecto de la charla 1 (el clon de tu fork).
2. Si tenés cambios sin guardar en git, hacé un commit antes (**Ctrl+K**).
3. Abrí la terminal de IntelliJ (**Alt+F12**) y escribí estos 3 comandos, **uno por uno**:

```bash
git remote add upstream https://github.com/mbalestra30/gestor-tareas-practica.git
git fetch upstream
git switch -c charla2-ejercicios upstream/charla2
```

- El primero le dice a git dónde está el repositorio original (lo llamamos `upstream`).
  Si responde `remote upstream already exists`, no pasa nada: seguí con el siguiente.
- Tu `origin` no cambia: **`origin` es tu fork** (ahí subís lo tuyo) y **`upstream` es el repo del curso** (de ahí traés la rama).
- El segundo descarga las ramas del original.
- El tercero crea **tu** rama `charla2-ejercicios`, a partir de `charla2`. Ahí vas a trabajar.

4. Si IntelliJ muestra un cartel **Load Maven Project**, apretalo. Esperá a que termine de descargar
   (la barra de abajo deja de moverse; la primera vez tarda un par de minutos).

### 2. Corré la aplicación

1. Abrí `src/main/java/com/curso/tareas/GestorTareasApplication.java` y apretá el ▶ verde al lado de `main`.
2. Abajo aparece mucho texto. Cuando veas `Started GestorTareasApplication`, ya está corriendo.
3. En el navegador, entrá a **http://localhost:8080**. Tiene que decir "¡La API del gestor de tareas está funcionando!".
4. Entrá a **http://localhost:8080/swagger-ui.html**: ahí vas a probar la API.

Para frenarla, apretá el cuadrado rojo ■ de arriba. **Cada vez que cambies código, frená y volvé a darle ▶.**

> Si aparece `Port 8080 was already in use`, es que la app ya estaba corriendo: frená la anterior con ■.

### 3. Hacé los ejercicios

Seguí [EJERCICIOS.md](EJERCICIOS.md), paso a paso. Al terminar cada ejercicio, hacé un commit.

### 4. Subí tu trabajo a tu fork

```bash
git push -u origin charla2-ejercicios     # la primera vez; después alcanza con git push
```

Y pasale al tutor el link: `https://github.com/<tu-usuario>/gestor-tareas-practica/tree/charla2-ejercicios`

## Si no tenés fork

1. Arriba a la derecha de esta página, apretá **Fork** → **Create fork**.
2. En tu fork, botón verde **Code** → copiá la URL.
3. En IntelliJ: **File → New → Project from Version Control**, pegá la URL y **Clone**.
4. Seguí desde el paso 1 de [Cómo empezar](#cómo-empezar), punto 3.

## ¿Te trabaste?

La solución está en este repositorio (el original), en la rama `charla2-solucion`: entrá a **Commits** y
abrí el del ejercicio. En verde está el código que se agrega. Primero intentalo vos.

## Ramas de este repositorio

| Rama | Qué tiene |
|---|---|
| `charla1` | Punto de partida de la charla 1 (consola) |
| `charla1-solucion` | Solución de la charla 1: un commit por ejercicio |
| `charla2` | Punto de partida de la charla 2: Spring Boot ya configurado |
| `charla2-solucion` | Solución de la charla 2: un commit por ejercicio |
