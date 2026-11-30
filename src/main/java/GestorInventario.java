/**
 * Aplica las reglas de negocio del inventario: precio final de venta,
 * disponibilidad de stock y generación de códigos de lote.
 *
 * @author Mauricio De lazaro
 * @version 1.1
 */
public class GestorInventario {

    /**
     * Crea un gestor de inventario. No requiere configuración porque la
     * clase no guarda estado.
     */
    public GestorInventario() {
    }

    /**
     * Calcula el precio a cobrar aplicando los descuentos en cascada: primero
     * el porcentaje promocional y después si el cliente es frecuente, un 5%
     * adicional sobre el precio ya rebajado (10% + 5% equivale a 14.5%, no 15%).
     *
     * @param precioBase          precio de lista, mayor o igual a 0
     * @param porcentajeDescuento descuento promocional entre 0 y 100
     * @param esClienteFrecuente  si el cliente recibe el 5% adicional por lealtad
     * @return el precio final, entre 0 y {@code precioBase}
     * @throws IllegalArgumentException si el precio es negativo o el descuento
     *                                  está fuera del rango 0-100, ya que
     *                                  produciría un cobro incorrecto
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Indica si hay existencias para surtir un pedido completo. Vender hasta
     * la última unidad es válido, por eso un stock igual a lo solicitado sí
     * alcanza.
     *
     * @param stockActual        unidades disponibles
     * @param cantidadSolicitada unidades pedidas, mayor que 0
     * @return {@code true} si el stock alcanza; {@code false} si no alcanza o
     *         si el stock es negativo o la cantidad no es positiva
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el código de un lote con formato {@code CATEGORIA-NUMERO}. La
     * categoría se normaliza (sin espacios extremos y en mayúsculas) para que
     * una misma categoría siempre produzca el mismo código.
     *
     * @param categoria nombre de la categoría, no nulo ni en blanco
     * @param numero    número de lote, mayor que 0
     * @return el código de lote, por ejemplo {@code BEBIDAS-15}, o
     *         {@code null} si la categoría o el número son inválidos
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (categoria == null || categoria.isBlank() || numero <= 0) {
            return null;
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
