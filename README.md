# OOP-OilTank

A basic OOP exercise in Java. Models an oil tank with a fixed capacity where content is always kept within bounds.

## Overview

The `OilTank` class enforces a simple invariant: content stays between `0` and the tank's capacity. All operations — adding, removing, transferring between tanks — respect this automatically through clamping.

The class also includes utility methods for comparing tanks by fill percentage, finding the tank with the most free space, and creating copies.

A full JUnit 5 test suite (`OilTankTest`) covers normal behaviour, edge cases, and null handling.

## Setup

- **Java 11**
- **IntelliJ IDEA** — open the project and run `OilTankTest` directly. JUnit 5 is already configured in the module.

## Author

Loïck Sansen
