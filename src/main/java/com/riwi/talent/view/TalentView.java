package com.riwi.talent.view;

import com.riwi.talent.controller.TalentController;
import com.riwi.talent.model.EmpleadoRecord;
import java.util.List;
import java.util.Scanner;

public class TalentView {
    private final TalentController controller;
    private final Scanner scanner = new Scanner(System.in);

    public TalentView(TalentController controller) {
        this.controller = controller;
    }

    public void run() {
        int option;
        do {
            showMenu();
            option = getInt("Elije opcion: ");
            handleOption(option);
        } while (option != 0);
        System.out.println("Saliendo...");
    }

    private void showMenu() {
        System.out.println("""
            === CORPORATE TALENT HUB - MVC + JDBC ===
            1. Crear Empleado
            2. Listar Empleados
            3. Actualizar Empleado
            4. Eliminar Empleado
            5. Generar Reporte
            0. Salir""");
    }

    private void handleOption(int option) {
        switch (option) {
            case 1 -> create();
            case 2 -> list();
            case 3 -> update();
            case 4 -> delete();
            case 5 -> controller.generateReport();
            case 0 -> {}
            default -> System.out.println("Opcion invalida!");
        }
    }

    private void create() {
        String nombre = getString("Nombre: ");
        double salario = getDouble("Salario: ");
        int edad = getInt("Edad: ");
        String dept = getString("Departamento: ");
        controller.createEmpleado(nombre, salario, edad, dept);
        System.out.println("Creado!");
    }

    private void list() {
        List<EmpleadoRecord> lista = controller.listEmpleados();
        if (lista.isEmpty()) {
            System.out.println("No hay empleados.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    private void update() {
        int id = getInt("ID a actualizar: ");
        String nombre = getString("Nuevo nombre: ");
        double salario = getDouble("Nuevo salario: ");
        int edad = getInt("Nueva edad: ");
        String dept = getString("Nuevo dept: ");
        controller.updateEmpleado(id, nombre, salario, edad, dept);
        System.out.println("Actualizado!");
    }

    private void delete() {
        int id = getInt("ID a eliminar: ");
        controller.deleteEmpleado(id);
        System.out.println("Eliminado!");
    }

    private String getString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int getInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(getString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Entero requerido!");
            }
        }
    }

    private double getDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(getString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Numero requerido!");
            }
        }
    }
}
