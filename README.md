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

El modelo principal es la clase `Cliente`:

```koltin
data class Cliente(
    val id: Int = 0,
    val nombre: String,
    val email: String,
    val telefono: String
)
```
- **Tabla SQLite:**  
  El proyecto usa SQLite para almacenar los clientes.
  - Cada cliente tiene un `id`, `nombre`, `email` y `telefono`.
  - Las operaciones CRUD se gestionan con la clase `DBHelper` que hereda de `SQLiteOpenHelper`.

- **Listas y búsqueda:**  
  - Los clientes se muestran en un `RecyclerView` permitiendo editar, eliminar y filtrar en tiempo real por nombre o correo.
