package org.example.models;

public class Empleado {
    String nombre;
    boolean activo;
    float bonoMensual;
    char sede;
    int idEmpleado;
    double sueldo;
    long idSede;
    byte edad;
    short puntaje;


    public Empleado(String nombre, boolean activo, float bonoMensual, char sede, int idEmpleado, double sueldo, long idSede, byte edad, short puntaje) {
        this.nombre = nombre;
        this.activo = activo;
        this.bonoMensual = bonoMensual;
        this.sede = sede;
        this.idEmpleado = idEmpleado;
        this.sueldo = sueldo;
        this.idSede = idSede;
        this.edad = edad;
        this.puntaje = puntaje;
    }

    public double calcularSalarioFinal(){
        return sueldo + (bonoMensual*1.1) - (sueldo*0.05);
    }

    public boolean validarElegibilidad(){
        return  (puntaje > 85 && edad <30) || (idSede == 1 && !activo);
    }

    public float bonoExtra(){
        return idEmpleado % 2 == 0 ? 500 : 0;
    }



}
