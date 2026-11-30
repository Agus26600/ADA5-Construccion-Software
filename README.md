# ADA 5: Pruebas Unitarias, Corrección de Defectos y Documentación con Javadoc

**Asignatura:** Construcción de Software  
**Institución:** Facultad de Matemáticas - Universidad Autónoma de Yucatán (UADY)  
**Autor:** Agustín Emanuel Dzib Martínez  

---

## Descripción del Proyecto
Módulo de gestión de inventario (`GestorInventario.java`) refactorizado, validado mediante pruebas automatizadas con **JUnit 5** y documentado con **Javadoc** bajo un flujo de control de versiones aislado (`feature-pruebas-doc` integrado a `main`).

---

## Cambios Realizados

### 1. Corrección de Defectos en `GestorInventario.java`
A partir de la ejecución de las pruebas unitarias, se identificaron y corrigieron los siguientes errores en la lógica de negocio:

* **`calcularPrecioFinal`:**
  * *Defecto:* No validaba porcentajes de descuento fuera de rango (negativos o mayores al 100%), permitiendo cálculos con precios inflados o negativos.
  * *Solución:* Se incorporó la validación del rango permitido (`0%` a `100%`), lanzando `IllegalArgumentException` ante valores inválidos, y se aseguró la aplicación secuencial del descuento base y el 5% adicional para clientes frecuentes.
* **`hayStockSuficiente`:**
  * *Defecto:* Utilizaba una comparación estricta (`stockActual > cantidadSolicitada`) y una validación deficiente en la cantidad solicitada, rechazando pedidos cuando el inventario disponible era exactamente igual al solicitado.
  * *Solución:* Se corrigió la condición a `stockActual >= cantidadSolicitada` y se validó que tanto el stock como la cantidad solicitada cumplan con las reglas mínimas (`stockActual >= 0` y `cantidadSolicitada > 0`).
* **`generarCodigoLote`:**
  * *Defecto:* Aceptaba números de lote negativos o iguales a cero sin restricción.
  * *Solución:* Se agregó la validación para exigir números de lote positivos (`numero > 0`), manteniendo el formateo limpio en mayúsculas (`CATEGORIA-NUMERO`) y el retorno `null` cuando la categoría es nula o está en blanco.

### 2. Pruebas Unitarias (`GestorInventarioTest.java`)
* Implementación de casos de prueba independientes siguiendo el patrón **AAA (Arrange, Act, Assert)** y los principios **FIRST**.
* Cobertura de escenarios nominales, valores límite (descuento del 0% y 100%, stock exacto igual a la solicitud) y manejo de excepciones/entradas inválidas (precios negativos, categorías vacías o nulas, lotes $\le 0$).
* Uso de aserciones específicas de JUnit 5 (`assertEquals`, `assertTrue`, `assertFalse`, `assertNull` y `assertThrows`) sin lógica condicional dentro de los tests.

### 3. Documentación Técnica (Javadoc)
* Documentación completa de la clase `GestorInventario` y sus métodos públicos mediante bloques `/** ... */`, detallando propósito, reglas de negocio y contratos de entrada/salida.
* Inclusión de etiquetas estándar (`@author`, `@version`, `@param`, `@return` y `@throws`).
* Generación de la documentación HTML navegable dentro del directorio `docs/` (`docs/index.html`).