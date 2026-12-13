# Taquillas de cine

Simulación en Java de la venta de entradas de un cine sin venta por Internet. Las taquillas abren 30 minutos antes de la película, los clientes van llegando a varias colas de tamaño limitado y cada taquilla les vende la entrada de uno en uno. Sirve para saber cuántas taquillas hacen falta.

Cada taquilla y el generador de clientes son hilos. Las colas se protegen con un semáforo y el aviso de cine lleno se hace con `wait` y `notify`.

Al terminar muestra:

- Cuántos clientes vieron la película.
- Cuántos se quedaron sin entrada.
- Cuánto tiempo (simulado) duró la venta.

## Requisitos

| Qué | Versión | Para qué |
|---|---|---|
| JDK | 17 o superior | Compilar y ejecutar |
| Maven | 3.9 | Compilar desde la terminal |
| Eclipse (opcional) | Con soporte para Java 17 | Ejecutar desde el IDE |
| Git | Cualquiera | Descargar el proyecto |

El programa no usa librerías externas. El `pom.xml` solo declara JUnit para pruebas.

## Cómo ejecutarlo

```bash
git clone https://github.com/robertoestudiar-creator/taquillas-cine.git
cd taquillas-cine
mvn compile
java -cp target/classes org.cuatrovientos.psp.taquillas_cine.Main
```

En Eclipse: **File → Import → Existing Maven Projects**, elegir la carpeta y ejecutar `Main` como **Java Application**.

Con la configuración inicial la simulación tarda unos 3 minutos reales y los resultados salen al final.

## Configuración

Todo está en `Config.java`. Después de cambiar algo hay que volver a compilar.

| Constante | Valor inicial | Significado |
|---|---|---|
| `DURACION_SEGUNDO` | 100 | Milisegundos reales que dura un segundo simulado |
| `ASIENTOS` | 200 | Capacidad del cine |
| `NUMERO_COLAS` | 4 | Colas para esperar |
| `CAPACIDAD_COLA` | 10 | Personas que caben en cada cola |
| `NUMERO_TAQUILLAS` | 2 | Taquillas abiertas |
| `TIEMPO_CUESTA_VENDER_ENTRADA_MINIMO` | 20 s | Venta más rápida |
| `TIEMPO_CUESTA_VENDER_ENTRADA_MAXIMO` | 30 s | Venta más lenta |
| `CLIENTES_POR_MINUTO_MINIMO` | 10 | Llegadas mínimas por minuto |
| `CLIENTES_POR_MINUTO_MAXIMO` | 15 | Llegadas máximas por minuto |
| `TIEMPO_MINUTO` | 60 s | Duración de un minuto simulado |
| `DURACION_VENTA` | 30 min | Tiempo que están abiertas las taquillas |

## Estructura

| Clase | Qué hace |
|---|---|
| `Main` | Crea los objetos, arranca y para los hilos y muestra los resultados |
| `Cine` | Guarda quién ha entrado y avisa cuando se llena |
| `Taquilla` | Hilo que saca un cliente de la cola más larga y le vende la entrada |
| `GeneradorClientes` | Hilo que mete clientes en la cola más corta. Si todas están llenas, se van |
| `Cola` | Una cola con capacidad limitada |
| `Cliente` | Cada persona de la cola |
| `Config` | Parámetros de la simulación |

## Posibles problemas

| Problema | Solución |
|---|---|
| `UnsupportedClassVersionError` o `NoSuchMethodError` | Se está usando un Java anterior a 17. Comprobar con `java -version` |
| Eclipse marca error en `nextInt` | El proyecto viene con `JavaSE-1.8`. Cambiar el JRE y el nivel del compilador a 17 en las propiedades del proyecto |
| Los acentos salen mal en la consola de Windows | Ejecutar con `java -Dstdout.encoding=UTF-8 -cp target/classes ...` |
| Parece que no hace nada | Es normal: los resultados salen al final. Para ir más rápido, bajar `DURACION_SEGUNDO` |
| `mvn compile` falla la primera vez | Maven necesita Internet para descargar sus complementos |
