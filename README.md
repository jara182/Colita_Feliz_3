Aplicación móvil: Colita Feliz

Profesor: Diego Patricio Cares Gonzalez

Alumnos: Javier Jara / Renato castro / Brandon Arellano

Sección: DESARROLLO DE APLICACIONES MOVILES 010V



1 - Descripción General del proyecto

Colita Feliz es una aplicación móvil desarrollada en Android utilizando Kotlin y Jetpack Compose, cuyo objetivo es presentar información relacionada con perros y razas caninas, consumiendo datos desde una API externa y gestionando información de usuarios y mascotas de forma estructurada.
El proyecto fue desarrollado como parte del ramo Desarrollo Móvil, cumpliendo con los requerimientos técnicos solicitados, incluyendo consumo de API, arquitectura organizada, generación de APK y firma de la aplicación.

2 – Tecnologías utilizadas

•	Lenguaje: Kotlin
•	Framework UI: Jetpack Compose
•	Arquitectura: Separación por capas (UI – Repository – Data – Model)
•	Gestión de dependencias: Gradle Kotlin DSL (.kts)
•	Consumo de API REST: Retrofit + Gson
•	Carga de imágenes: Coil

•	SDK Android:
o	minSdk: 24
o	targetSdk: 34
o	compileSdk: 34

3 - Estructura del Proyecto

La aplicación sigue una estructura clara y organizada según lo aprendido durante el semestre:

<img width="391" height="557" alt="image" src="https://github.com/user-attachments/assets/0290c388-ae09-496c-bece-0af7cf7b0dbf" />


4 – Arquitectura y organización del proyecto

El proyecto está organizado en capas, separando responsabilidades:

•	UI: Pantallas y componentes creados con Jetpack Compose.
•	Repository: Encargados de manejar la lógica de acceso a datos.

•	Data:
o	remote: Consumo de la API externa de razas de perros.
o	ds: Almacenamiento y gestión de datos locales en memoria.
•	Model: Clases de datos (Dog, User) que representan las entidades del sistema.

Esta separación permite un código más mantenible, legible y escalable.

5 - Consumo de API

La aplicación consume datos desde una API externa de razas de perros, implementada mediante:

•	Retrofit para la comunicación HTTP.
•	Gson Converter para la serialización y deserialización de JSON.

Las interfaces DogBreedApi y DogBreedApiService definen los endpoints necesarios para obtener información de razas caninas.

6 - Interfaz de usuario

La interfaz está desarrollada completamente con Jetpack Compose, utilizando:

•	Componentes composables reutilizables
•	Navegación entre pantallas
•	Temas y estilos definidos en el módulo ui/theme

Esto permite una UI moderna, declarativa y adaptable a distintos tamaños de pantalla.

7 - Generación de la APK

La interfaz está desarrollada completamente con Jetpack Compose, utilizando:

•	Componentes composables reutilizables
•	Navegación entre pantallas
•	Temas y estilos definidos en el módulo ui/theme

Esto permite una UI moderna, declarativa y adaptable a distintos tamaños de pantalla.

8 - Firma de la aplicación

La aplicación fue firmada correctamente mediante un keystore de release, lo que permite:

•	Instalación en dispositivos reales
•	Validación mediante herramientas oficiales como apksigner
•	Cumplimiento de los requisitos de entrega académica

9 - Pruebas unitarias 

El proyecto incluye dependencias para pruebas:

•	JUnit para pruebas unitarias
•	Espresso para pruebas instrumentadas
•	Compose UI Test para pruebas de interfaz

Estas dependencias permiten validar el correcto funcionamiento de la aplicación.





