# Caja de la cafetería — demo de TestFX

Demo para la exposición de Mantenimiento y Evolución del Software.

Requisitos: JDK 17 o superior y Maven.

```
mvn javafx:run          # abre la aplicación
mvn test                # tests con ventana: se ve el robot haciendo clic
mvn test -Pheadless     # tests sin pantalla (lo que hace GitHub Actions)
```

## Guion de la demo

1. En `main`: `mvn test` → 3 tests en verde.
2. `git checkout ticket-42` (ticket: "que el precio acepte coma, 2,50").
   El cambio parece inofensivo, pero al sacar el descuento a un método
   se ha escrito `precio * 0.2` en vez de `precio * 0.8`.
3. `mvn test` → falla `estudiantePagaUn20PorCientoMenos`:
   esperaba `2,00 €`, la pantalla muestra `0,50 €`.
4. Se corrige `0.2` → `0.8`, `mvn test` → verde otra vez.
