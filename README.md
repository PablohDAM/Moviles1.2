# Gestor de Clientes Android

## Instrucciones para abrir y ejecutar el proyecto

1. **Descarga el proyecto**
   - Clona o descarga el repositorio en tu PC.

2. **Abre el proyecto en Android Studio**
   - Selecciona "Open an existing project" y navega a la carpeta del proyecto.

3. **Sincroniza las dependencias**
   - Android Studio lo hace automáticamente. Si tienes problemas, haz clic en "Sync Project with Gradle Files".

4. **Ejecuta la aplicación**
   - Elige un emulador o conecta tu dispositivo Android.
   - Haz clic en el botón "Run" (triángulo verde).

---

## Capturas de pantalla funcionales

<!-- Añade las capturas en tu repositorio (por ejemplo, carpeta `screenshots/`) y enlázalas aquí: -->

1. **Vista vacía cuando no hay clientes**

    Pantalla principal que se muestra cuando no hay ningún cliente almacenado 

   ![Vista cuando la lista está vacía](screenshots/MainViewEmpty.png)


2. **Pantalla principal con lista y búsqueda**

    Vista con barra de búsqueda, contador de clientes y un listado con todos los clientes almacenados en el sistema

   ![Lista de clientes y barra de búsqueda](screenshots/MainViewFull.png)

   
3. **Formulario para añadir o editar cliente**

    Formulario con validación de campos, solo permite correos con formato válido (correo@ejemplo.domino) y que el teléfono solo sean números
    
    Para crear un cliente pulsa el botón "+" de la pantalla principal, y para actualizar un cliente pulsa sobre su cuadro correspondiente en la lista 

   ![Formulario cliente](screenshots/FormActivity.png)

4. **Vista de búsqueda por nombre o correo**

    Escribe en la barra de búsqueda el texto a encontrar

   ![Vista de búsqueda](screenshots/SearchView.png)

5. **Mensaje de confirmación al intentar eliminar un cliente**

    Para eliminar un cliente pulsa el botón de eliminar

   ![Mensaje de confirmación](screenshots/DeleteView.png)


---

 

## Explicación del modelo de datos

El modelo principal del proyecto es la clase `Cliente`:

```kotlin
data class Cliente(
    val id: Int = 0,
    val nombre: String,
    val email: String,
    val telefono: String
)
```

### Descripción de los campos

| Propiedad | Tipo  | Descripción |
|------------|-------|-------------|
| `id` | `Int` | Identificador único del cliente. Es autogenerado por la base de datos. |
| `nombre` | `String` | Nombre completo del cliente. |
| `email` | `String` | Correo electrónico del cliente. |
| `telefono` | `String` | Teléfono de contacto del cliente. |

Esta clase representa la estructura de cada registro en la tabla `clientes` de la base de datos SQLite, permitiendo mapear los datos entre la base y los objetos de la aplicación.

---

##  Operaciones CRUD

Las operaciones para **crear, leer, actualizar y eliminar clientes** se realizan mediante la clase `DBHelper`, que extiende de `SQLiteOpenHelper` y gestiona la base de datos SQLite llamada **`clientesDB`**, con una tabla **`clientes`** definida con las columnas `id`, `nombre`, `email` y `telefono`.

---

###  Crear (Insertar Cliente)

```kotlin
fun insertarCliente(cliente: Cliente): Long
```

Inserta un nuevo registro en la tabla `clientes` usando los valores del objeto `Cliente` (excepto el `id`, que es autogenerado).  
**Devuelve:** el ID del nuevo registro insertado o `-1` si ocurre un error.

---

###  Leer (Listar Clientes)

```kotlin
fun listarClientes(): MutableList<Cliente>
```

Recupera todos los registros de la tabla `clientes`, los convierte en objetos `Cliente` y retorna una lista mutable con ellos.

---

###  Actualizar (Modificar Cliente)

```kotlin
fun actualizarCliente(cliente: Cliente): Int
```

Actualiza el registro existente identificado por `id` con los nuevos valores de `nombre`, `email` y `telefono`.  
**Devuelve:** el número de filas afectadas.

---
###  Eliminar (Borrar Cliente)

```kotlin
fun eliminarCliente(id: Int): Int
```

Elimina el registro de la tabla `clientes` que corresponda al `id` proporcionado.  
**Devuelve:** el número de filas eliminadas.

---

Esta estructura y métodos proporcionan un manejo completo y eficiente de los datos de clientes en la aplicación.
