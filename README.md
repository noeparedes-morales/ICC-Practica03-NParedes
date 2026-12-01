# Práctica 3. Contestadora de teléfono
**Autor:** Noé Paredes Morales. 

**Asignatura:** Introducción a Ciencias de la Computación. 

<p align="justify">
Esta práctica desarrolló un programa interactivo que simula el funcionamiento básico de una contestadora telefónica con capacidad por
omisión para 10 mensajes. Incluye una implementación propia para el manejo, almacenamiento y lectura de mensajes utilizando arreglos 
de objetos en un paradigma de Programación Orientada a Objetos.
</p>

## Algoritmo desarrollado

<p align="justify">
El programa está organizado en dos clases principales. Cada una tiene una función diferente: una se encarga de modelar los mensajes 
individuales y la otra de administrar el arreglo de mensajes e interactuar con el usuario mediante un menú.
</p>

<div align="justify">
  
* **Clase** `Mensaje` **:** permite representar un mensaje telefónico con su contenido en texto y un estado booleano que indica si ya fue escuchado. Incluye constructores (por omisión, con contenido y de copia), métodos inspectores y modificadores, así como los métodos `escuchar()` que devuelve el texto y marca el mensaje como escuchado; y `fueEscuchado()` para consultar su estado.

* **Clase** `Contestadora`**:** se encarga de gestionar un arreglo de objetos `Mensaje` con capacidad para 10 mensajes por omisión o una capacidad personalizada. Al agregar un mensaje busca la primera casilla disponible (`null` o ya escuchada) y registra su orden de llegada para poder identificar siempre el mensaje más reciente sin escuchar. A su vez, permite reproducir todos los mensajes pendientes contabilizando cuántos fueron leídos e incluye el método `main` para controlar la interacción con el usuario.

</div>

## Instrucciones de compilación y ejecución

Para correr este programa desde la terminal, siga estos pasos:

1. Clone este repositorio en su máquina local usando `git clone` [https://github.com/noeparedes-morales/ICC-Practica03-NParedes/tree/main/NParedes/practica03/src/icc]. 
   Alternativamente, puede descargarlo como archivo ZIP desde GitHub y descomprimirlo.
2. Abra su aplicación de Terminal.
3. Navegue hasta el directorio donde guardó los archivos `.java`. Por ejemplo, para la carpeta NParedes en su Escritorio, use: `cd~/Desktop/NParedes`
4. Compile ambos archivos simultáneamente con el compilador de Java: `javac Mensaje.java Contestadora.java`. Una vez compilados se generarán
   los archivos `.class` correspondientes a cada archivo.
5. Ejecute `java Contestadora`.
