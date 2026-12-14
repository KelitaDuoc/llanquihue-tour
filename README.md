# 🧭 Llanquihue Tour App

## 👤 Autor del proyecto

- **Nombre completo:** Kelita Arias
- **Asignatura:** Desarrollo Orientado a Objetos I
- **Carrera:** Analista Programador Computacional

---

## 📘 Descripción del sistema

Este proyecto corresponde a la Actividad Sumativa de la Semana 8 de Desarrollo Orientado a Objetos I.

La aplicación permite gestionar distintas entidades relacionadas con la agencia turística Llanquihue Tour utilizando conceptos de Programación Orientada a Objetos como herencia, interfaces, polimorfismo y colecciones genéricas.

Además, incorpora una interfaz gráfica desarrollada con JFrame que permite registrar entidades y visualizar su información de forma sencilla.

---

## 🎯 Objetivo de la Semana 8

Implementar una solución orientada a objetos que integre:

- Interfaces.
- Herencia.
- Polimorfismo.
- Colecciones genéricas.
- Uso de instanceof.
- Interfaz gráfica de usuario (GUI).

---

## 🧱 Estructura del proyecto

```plaintext
src
└── main
    ├── java
    │
    ├── data
    │   ├── GestorDatos.java
    │   ├── GestorServicios.java
    │   └── GestorEntidades.java
    │
    ├── model
    │   ├── Registrable.java
    │   ├── ServicioTuristico.java
    │   ├── RutaGastronomica.java
    │   ├── PaseoLacustre.java
    │   ├── ExcursionCultural.java
    │   ├── Guia.java
    │   ├── Vehiculo.java
    │   └── Tour.java
    │
    └── ui
        ├── Main.java
        └── VentanaLlanquihue.java

    └── resources
        └── tours.txt
```

---

## ⚙️ Funcionalidades

- Implementación de interfaces.
- Herencia entre clases.
- Polimorfismo.
- Uso de ArrayList.
- Uso de instanceof.
- Gestión de servicios turísticos.
- Gestión de guías.
- Gestión de vehículos.
- Interfaz gráfica con JFrame.
- Validación básica de datos.
- Visualización de información en pantalla.

---

## 🧩 Clases e interfaces utilizadas

### Registrable

Interfaz que define el método:

```java
String mostrarResumen();
```

Permite tratar distintas entidades de manera uniforme.

### ServicioTuristico

Clase base que representa un servicio turístico.

### RutaGastronomica

Subclase de ServicioTuristico que representa rutas gastronómicas.

### PaseoLacustre

Subclase de ServicioTuristico que representa paseos lacustres.

### ExcursionCultural

Subclase de ServicioTuristico que representa excursiones culturales.

### Guia

Representa un guía turístico de la agencia.

### Vehiculo

Representa un vehículo utilizado por la agencia.

### GestorEntidades

Administra una colección de objetos Registrable y utiliza instanceof para identificar los distintos tipos de entidades.

### VentanaLlanquihue

Interfaz gráfica desarrollada con JFrame para registrar y visualizar entidades.

### Main

Punto de entrada principal de la aplicación.

---

## ✅ Conceptos aplicados

- Programación Orientada a Objetos.
- Encapsulamiento.
- Herencia.
- Polimorfismo.
- Interfaces.
- Colecciones Genéricas.
- JFrame.
- Manejo básico de eventos.
- instanceof.

---

## ▶️ Instrucciones para ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Esperar que Maven cargue las dependencias.
3. Ejecutar la clase Main.java.
4. Seleccionar un tipo de entidad.
5. Ingresar los datos solicitados.
6. Presionar el botón Agregar.
7. Visualizar el resumen generado en la interfaz gráfica.

---

## 🔗 Repositorio GitHub

https://github.com/KelitaDuoc/llanquihue-tour

---

© Duoc UC | Desarrollo Orientado a Objetos I
