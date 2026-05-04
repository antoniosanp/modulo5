package com.riwi.talent.model;

public record EmpleadoRecord(
    int id,
    String nombre,
    double salario,
    int edad,
    String departamento
) {
    @Override
    public String toString() {
        return String.format("%d | %-12s | %8.2f | %3d | %-15s", id, nombre, salario, edad, departamento);
    }
}
