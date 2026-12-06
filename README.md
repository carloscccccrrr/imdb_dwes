
# Proyecto IMDB DWES

## 1. ¿De qué trata el proyecto?

Este proyecto consiste en trabajar con una base de datos de películas parecida a IMDB. La idea es poder consultar información sobre películas, actores, directores y géneros, además de gestionar usuarios, comentarios y listas de películas.

## 2. Tecnologías utilizadas

Para realizar el proyecto he utilizado:

- Java 21.
- Spring Boot.
- Spring Data JPA.
- Hibernate.
- MariaDB.
- Maven.
- IntelliJ IDEA.
  git add README.md
## 3. Organización del proyecto

He organizado el proyecto en varios paquetes para tener el código más ordenado:

- **model:** contiene las clases de las entidades, como Movie, Actor, Director o User.
- **repository:** contiene los repositorios que utilizo para hacer las consultas a la base de datos.
- **app:** contiene la clase que ejecuta las comprobaciones del proyecto.
- **resources:** contiene los archivos de configuración y los archivos SQL.

## 4. Cómo ejecutar el proyecto

Para ejecutar el proyecto hay que tener instalado Java 21 y MariaDB.

Después hay que crear la base de datos utilizando el archivo `imdb_dwes_entidades.sql` y comprobar que los datos de conexión están correctamente configurados en `application.properties`.

Una vez hecho esto, se abre el proyecto en IntelliJ IDEA y se ejecuta la clase `ImdbDwesApplication`.

El archivo `imdb_dwes_relaciones.sql` se carga automáticamente al iniciar la aplicación.

## 5. Comprobaciones realizadas

He realizado diez comprobaciones para asegurarme de que las consultas y las relaciones entre las entidades funcionan correctamente.

Entre ellas están la búsqueda de la película Matrix, la consulta de su reparto, la filmografía de Kevin Bacon, las películas de Quentin Tarantino, las películas de ciencia ficción y las diez películas mejor valoradas.

También he comprobado la creación de usuarios, comentarios y listas de películas, además de añadir y eliminar una película de prueba.

Todas las comprobaciones se han ejecutado correctamente.

## 6. Algunas decisiones del proyecto

He utilizado diferentes tipos de relaciones entre las entidades dependiendo de cómo se relacionan los datos.

Por ejemplo, una película puede tener varios actores y directores, y un actor puede participar en varias películas. Para representar los personajes que interpreta cada actor he creado la entidad Role.

También he utilizado repositorios para realizar las consultas a la base de datos y evitar tener que escribir todas las consultas manualmente.

## 7. Uso de inteligencia artificial

He utilizado ChatGPT como ayuda durante el desarrollo del proyecto, principalmente para resolver dudas, entender algunos errores y recibir orientación sobre cómo configurar y organizar el código.

También me ha servido para comprender mejor algunas partes de Spring Boot, JPA y las relaciones entre las entidades.
