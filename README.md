# GestorInventario

Módulo de inventario que calcula precios finales, verifica stock y genera códigos de lote.

## Estructura

- `src/main/java`: código fuente (`GestorInventario.java`).
- `src/test/java`: pruebas unitarias con JUnit 5 (`GestorInventarioTest.java`).
- `docs/`: documentación HTML generada con Javadoc.

## Uso

Ejecutar las pruebas:

```
mvn test
```

Generar la documentación:

```
javadoc -d docs -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -author -version src/main/java/GestorInventario.java
```

## Cambios en la versión 1.1

### Defectos corregidos

- `calcularPrecioFinal`: ahora rechaza descuentos menores a 0 o mayores a 100 con `IllegalArgumentException`.
- `hayStockSuficiente`: un stock igual a la cantidad solicitada ahora se considera suficiente (antes usaba `>` en lugar de `>=`).
- `generarCodigoLote`: ahora devuelve `null` si el número de lote es 0 o negativo.

### Pruebas

- Se agregó `GestorInventarioTest` con 12 pruebas JUnit 5 (estructura AAA) que cubren casos normales y límite.

### Documentación

- Se documentaron la clase y sus métodos públicos con Javadoc y se generó el HTML en `docs/`.
- Se agregó `.gitignore` para excluir `target/`.
