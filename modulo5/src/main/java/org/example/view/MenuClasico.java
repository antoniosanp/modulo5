package org.example.view;

import java.util.Scanner;

public class MenuClasico {
    Scanner sc;

    public MenuClasico(Scanner sc){

    this.sc = sc;
    }
    public void mostrarOpciones(){
        System.out.printf("""
                
                1: opcion 1
                2: opcion 2
                3: opcion 3
                4: opcion 4
                5: salir
                
                """);
    }

}
