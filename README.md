# Laboratorio Hamming (7,4)

Aplicación de escritorio en Java Swing para codificar datos, simular un canal ruidoso y detectar y corregir un error de un bit usando el código Hamming (7,4).

## Requisitos

- JDK 8 o superior.

## Compilar

Desde la carpeta principal del repositorio, ejecuta:

```bash
javac src/*.java
```

## Ejecutar

```bash
java -cp src Main
```

## Cómo probarlo

1. Ingresa una palabra de 4 bits, por ejemplo `1011`.
2. En posición del error, escribe `3` para cambiar el bit 3, o `0` para elegir una posición aleatoria.
3. Pulsa **1. Codificar**.
4. Pulsa **2. Simular canal ruidoso**.
5. Pulsa **3. Decodificar y corregir**.
6. Revisa el resultado y los datos recuperados.

El código Hamming (7,4) agrega 3 bits de paridad a los 4 bits de datos. El decodificador calcula el síndrome para localizar y corregir un error de un bit.
