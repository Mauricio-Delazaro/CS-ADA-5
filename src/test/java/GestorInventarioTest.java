import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GestorInventarioTest {

    private GestorInventario gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorInventario();
    }

    // Para calcularPrecioFinal 

    @Test
    void calcularPrecioFinal_clienteFrecuente_aplicaDescuentoAdicionalDel5Porciento() {
        // Arrange
        double precioBase = 100.0;
        double porcentajeDescuento = 10.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, true);

        // Assert
        assertEquals(85.5, resultado);
    }

    @Test
    void calcularPrecioFinal_descuentoCero_devuelvePrecioBase() {
        // Arrange
        double precioBase = 100.0;
        double porcentajeDescuento = 0.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, false);

        // Assert
        assertEquals(100.0, resultado);
    }

    @Test
    void calcularPrecioFinal_descuentoCien_devuelveCero() {
        // Arrange
        double precioBase = 100.0;
        double porcentajeDescuento = 100.0;

        // Act
        double resultado = gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, false);

        // Assert
        assertEquals(0.0, resultado);
    }

    @Test
    void calcularPrecioFinal_descuentoNegativo_lanzaExcepcion() {
        // Arrange
        double precioBase = 100.0;
        double porcentajeDescuento = -10.0;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
            () -> gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, false));
    }

    @Test
    void calcularPrecioFinal_descuentoMayorA100_lanzaExcepcion() {
        // Arrange
        double precioBase = 100.0;
        double porcentajeDescuento = 150.0;

        // Act y Assert
        assertThrows(IllegalArgumentException.class,
            () -> gestor.calcularPrecioFinal(precioBase, porcentajeDescuento, false));
    }

    // Para hayStockSuficiente 

    @Test
    void hayStockSuficiente_stockIgualASolicitado_devuelveTrue() {
        // Arrange
        int stockActual = 10;
        int cantidadSolicitada = 10;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertTrue(resultado);
    }

    @Test
    void hayStockSuficiente_stockMenorQueSolicitado_devuelveFalse() {
        // Arrange
        int stockActual = 3;
        int cantidadSolicitada = 5;

        // Act
        boolean resultado = gestor.hayStockSuficiente(stockActual, cantidadSolicitada);

        // Assert
        assertFalse(resultado);
    }

    // Para generarCodigoLote 

    @Test
    void generarCodigoLote_categoriaValida_normalizaYConcatenaNumero() {
        // Arrange
        String categoria = "  bebidas ";
        int numero = 15;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertEquals("BEBIDAS-15", resultado);
    }

    @Test
    void generarCodigoLote_categoriaNula_devuelveNull() {
        // Arrange
        String categoria = null;
        int numero = 1;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLote_categoriaVacia_devuelveNull() {
        // Arrange
        String categoria = "   ";
        int numero = 1;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLote_numeroCero_devuelveNull() {
        // Arrange
        String categoria = "ropa";
        int numero = 0;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertNull(resultado);
    }

    @Test
    void generarCodigoLote_numeroNegativo_devuelveNull() {
        // Arrange
        String categoria = "ropa";
        int numero = -5;

        // Act
        String resultado = gestor.generarCodigoLote(categoria, numero);

        // Assert
        assertNull(resultado);
    }
}
