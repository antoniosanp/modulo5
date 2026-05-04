package com.riwi.talent.controller;

import com.riwi.talent.model.EmpleadoDAO;
import com.riwi.talent.model.EmpleadoDAOImpl;
import com.riwi.talent.model.EmpleadoRecord;
import java.util.List;
import java.util.Scanner;
import com.riwi.talent.model.EmpleadoRecord;

public class TalentController {
    private final EmpleadoDAO dao = new EmpleadoDAOImpl();

    public void createEmpleado(String nombre, double salario, int edad, String departamento) {
        if (edad < 0 || salario < 0) {
            throw new IllegalArgumentException("Invalid data");
        }
        dao.create(new EmpleadoRecord(0, nombre, salario, edad, departamento));
    }

    public List<EmpleadoRecord> listEmpleados() {
        return dao.readAll();
    }

    public void updateEmpleado(int id, String nombre, double salario, int edad, String departamento) {
        if (edad < 0 || salario < 0) {
            throw new IllegalArgumentException("Invalid data");
        }
        dao.update(new EmpleadoRecord(id, nombre, salario, edad, departamento));
    }

    public void deleteEmpleado(int id) {
        dao.delete(id);
    }

    public void generateReport() {
        List<EmpleadoRecord> lista = listEmpleados();
        String header = """
            REPORTE CORPORATE TALENT HUB (Records + JDBC Moderno)
            
            ID | Nombre        | Salario   | Edad | Departamento
            ---------------------------------------------------""";
        System.out.println(header);
        lista.forEach(System.out::println);
        String footer = """
            
            Total Empleados: %d
            Ventajas: Records inmutables + try-with-resources = No leaks, SQL seguro.
            """.formatted(lista.size());
        System.out.println(footer);
    }
}
