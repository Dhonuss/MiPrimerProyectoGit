package Ejercicios;

import java.util.ArrayList;
import java.util.Scanner;


public class Ejercicio1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();
        

        // 1. ingreso de los datos para ordenar
        
        
        System.out.print("Ingrese la cantidad de elementos para ordenar: ");
        int cantidad = scanner.nextInt();
        
        

        // Ingreso de los valores
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese el elemento " + (i + 1) + ": ");
            numeros.add(scanner.nextInt());
        }
        
        

        // 2. Desarrollo para agregar mas elementos
        char opcion;
        do {
            System.out.print("¿Desea agregar más elementos? si, para continuar y no para dejarlo ahi ");
            opcion = scanner.next().toLowerCase().charAt(0);

            if (opcion == 's') {
                System.out.print("Ingrese el nuevo elemento: ");
                numeros.add(scanner.nextInt());
            }

        } while (opcion == 's');
        
        
        

        // 4. Mostrar lista original
        System.out.println("\nLista original:");
        System.out.println(numeros);

        
        
        // Aplicado el Merge Sort
        ArrayList<Integer> ordenada = mergeSort(numeros);

        
        
        // La lista ordenada
        System.out.println("\nLista ordenada del menor al mayor:");
        System.out.println(ordenada);

        scanner.close();
    }

    
    
    
    // Metodo de Division del Merge Sort
     
    public static ArrayList<Integer> mergeSort(ArrayList<Integer> lista) {

        // La base
        if (lista.size() <= 1) {
            return lista;
        }
        
        

        int mitad = lista.size() / 2;

        // División del arreglo
        ArrayList<Integer> izquierda =
                new ArrayList<>(lista.subList(0, mitad));
        ArrayList<Integer> derecha =
                new ArrayList<>(lista.subList(mitad, lista.size()));

      
        
        
        // Llamadas recursivas
        izquierda = mergeSort(izquierda);
        derecha = mergeSort(derecha);

        
        
        // Mezcla
        return merge(izquierda, derecha);
    }

    
    
    
      //Método de mezcla en Merge Sort
     
    public static ArrayList<Integer> merge(ArrayList<Integer> izquierda,
                                           ArrayList<Integer> derecha) {

        ArrayList<Integer> resultado = new ArrayList<>();
        int i = 0, j = 0;

        
        
        // Comparación y mezcla ordenada
        while (i < izquierda.size() && j < derecha.size()) {
            if (izquierda.get(i) <= derecha.get(j)) {
                resultado.add(izquierda.get(i));
                i++;
            } else {
                resultado.add(derecha.get(j));
                j++;
            }
        }

        
        
        // Agregar elementos restantes
        while (i < izquierda.size()) {
            resultado.add(izquierda.get(i));
            i++;
        }

        while (j < derecha.size()) {
            resultado.add(derecha.get(j));
            j++;
        }

        return resultado;
    }
}

