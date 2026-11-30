package com.example;

/**
 * Administra las operaciones básicas del inventario,
 * permitiendo calcular precios finales, verificar existencias
 * y generar códigos de identificación para los lotes.
 *
 * Esta clase incluye validaciones para evitar operaciones
 * con precios, descuentos o números de lote inválidos.
 *
 * @author Tu nombre
 * @version 1.0
 */
public class GestorInventario {

    /**
     * Calcula el precio final de un producto aplicando el
     * porcentaje de descuento correspondiente. Si el cliente
     * es frecuente, se aplica un descuento adicional del 5%
     * sobre el precio obtenido.
     *
     * @param precioBase precio original del producto.
     * @param porcentajeDescuento porcentaje de descuento que
     *                             se aplicará al producto.
     * @param esClienteFrecuente indica si el cliente recibe
     *                           el descuento adicional del 5%.
     * @return precio final del producto después de aplicar
     *         los descuentos correspondientes.
     * @throws IllegalArgumentException si el precio base es
     *         negativo o el descuento está fuera del intervalo
     *         permitido de 0 a 100.
     */
    public double calcularPrecioFinal(double precioBase,
            double porcentajeDescuento,
            boolean esClienteFrecuente) {

        if (precioBase < 0) {
            throw new IllegalArgumentException(
                    "El precio no puede ser negativo");
        }

        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException(
                    "El descuento debe estar entre 0 y 100");
        }

        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }

        return total;
    }

    /**
     * Verifica si existe suficiente inventario para satisfacer
     * una solicitud de productos. La cantidad disponible puede
     * ser exactamente igual a la cantidad solicitada.
     *
     * @param stockActual cantidad de productos disponibles
     *                    en el inventario.
     * @param cantidadSolicitada cantidad de productos que
     *                           se desean solicitar.
     * @return true si el inventario es suficiente y los valores
     *         son válidos; false en caso contrario.
     */
    public boolean hayStockSuficiente(int stockActual,
            int cantidadSolicitada) {

        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }

        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera un código de identificación para un lote utilizando
     * la categoría del producto en mayúsculas y su número.
     * El código resultante tiene el formato CATEGORIA-NUMERO.
     *
     * @param categoria nombre o categoría del producto.
     * @param numero número de identificación del lote,
     *               que debe ser mayor que cero.
     * @return código del lote generado o null si la categoría
     *         es nula o está vacía.
     * @throws IllegalArgumentException si el número del lote
     *         es cero o negativo.
     */
    public String generarCodigoLote(String categoria, int numero) {

        if (categoria == null || categoria.isBlank()) {
            return null;
        }

        if (numero <= 0) {
            throw new IllegalArgumentException(
                    "El número de lote debe ser mayor que cero");
        }

        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
