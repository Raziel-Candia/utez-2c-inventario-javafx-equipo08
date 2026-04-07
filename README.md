# utez-2c-inventario-javafx-equipo08
Trabajo integrador de Albarran Candia Alondra Raziel y Osorio Martinez Alan Eduardo

# Descripcion del sistema 
Sistema desarrollado para poder gestionar de mejor manera una tienda de abarrotes, como el total de ventas, precios, y nombre del producto,
codigo del producto, en numero de pasillo donde se emcuntra el dicho producto.
En este mismo sistema podremos gestionar las ventas y tambien podremos actualizar, eliminar el producto o la lista completa.

# Como ejecutar
Para poder correr el programa en tu computadora,sigue los siguientes pasos:
**Abrir el proyecto**
* Abre intellij IDEA
Selecciona "Open" y elige la carpeta raiz del proyecto 
** Configurar el jdk **
* Asegurarse de tener configurado el "java"
** compilar y ejecutar **
* localizar la clase principal que contiene el metodo public static void main
* da clic derecho sobre el archivo y seleccione **Run**
* O presiona el boton verde (play) en la parte superior
* El programa se ejecutara en la consola integrada de intellij.

## Explicación del archivo (formato y ubicación)
*   **Ubicación del código:**
    *   Los archivos fuente se encuentran en la ruta:
        `src/main/java/com/example/crud_inventariodeproductos`
    * Dentro de esta carpeta se encuentran todos los programas necesarios para que la aplicación funcione correctamente. Además, en la carpeta principal (raíz) del proyecto se encuentra el archivo donde se guarda la información.
    * 
*   **Archivos principales y su función:**
    *   **`HelloApplication.java`**: Clase principal que contiene el método `main` y sirve para iniciar la aplicación.
    *   **`HelloController.java`**: Maneja la lógica de la interfaz y las acciones del usuario.
    *   **`Producto.java`**: Define la estructura y atributos de un producto (Modelo de datos).
    *   **`RepositorioProducto.java`**: Contiene los métodos para realizar las operaciones CRUD sobre los productos.
    *   **`Launcher.java`**: Punto de entrada alternativo para ejecutar la aplicación.
*   **Archivo de datos:**
    *   **Ubicación:** Se encuentra en la **raíz del proyecto** con el nombre `inventario.csv`.
    *   **Formato:** Es un archivo de texto plano donde la información está organizada y separada por comas `,`, lo que permite almacenar y leer los datos del inventario de manera estructurada.
