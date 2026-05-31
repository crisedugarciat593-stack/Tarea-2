

Actualización de formato en el documento README

# Sistema de Contenido Audiovisual - MVC

Proyecto final desarrollado para la asignatura de Programación Orientada a Objetos. Este sistema permite gestionar un catálogo interactivo de contenidos multimedia aplicando principios de Código Limpio y Arquitectura de Software.

Objetivos del Proyecto
* Aplicar el patrón de diseño **Modelo-Vista-Controlador (MVC)** para separar la lógica de negocio de la interfaz de usuario.
* Implementar persistencia de datos mediante la lectura y escritura de **archivos CSV**.
* Refactorizar el código base para cumplir con los **5 principios SOLID**.
* Garantizar la calidad del software mediante **pruebas unitarias con JUnit**.

 Nuevas Clases y Funcionalidades
Además de las clases base (`Película`, `SerieDeTV`, `Documental`), se incluyeron las siguientes subclases personalizadas:
CursoOnline: Diseñada para gestionar el progreso en certificaciones técnicas y plataformas de estudio.
TransmisionGaming: Estructurada para registrar métricas de gameplays y pruebas de rendimiento en títulos exigentes como *Elden Ring* o *Red Dead Redemption 2*, capturando la resolución y el título del videojuego.

Instrucciones de Instalación y Uso
1. Clona este repositorio en tu entorno local:
   `git clone https://github.com/tu-usuario/Tarea-2.git`
2. Abre el proyecto en tu IDE (Eclipse o Visual Studio Code).
3. Asegúrate de tener configurado el JDK 17 o superior.
4. Ejecuta el archivo `src/poo/Main.java` (o `PruebaAudioVisual.java`) para iniciar la consola interactiva.
5. Utiliza el menú numérico para ver el catálogo, agregar nuevo contenido o guardar los cambios en el archivo `catalogo_audiovisual.csv`.

Pruebas Unitarias
El proyecto incluye una suite de pruebas automatizadas en la carpeta `test/`. Para ejecutarlas en VS Code, instala la extensión "Test Runner for Java" y presiona el botón "Run Tests" sobre la clase `PeliculaTest.java`.