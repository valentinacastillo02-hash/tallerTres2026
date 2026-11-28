# tallerTres2026

El proyecto consiste en el desarrollo de un juego basado en la  selección y utilización de   de monstruos para su utilizarlos en minijuegos y así guardar  en detalle los puntaje y jugadores.

El programa permite crear cuatro tipos de monstruos: zombies, vampiros, momias y hombres lobo. Cada uno posee atributos como: vida, velocidad, fuerza y resistencia, además de características particulares de cada uno. Para asegurar el correcto funcionamiento del juego, se implementan métodos de validación que verifican las opciones  ingresadas como validas y sus datos como validos tambien.
En términos generales, el objetivo del proyecto es desarrollar un sistema que integre la programación orientada a objetos, el manejo de colecciones dinámicas, la validación de datos y la manipulación de archivos, permitiendo administrar los distintos elementos necesarios para el funcionamiento del juego.
Integrantes
- Integrante 1: Valentina Castillo

Usuario GitHub:https://github.com/valentinacastillo02-hash.

Estructura del proyecto
El proyecto está desarrollado en Java y utiliza programación orientada a objetos para organizar sus funcionalidades mediante distintas clases e interfaces.
El proyecto contempla los siguientes objetos principales:
Monstrous: representa la estructura general de los monstruos y contiene sus atributos y funcionalidades comunes.
Zombie: representa al monstruo zombie, incorporando como característica particular la fuerza de mordida.
vampiro: representa al vampiro y contempla atributos específicos, como la velocidad de vuelo y la resistencia al sol.
Momia: representa a la momia e incorpora la longitud de sus vendajes como atributo particular.
hombreLobo: representa al hombre lobo, incluyendo su ferocidad y fase lunar.
Jugador: permite representar a los jugadores del sistema, almacenando sus nombres y puntajes históricos.
contratoPrincipal: corresponde a la interfaz que establece los métodos que debe implementar la clase administradora interfaceImple.


En cuanto al almacenamiento permanente, se utilizan archivos de texto para conservar los registros de monstruos y jugadores.

Durante la ejecución, el programa permitirá realizar las operaciones correspondientes a la administración de monstruos y jugadores, incluyendo la carga de registros, validación de atributos, selección de monstruos y consulta de puntajes históricos.

