# Sistema de Gestión de Inventario (Versión basada en Ficheros)

## Descripción general

Aplicación de consola en **Java** que gestiona un inventario de productos utilizando **ficheros de texto** como almacenamiento persistente.  
En esta tercera parte del trabajo se elimina completamente el uso de base de datos, y todas las operaciones se realizan directamente sobre:

- `inventario.txt` → almacena los productos  
- `registro.txt` → almacena los movimientos realizados  

La aplicación permite:

- Guardar y cargar el inventario completo desde un fichero.
- Añadir nuevos productos.
- Registrar **entradas** y **salidas** de stock.
- Mostrar el registro completo de movimientos.
- Gestionar el inventario desde un menú de consola.

---

## Requisitos técnicos

| Componente | Versión recomendada |
|-----------|----------------------|
| Java | 17 o superior |
| Eclipse IDE | Cualquier versión |
| Sistema de ficheros | Acceso lectura/escritura |

No se necesita MySQL, JDBC ni librerías externas.

---

## Estructura del proyecto

inventario/
├── model/
│ └── Producto.java
│
├── service/
│ └── FileInventoryService.java
│
├── archivos/
│ ├── inventario.txt
│ └── registro.txt
│
└── Main.java

yaml
Copiar código

---

## Ficheros utilizados

### inventario.txt
Guarda el inventario completo.

Formato:
id_externo;nombre;precio;stock;categoria
1;Bolígrafo azul;0.8;100;Papelería
2;Cuaderno;2.5;50;Papelería

makefile
Copiar código

### registro.txt
Histórico de movimientos.

Formato:
2025-01-20 18:33:12 | ENTRADA | id=1 | cantidad=20
2025-01-20 18:35:44 | SALIDA | id=2 | cantidad=5

yaml
Copiar código

Ambos ficheros se crean automáticamente si no existen.

---

## Ejecución paso a paso

1. Importar el proyecto en **Eclipse**.  
2. Crear la carpeta:
src/archivos/

yaml
Copiar código
3. Añadir los ficheros:
- `inventario.txt`  
- `registro.txt`  
4. Ejecutar `Main.java`.

Si existen datos previos, se cargarán automáticamente.

---

## Menú del programa

=== MENÚ INVENTARIO (FICHEROS) ===

Listar productos

Añadir producto

Registrar ENTRADA de stock

Registrar SALIDA de stock

Guardar inventario en fichero

Mostrar registro de movimientos

Salir

yaml
Copiar código

---

## Ejemplo: añadir producto

--- Nuevo producto ---
id_externo: 10
nombre: Lápiz HB
precio: 0.5
stock: 100
categoría (vacío si no aplica): Papelería
Producto añadido al inventario (en memoria).

yaml
Copiar código

---

## Ejemplo: registrar movimiento

--- Registrar SALIDA ---
id_externo del producto: 3
cantidad: 4
Movimiento registrado y anotado en el fichero de registro.

css
Copiar código

Contenido añadido al registro:

2025-01-20 18:50:12 | SALIDA | id=3 | cantidad=4

yaml
Copiar código

---

## Ejemplo de inventario final

1;Bolígrafo azul;0.8;120;Papelería
2;Cuaderno;2.5;50;Papelería
3;USB 32GB;12.0;20;Tecnología
10;Lápiz HB;0.5;100;Papelería

yaml
Copiar código

---

## Resumen de clases principales

| Clase | Descripción |
|--------|-------------|
| Producto | Modelo que representa cada producto. |
| FileInventoryService | Maneja carga, guardado y movimientos usando ficheros. |
| Main | Controla el menú principal y la interacción con el usuario. |

---

## Autor

**Damián Carrillo Arjones**  
2º DAM — Módulo de Acceso a Datos  
La Otra FP  
Noviembre 2025  

---

## Estado del proyecto

- Versión 100% basada en ficheros  
- Inventario y registro persistentes  
- Menú funcional completamente operativo 