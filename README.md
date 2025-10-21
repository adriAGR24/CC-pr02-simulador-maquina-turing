# Práctica 2 - Simulador de Máquina de Turing Determinista

Este proyecto consiste en un simulador de Máquina de Turing Determinista: el programa lee la definición de una Máquina de Turing desde un fichero, procesa una lista de cadenas y muestra para cada una de ellas:

- Si la MT se ha parado en un estado de aceptación o no.
- El contenido de la cinta, indicando la posición en la que se encuentra la cabeza de L/E.
- En el caso de una Máquina de Turing Multicinta, también se muestran las cintas auxiliares y la posición de sus respectivas cabezas de L/E.

## Características del simulador

En este proyecto se ha desarrollado un programa que simula una Máquina de Turing con las siguientes características:

- Escritura y movimientos simultáneos.
- Posibles movimientos: izquierda (`L`), derecha (`R`) y no movimiento (`S`).
- Cinta infinita en ambas direcciones.

## Formato del fichero de la MT

Los elementos de la Máquina de Turing se introducirán en tiempo de ejecución del programa utilizando un fichero de texto con el siguiente formato:

```
# Comentarios
q1 q2 q3 …              # conjunto Q
a1 a2 a3 …              # conjunto Σ
A1 A2 A3 …              # conjunto Γ
q1                      # estado inicial
b                       # símbolo blanco
q2 q3                   # conjunto F
k                       # número de cintas
qi (ai)^k qj (aj m)^k   # función de transición
...                     # cada una de las transiciones en una línea distinta
```

## Máquinas de Turing diseñadas

### Primera Máquina

Máquina de Turing que reconoce el lenguaje L = { a^nb^m | m > n, n > 0 }.

```txt
# Ejemplo de una MT
# MT que reconoce el lenguaje L = { a^nb^m | m > n, n > 0 }
q0 q1 q2 q3 q4 q5
a b
a b X Y .
q0
.
q5
1
q0 a q1 X R
q0 Y q3 Y R
q1 a q1 a R
q1 Y q1 Y R
q1 b q2 Y L
q2 a q2 a L
q2 Y q2 Y L
q2 X q0 X R
q3 Y q3 Y R
q3 b q4 b R
q4 b q4 b R
q4 . q5 . S
```

**Ruta del fichero:** turing-machines-examples/exercise1.txt

### Segunda Máquina

Máquina de Turing que recibe como parámetro una cadena compuesta por símbolos 'a' y 'b'. La MT debe sustituir la cadena por el número de símbolos 'a', seguido del número de símbolos 'b' separados por un símbolo blanco. El número se codificará como n = 1^(n+1). La cabeza de L/E debe quedar al principio del resultado.

```txt
# Ejemplo de una MT
# MT que reciba como parámetro una cadena compuesta por símbolos ‘a’ y ‘b’.
# La MT debe sustituir la cadena por el número de símbolos ‘a’, seguido del
# número de símbolos ‘b’ separados por un símbolo blanco. El número se
# codificará como n = 1^(n+1).
q0 q1 q2 q3
a b
a b 1 .
q0
.
q3
3
q0 a . . q0 . R 1 R . S
q0 b . . q0 . R . S 1 R
q0 . . . q1 . L . S 1 S
q1 . . 1 q1 1 L . S 1 L
q1 . . . q2 . L 1 S . S
q2 . 1 . q2 1 L 1 L . S
q2 . . . q3 . R . S . S
```

**Ruta del fichero:** turing-machines-examples/exercise2.txt

## Estructura del repositorio

- `src/` - código fuente Java organizado por paquetes (entrada, núcleo, componentes, utilidades, etc.).
- `bin/` - salida de compilación (generada por los scripts).
- `turing-machines-examples/` - ejemplos de ficheros de Máquinas de Turing.
- `strings-examples/` - ejemplos de ficheros de cadenas a computar.
- `runProgram.sh` - script minimo que compila y lanza `turing.machine.Main`, pasando todos los argumentos literales.

Principales clases:

- `turing.machine.Main` - punto de entrada del programa.
- `turing.machine.utils.ArgumentsParser` - parseador de argumentos de línea de comandos.
- `turing.machine.io.ReadMultiTapeTuringMachine` - lector del fichero que describe la MT.
- `turing.machine.simulation.TuringMachineSimulator` - coordina la simulación sobre varias cadenas.
- `turing.machine.core.MultiTapeTuringMachine` - implementación de la MT.

## Requisitos

- Java JDK 11 o superior (recomendado). Algunas utilidades del código usan APIs disponibles a partir de Java 11 (por ejemplo `String.repeat`).
- bash (scripts de ejecución proporcionados).

## Compilar y Ejecutar

El proyecto se compila con `javac`. El script incluido invoca la compilación automáticamente, pero puedes compilar manualmente:

```bash
mkdir -p bin
javac -g -d bin $(find src -name "*.java")
```

La opción `-g` incluye símbolos de depuración (útil para depurar en VS Code).

Hay dos maneras sencillas de ejecutar:

1) Usando `runProgram.sh` para compilar y ejecutar, pasando los argumentos que necesites:

```bash
# ejemplos
./runProgram.sh -m turing-machines-examples/example1.txt -s strings-examples/example1.txt
```

2) Compilar manualmente y ejecutar java directamente:

```bash
# compilar
mkdir -p bin
javac -g -d bin $(find src -name "*.java")

# ejecutar (todos los args pasados después se envían a main)
java -cp bin turing.machine.Main -m turing-machines-examples/example1.txt -s strings-examples/example1.txt
```

> **Nota:** `runProgram.sh` simplemente compila y ejecuta automáticamente la misma clase `turing.machine.Main`, reenviando todos los parámetros que les pases.

## Uso del programa

El programa principal espera argumentos en este formato:

- `-m <machine_file>`: The file containing the turing machine definition.
- `-s <strings_file>`: The file containing the strings to compute over.

Ejemplo completo:

```bash
./runProgram.sh -m turing-machines-examples/example1.txt -s strings-examples/example1.txt
```

Si el parseador detecta `-h` o `--help` imprimirá la ayuda y saldrá.

## Ejemplos incluidos

- `turing-machines-examples/` y `strings-examples` contienen varios ejemplos de MT y cadenas de prueba. Úsalos para verificar el funcionamiento en tu entorno.