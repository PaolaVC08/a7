# Programa 7 - Correlacion, significancia, regresion e intervalo de prediccion

Dadas dos listas de numeros x (estimado) y y (real), calcula paso a paso:
correlacion r y r^2, significancia (tail area), regresion lineal (beta0 y beta1),
prediccion mejorada yk y el intervalo de prediccion al 70% (UPI y LPI).

## Ejecutar sin Maven

    cd src/main/java
    javac *.java
    java App        # los 4 tests
    java App 1      # solo el test 1 (1, 2, 3 o 4)

## Pruebas y cobertura (Maven)

    mvn clean verify
    # reporte de cobertura: target/site/jacoco/index.html

## Los 4 tests

| Test | x | y | xk |
|---|---|---|---|
| 1 | tamano proxy estimado (Tabla 1 del kit) | tamano real | 386 |
| 2 | tamano proxy estimado (Tabla 1 del kit) | horas reales | 386 |
| 3 | proxy estimado, programas 3 a 6 | tamano real | proxy del programa 7 |
| 4 | proxy estimado, programas 3 a 6 | horas reales | proxy del programa 7 |

Los datos de los tests 3 y 4 estan en `TestData.java` (OWN_...). Son de EJEMPLO:
reemplazalos por los datos reales de tus programas.

## Clases

| Clase | Que hace |
|---|---|
| `App` | Corre los tests y compara contra los valores esperados del kit |
| `TestData` | Datos de los 4 tests |
| `Analysis` | Junta todos los calculos y escribe el reporte paso a paso |
| `Regression` | Sumas, promedios, beta0, beta1, r y r^2 |
| `Significance` | x, p y tail area (usa la integral de la t) |
| `PredictionInterval` | sigma, t(0.35), Range, UPI y LPI |
| `Logic`, `SimpsonIntegration`, `GammaFunction` | Integral de la t (Programa 5) |
| `SearchX` | Busca x dado p (Programa 6), para t(0.35, dof) |
| `Output` | Escribe archivos |

## Jenkins

El `Jenkinsfile` tiene 3 etapas: Build (`mvn package`), Test (`mvn test` + reporte JUnit)
y Deliver (ejecuta los 4 tests).
