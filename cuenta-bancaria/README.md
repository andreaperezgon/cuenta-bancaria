# Cuenta Bancaria 🏦

Proyecto desarrollado en Java que simula el funcionamiento básico de diferentes tipos de cuentas bancarias.

El objetivo del ejercicio es practicar conceptos de programación orientada a objetos como la **herencia**, la **encapsulación**, la **sobrescritura de métodos** y la realización de **tests unitarios**.

## Funcionalidades

El proyecto cuenta con una clase principal `Cuenta` y dos clases que heredan de ella:

- `CuentaAhorros`
- `CuentaCorriente`

### Cuenta

La clase `Cuenta` permite:

- Consignar dinero.
- Retirar dinero siempre que exista saldo suficiente.
- Calcular el interés mensual.
- Generar el extracto mensual.
- Consultar los datos de la cuenta.

### Cuenta de ahorros

La cuenta de ahorros puede estar activa o inactiva dependiendo de su saldo.

- La cuenta está activa cuando el saldo es igual o superior a 10.000.
- Solo permite consignaciones y retiros cuando está activa.
- Si se realizan más de 4 retiros, se cobra una comisión de 1.000 por cada retiro adicional.
- Después de generar el extracto mensual se vuelve a comprobar si la cuenta está activa.

### Cuenta corriente

La cuenta corriente permite realizar retiros superiores al saldo disponible.

- Si el retiro supera el saldo, se genera un sobregiro.
- Las consignaciones permiten reducir el sobregiro pendiente.
- Si la consignación supera el sobregiro, el dinero restante se añade al saldo.
- El extracto mensual utiliza el comportamiento heredado de `Cuenta`.

## Estructura del proyecto

```text
src
├── main
│   └── java
│       └── org
│           └── factoriaf5
│               ├── App.java
│               ├── Cuenta.java
│               ├── CuentaAhorros.java
│               └── CuentaCorriente.java
│
└── test
    └── java
        └── org
            └── factoriaf5
                ├── CuentaTest.java
                ├── CuentaAhorrosTest.java
                └── CuentaCorrienteTest.java
```

## Tecnologías utilizadas

- Java
- Maven
- JUnit 5
- JaCoCo
- Visual Studio Code
- Git y GitHub
- diagrams.net

## Tests

El proyecto cuenta con tests unitarios para comprobar el comportamiento de las diferentes cuentas.

Se han probado, entre otros casos:

- Consignaciones.
- Retiros.
- Intentos de retirar una cantidad superior al saldo.
- Cálculo del interés mensual.
- Extracto mensual.
- Activación e inactivación de cuentas de ahorro.
- Comisiones por retiros adicionales.
- Generación de sobregiro.
- Reducción del sobregiro mediante consignaciones.

Para ejecutar los tests:

```bash
mvn test
```

## Cobertura

La cobertura de los tests se ha comprobado utilizando **JaCoCo**.

Para generar el informe:

```bash
mvn clean jacoco:prepare-agent test jacoco:report
```

El informe se genera en:

```text
target/site/jacoco/index.html
```

El proyecto alcanza una cobertura superior al **70 %** requerido.
![test](testcuenta-1.png)

## Diagrama UML

El proyecto incluye un diagrama UML donde se representa la relación de herencia entre las clases:

`CuentaAhorros` y `CuentaCorriente` heredan de la clase `Cuenta`.
![UML](UML-Cuenta-bancaria.png)

## Autora

Proyecto realizado por **Andrea Pérez** como ejercicio de Java en **Factoría F5**.