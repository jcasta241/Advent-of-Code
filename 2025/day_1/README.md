# Advent of Code - Day 1

This directory contains the solution for **Advent of Code - Day 1** challenge.

## Overview

- **Language:** Java 21
- **Build Tool:** Gradle 8.3
- **Framework:** Spring Boot 3.2.1
- **Libraries:** Lombok

## How the Project Works

This project is designed to solve Advent of Code - Day 1 using a structured approach with Spring Boot and Lombok.

### Key Components

Spring Boot: Handles dependency injection, automatically wiring the orchestrator and services when the application starts. The application runs through a command-line runner, which executes the orchestrator as soon as the program launches.

Lombok: Reduces boilerplate in the model and service classes, so we don’t need to manually write constructors, getters, or setters.

Rotation Class: Represents a single rotation command, containing a direction (left or right) and a distance (the number of steps to rotate).

### Algorithm Overview

The orchestrator reads the input file from the resources folder. Each line in the file represents a rotation, like moving left 50 steps or right 25 steps.

Each line is parsed into a Rotation object, capturing the direction and distance.

The orchestrator passes each Rotation to the RotationService, which updates the current state according to the rotation: moving left decreases the state, moving right increases it.

This process repeats sequentially for every rotation in the input file, producing the final state after all rotations are applied.

### Input

The input for the challenge is located in src/main/resources/input.txt, with each line formatted as a rotation command, e.g., L50 or R25.