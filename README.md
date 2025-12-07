# Ejercicio 7 – Simple Repetition (Codeforces 2093C)

Este repositorio contiene dos soluciones al problema [Simple Repetition - Codeforces 2093C](https://codeforces.com/problemset/problem/2093/C) de la plataforma Codeforces. 

## 🧠 Enunciado Resumido

Dado un número `x` y una cantidad `k`, se genera un nuevo número `y` repitiendo `k` veces la representación decimal de `x`. Se debe determinar si el número `y` resultante es primo.

**Entrada:**
- Un número `t` (cantidad de casos de prueba)
- Para cada caso de prueba:
  - Dos enteros `x` y `k` (número base y cantidad de repeticiones)

**Salida:**
- Para cada caso, imprimir "YES" si el número generado es primo, o "NO" en caso contrario.

## 🚀 Soluciones Implementadas

### ✅ Solución Cándida

- **Enfoque:** Generar el número completo repitiendo `x` `k` veces y verificar su primalidad probando todos los divisores hasta `y-1`.
- **Complejidad:** O(y)
- **Ventaja:** Fácil de implementar y entender.
- **Desventaja:** Muy lenta para valores grandes de `y`.

### ⚡ Solución Óptima

- **Enfoque:** Analiza condiciones especiales del problema para evitar generar el número completo. Verifica primalidad solo cuando es necesario.
- **Complejidad:** O(√x)
- **Ventaja:** Muy eficiente y evita operaciones costosas innecesarias.
- **Desventaja:** Requiere un análisis más detallado del problema para comprenderla.

## 🧪 Ejemplo de Entrada
3  
13 1  
13 2  
1 2  

## ➡️Salida esperada
YES  
NO  
YES  

## ⚙️ Tecnologías utilizadas

- *Apache NetBeans IDE*: 23  ![NetBeans](https://img.shields.io/badge/Apache_NetBeans-23-orange.svg)
- *Java Development Kit (JDK)*: 21  ![Java](https://img.shields.io/badge/Java-21-blue.svg)
- *Lenguaje*: Java
