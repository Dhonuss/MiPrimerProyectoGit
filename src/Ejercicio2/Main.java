package Ejercicio2;

import java.util.ArrayList;


public class Main {

    public static void main(String[] args) {

        // Crear ArrayList de empleados
        ArrayList<Empleado> empleados = new ArrayList<>();

        // Registrar al menos 5 empleados
        empleados.add(new Empleado(1, "Franklin Curo", 2500.00, " Negocios para volverse millonario"));
        empleados.add(new Empleado(2, "Ana Borda", 3200.50, "Marketing"));
        empleados.add(new Empleado(3, "Luis Castillo", 2800.00, "Sistemas"));
        empleados.add(new Empleado(4, "María Rojas", 3000.00, "Recursos Humanos"));
        empleados.add(new Empleado(5, "Carlos Espino", 3500.75, "Finanzas"));

        // Mostrar todos los empleados por consola
        System.out.println("Lista de los 5 mejores empleados:\n");
        for (Empleado e : empleados) {
            System.out.println(e);
        }
    }
}

