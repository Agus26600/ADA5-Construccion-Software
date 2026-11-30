package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestorInventarioTest {

    @Test
    void probarCalcularPrecioFinal() {

        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double sinDescuento =
                gestor.calcularPrecioFinal(100, 0, false);

        double descuentoCompleto =
                gestor.calcularPrecioFinal(100, 100, false);

        double clienteFrecuente =
                gestor.calcularPrecioFinal(100, 0, true);

        // Assert
        assertEquals(100.0, sinDescuento, 0.001);
        assertEquals(0.0, descuentoCompleto, 0.001);
        assertEquals(95.0, clienteFrecuente, 0.001);

        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100, -10, false));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(100, 150, false));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.calcularPrecioFinal(-100, 10, false));
    }

    @Test
    void probarHayStockSuficiente() {

        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        boolean stockExacto = gestor.hayStockSuficiente(10, 10);
        boolean stockMayor = gestor.hayStockSuficiente(15, 10);
        boolean stockInsuficiente = gestor.hayStockSuficiente(5, 10);
        boolean stockNegativo = gestor.hayStockSuficiente(-5, 2);
        boolean cantidadInvalida = gestor.hayStockSuficiente(10, 0);

        // Assert
        assertTrue(stockExacto);
        assertTrue(stockMayor);
        assertFalse(stockInsuficiente);
        assertFalse(stockNegativo);
        assertFalse(cantidadInvalida);
    }

    @Test
    void probarGenerarCodigoLote() {

        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        String codigo = gestor.generarCodigoLote("medicamento", 10);
        String categoriaNula = gestor.generarCodigoLote(null, 10);
        String categoriaVacia = gestor.generarCodigoLote("   ", 10);

        // Assert
        assertEquals("MEDICAMENTO-10", codigo);
        assertNull(categoriaNula);
        assertNull(categoriaVacia);

        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("medicamento", -5));

        assertThrows(IllegalArgumentException.class,
                () -> gestor.generarCodigoLote("medicamento", 0));
    }
}
