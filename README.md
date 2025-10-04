# 📚 Sistema de Gestión de Biblioteca

Este proyecto corresponde a un **Trabajo Práctico** realizado para la **Universidad Nacional de La Matanza (UNLaM)** en la materia *Programación Básica II*.  
El objetivo es modelar un sistema simple de gestión de biblioteca que permita manejar libros y revistas, con control de inventario y aplicación de **POO** en Java (herencia, abstracción, interfaces y polimorfismo).  
Se validan las funcionalidades mediante **pruebas unitarias con JUnit** en Eclipse IDE.

---

## 🛠️ Tecnologías utilizadas
- **Java 17+**
- **Eclipse IDE**
- **JUnit 4**

---

## 📂 Estructura del proyecto

El proyecto se organiza en los siguientes paquetes:

- `ar.edu.unlam.pb2.dominio` → Clases del dominio:
  - **MaterialBiblioteca** (clase abstracta)  
  - **Libro** (extiende de MaterialBiblioteca e implementa `Prestable`)  
  - **Revista** (extiende de MaterialBiblioteca e implementa `Prestable`)  
  - **Inventario** (gestiona materiales y stock)  
  - **Biblioteca** (coordina inventario y préstamos)  
  - **Prestable** (interfaz que define el contrato de préstamo/devolución)

- `ar.edu.unlam.pb2.test` → Clases de pruebas unitarias:
  - **InventarioTest**
  - **MaterialTest**
  - **LibroTest**
  - **RevistaTest**

---

## ✅ Funcionalidades principales

### 📖 Clases del dominio
- **MaterialBiblioteca**  
  Clase abstracta que define atributos comunes:  
  - Título  
  - Autor  
  - Año de publicación  
  - Código único  
  Incluye `equals` y `hashCode` para comparar por **código**.  

- **Libro**  
  Hereda de MaterialBiblioteca.  
  Atributos: género, ISBN.  
  Implementa la interfaz `Prestable` para permitir préstamo y devolución.  
  Sobrescribe `getDescripcion()` para detallar sus datos.  

- **Revista**  
  Hereda de MaterialBiblioteca.  
  Atributos: número de edición y mes.  
  También implementa `Prestable`.  
  Sobrescribe `getDescripcion()` para detallar sus datos.  

- **Inventario**  
  Administra los materiales con sus cantidades.  
  Funcionalidades:
  - Agregar materiales al inventario.  
  - Actualizar stock (incrementar o decrementar).  
  - Eliminar materiales.  
  - Verificar si un material existe.  
  - Consultar si un material está disponible.  
  - Listar todos los materiales disponibles.  

- **Biblioteca**  
  Coordina el inventario y los préstamos de materiales.  
  Se apoya en la interfaz `Prestable` para aplicar polimorfismo con libros y revistas.  

- **Prestable (Interfaz)**  
  Define los métodos que deben implementar los materiales que pueden ser prestados:  
  - `prestar()`  
  - `devolver()`  
  - `estaPrestado()`  

---

## 🧪 Pruebas unitarias (JUnit)

Se implementaron **tests** para verificar el correcto funcionamiento:

- **InventarioTest**  
  - Agregar materiales y validar stock.  
  - Actualizar y consultar stock.  
  - Eliminar materiales del inventario.  
  - Verificar existencia/disponibilidad de un material.  
  - Listar materiales disponibles.  

- **MaterialTest**  
  - Validar creación de materiales con título y autor.  
  - Usar polimorfismo entre Libro y Revista.  
  - Verificar igualdad de materiales con mismo código.  

- **LibroTest**  
  - Comparación de libros por código (igualdad y diferencia).  
  - Validar descripción del libro.  
  - Verificar préstamo y devolución (interfaz `Prestable`).  

- **RevistaTest**  
  - Comparación de revistas por código.  
  - Validar descripción de revista.  
  - Verificar préstamo y devolución (interfaz `Prestable`).  

---

## 🚀 Cómo ejecutar el proyecto

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/nombre-del-proyecto.git
