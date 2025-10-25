# Laboratorio 05: Aplicación Web CRUD de Empleados

Este proyecto es una aplicación web completa (Full Stack) que implementa un sistema de autenticación de usuarios y un CRUD (Crear, Leer, Actualizar, Eliminar) para la gestión de empleados, siguiendo una arquitectura por capas.

## 🚀 Tecnologías Utilizadas

* **Backend:** Java 17, Spring Boot, Spring Data JPA
* **Frontend:** React, Vite, Axios
* **Base de Datos:** PostgreSQL

## 📋 Requisitos Previos

* Java JDK 17 o superior.
* IntelliJ IDEA (o tu IDE de Java preferido).
* Node.js (v18 o superior).
* VSCode (o tu editor de frontend preferido).
* PostgreSQL (y pgAdmin o un cliente de BD).

---

## ⚙️ Instrucciones de Instalación y Ejecución

Sigue estos 3 pasos para ejecutar el proyecto:

### 1. Configuración de la Base de Datos

1.  Abre PostgreSQL y crea una nueva base de datos llamada `lab05_db`.
2.  Abre una herramienta de consulta (Query Tool) para esa base de datos.
3.  Copia y ejecuta el contenido completo del archivo `script (1).txt` (incluido en este repositorio) para crear las tablas (`usuarios`, `departamentos`, `empleados`) e insertar los datos de ejemplo.

* **Usuarios de prueba para el Login:**
    * `login`: **jorge** / `clave`: **1234**
    * `login`: **max** / `clave`: **1234**

### 2. Ejecutar el Backend (Spring Boot)

1.  Abre la carpeta `lab05-backend` con IntelliJ IDEA.
2.  Navega a `src/main/resources/application.properties`.
3.  **Importante:** Modifica las siguientes líneas con tus credenciales de PostgreSQL:
    ```properties
    spring.datasource.username=tu_usuario_postgres
    spring.datasource.password=tu_clave_postgres
    ```
4.  Ejecuta la aplicación desde `Lab5Application.java`.
5.  El servidor backend correrá en `http://localhost:8080`.

### 3. Ejecutar el Frontend (React + Vite)

1.  Abre la carpeta `lab05-frontend` con VSCode.
2.  Abre una nueva terminal integrada en VSCode.
3.  Instala las dependencias (solo la primera vez):
    ```bash
    npm install
    ```
4.  Inicia el servidor de desarrollo:
    ```bash
    npm run dev
    ```
5.  Abre la URL que te indica la terminal (usualmente `http://localhost:5173`) en tu navegador.

---

## 🧪 Pruebas de API (Bruno)

La carpeta `TEST-Bruno` contiene una colección para la herramienta **Bruno** y así poder probar los endpoints de la API del backend (Login y CRUD de Empleados) de forma independiente.
