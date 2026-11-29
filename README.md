# UPS_POO_TAREAUNIDAD4_CODIGO_LIMPIO
Proyecto para manejo de datos de contenidos multimedia con múltiples opciones de agregación de datos.
Descripción de la aplicación
 Funcionalidad

 La aplicación consiste en un catálogo de contenido audiovisual controlado mediante un menú de consola. Permite registrar y consultar cinco clases de contenido: películas (con sus actores), series de TV (con sus temporadas), documentales (con sus investigadores), videopodcasts y videojuegos. El menú ofrece opciones para mostrar el catálogo completo, buscar por título sin diferenciar entre mayúsculas y minúsculas, añadir nuevos contenidos, guardar el estado vigente en un archivo CSV y volver a cargarlo. Al arrancar, el programa recupera automáticamente los datos guardados y, al cerrarse, consulta si se quieren guardar los cambios.

 Mejoras respecto al proyecto original

 El proyecto original generaba objetos de muestra en un único programa y los mostraba en pantalla. Cada clase contaba con su propio método mostrarDetalles() y varias llamadas repetidas a System. out, por lo que el modelo combinaba los datos con su presentación. Tampoco incluía persistencia, validaciones ni pruebas.

 Manejo de archivos. Se incorporó la lectura y escritura de archivos CSV. Cada fila corresponde a un contenido, y las listas de actores, temporadas e investigadores se incluyen en esa misma fila. Al leer, el repositorio comprueba los datos: si una fila contiene un tipo desconocido, una cantidad incorrecta de campos o un número no válido, genera una excepción que señala el número de línea.

 Código limpio. Se quitó la impresión del modelo. Ahora, cada clase presenta sus datos mediante getDetalles(), mientras que únicamente la vista se encarga de imprimir. Actor e Investigador extienden una clase Persona, evitando duplicar nombre y apellido. Se cambiaron los nombres de elementos poco claros (Videojuegos pasó a Videojuego, y temporadas a cantidadTemporadas). También se añadieron validaciones: no se permite un título vacío ni una duración menor o igual a cero. Las listas se ofrecen como inmodificables.

 Principios SOLID. Cada clase se ocupa de una única responsabilidad: el modelo almacena los datos, el catálogo administra la colección, el repositorio se encarga de leer y escribir, la vista presenta la información y el controlador coordina. Para cumplir con el principio abierto/cerrado, cada tipo cuenta con su propio mapper CSV, por lo que incorporar un tipo nuevo no requiere cambiar el repositorio. Las interfaces LectorContenido y EscritorContenido están separadas, en línea con la segregación de interfaces. El controlador recibe sus dependencias mediante el constructor y solo interactúa con interfaces; Main es el único punto donde se instancian las clases concretas, aplicando la inversión de dependencias. Todas las subclases pueden sustituir a su clase base, y una prueba lo comprueba.

 Patrón MVC. El modelo agrupa las clases de negocio y el catálogo. VistaConsola constituye la vista e implementa la interfaz VistaContenido. El controlador almacena las opciones del menú en un mapa, solicita los datos a la vista, instancia los objetos del modelo y recurre al repositorio para persistirlos. Al depender de la interfaz de la vista, es posible sustituir la consola por otra interfaz sin modificar el controlador.

 Pruebas unitarias: Se desarrollaron pruebas con JUnit para el modelo, el catálogo, el repositorio CSV (también para los casos de error) y el controlador. Estas últimas trabajan con una vista falsa y un repositorio en memoria, por lo que no requieren una consola ni archivos reales.

 Implementación en el nuevo proyecto:
 El código se distribuyó en los paquetes modelo, persistencia, vista y controlador; Main funciona como punto de entrada y el archivo datos/contenidos. csv contiene datos de ejemplo. La estructura respeta el formato de Maven (src/main/java y src/test/java) e incluye un pom. xml.
