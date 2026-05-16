# 📦 Sistema de Gestión - 

## 📌 Descripción del proyecto

Este proyecto fue desarrollado en Java como parte de la preentrega del proyecto integrador de TechLab.

La aplicación consiste en un sistema de gestión de productos y pedidos ejecutado por consola, permitiendo:

* Registrar productos.
* Listar productos.
* Buscar productos.
* Actualizar productos.
* Eliminar productos.
* Crear pedidos.
* Validar stock.
* Listar pedidos realizados.

El proyecto fue desarrollado aplicando conceptos fundamentales de Programación Orientada a Objetos (POO), colecciones, manejo de excepciones y organización modular mediante paquetes.

---

# 🎯 Objetivos cumplidos

Durante el desarrollo del proyecto se aplicaron los siguientes conceptos:

## ✔ Variables y tipos de datos

Se utilizaron distintos tipos de datos:

* `int` → IDs, stock y cantidades.
* `double` → precios y cálculos de totales.
* `String` → nombres y categorías.
* `boolean` → validaciones lógicas.

---

# ✔ Programación Orientada a Objetos (POO)

Se implementó una estructura basada en clases y objetos.

## Clases principales

### `Producto`

Representa un producto dentro del sistema.

Contiene:

* id
* nombre
* precio
* stock
* categoria

También implementa:

* getters
* setters
* encapsulamiento

---

### `Pedido`

Representa un pedido realizado por el usuario.

Contiene:

* id
* lista de productos agregados
* cálculo del total del pedido

---

### `LineaPedido`

Representa cada producto agregado a un pedido.

Permite:

* asociar un producto
* guardar la cantidad solicitada
* calcular subtotales

---

### `ProductoService`

Clase encargada de la lógica de negocio.

Implementa:

* guardar productos
* listar productos
* buscar productos
* actualizar productos
* eliminar productos

Esta separación mejora la organización y reutilización del código.

---

### `MenuProducto`

Clase encargada de la interacción con el usuario.

Muestra el menú principal y ejecuta las distintas funcionalidades del sistema.

---

### `Main`

Clase principal del proyecto.

Contiene el método:

```java
public static void main(String[] args)
```

Desde esta clase comienza la ejecución del programa.

---

# ✔ Encapsulamiento

Los atributos de las clases fueron declarados como `private`.

El acceso a los datos se realiza mediante:

* getters
* setters

Esto permite:

* proteger la información
* validar datos
* mejorar la seguridad del sistema

Ejemplo:

```java
private String nombre;
```

---

# ✔ Colecciones

Se utilizaron listas dinámicas mediante `ArrayList`.

## Ejemplos utilizados

```java
ArrayList<Producto>
```

```java
ArrayList<Pedido>
```

```java
ArrayList<LineaPedido>
```

Esto permitió almacenar datos dinámicamente durante la ejecución del programa.

---

# ✔ Menú interactivo

El sistema funciona mediante un menú por consola que se repite hasta seleccionar la opción de salida.

Opciones implementadas:

1. Agregar producto
2. Listar productos
3. Buscar producto
4. Actualizar producto
5. Eliminar producto
6. Crear pedido
7. Listar pedidos
8. Salir

---

# ✔ Validaciones

Se implementaron validaciones para evitar errores durante la ejecución.

Ejemplos:

* Validar stock disponible.
* Evitar ingresar texto donde se esperan números.
* Verificar existencia de productos.

---

# ✔ Manejo de excepciones

Se utilizaron bloques:

```java
try
```

```java
catch
```

para evitar que el sistema se cierre ante errores del usuario.

---

## Excepciones personalizadas

### `StockInsuficienteException`

Se creó una excepción personalizada para controlar errores relacionados con el stock.

Ejemplo:

```java
throw new StockInsuficienteException(
    "Stock insuficiente"
);
```

---

### `ProductoNoEncontradoException`

Permite manejar errores cuando un producto no existe.

---

# ✔ Organización por paquetes

El proyecto fue dividido en paquetes para mantener una estructura modular y ordenada.

## Estructura utilizada

```text
com.techlab.ecommerce
com.techlab.ecommerce.model
com.techlab.ecommerce.service
com.techlab.ecommerce.ui
com.techlab.ecommerce.util
com.techlab.ecommerce.exception
com.techlab.ecommerce.pedido
```

---

# ✔ Funcionamiento del sistema

## Agregar productos

El usuario puede ingresar:

* nombre
* precio
* stock
* categoría

Los productos quedan almacenados en memoria utilizando `ArrayList`.

---

## Listar productos

Muestra:

* ID
* nombre
* precio
* stock
* categoría

---

## Buscar y actualizar productos

Permite localizar productos mediante el ID y modificar:

* nombre
* precio
* stock
* categoría

---

## Eliminar productos

El sistema permite eliminar productos existentes.

---

## Crear pedidos

El usuario puede:

1. seleccionar productos
2. indicar cantidades
3. validar stock
4. calcular el total
5. descontar stock automáticamente

---

## Listar pedidos

Muestra:

* número de pedido
* productos asociados
* cantidades
* subtotales
* total final

---

# ✔ Conceptos aplicados

Durante el desarrollo se aplicaron:

* clases y objetos
* encapsulamiento
* colaboración entre clases
* colecciones
* excepciones
* validaciones
* herencia
* modularización
* menú interactivo
* programación orientada a objetos

---

# 🚀 Tecnologías utilizadas

* Java
* Visual Studio Code
* Java Extension Pack
* Consola PowerShell

---

# ▶ Cómo ejecutar el proyecto

## 1. Abrir la carpeta del proyecto en Visual Studio Code

Abrir:

```text
techlab_final
```

---

## 2. Entrar a la carpeta src desde terminal

```powershell
cd src
```

---

## 3. Compilar el proyecto

```powershell
javac com/techlab/ecommerce/Main.java
```

---

## 4. Ejecutar el programa

```powershell
java com.techlab.ecommerce.Main
```

---

# ✅ Conclusión

Este proyecto permitió aplicar de manera práctica los conocimientos fundamentales de Java y Programación Orientada a Objetos.

Se desarrolló una aplicación modular, organizada y funcional capaz de gestionar productos y pedidos mediante consola, utilizando buenas prácticas de programación y estructuras profesionales de desarrollo.
