package tarea_lambdas;

import java.util.*;

public class Tarea_Lambdas {

    public static void main(String[] args) {
        
        // 1. Multiplicador
        ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        System.out.println("Antes: " + nums);
        NumerosUtils.multiplicarLista(nums, 3);
        System.out.println("Despues: " + nums);

        // Edge: lista vacía
        ArrayList<Integer> vacia = new ArrayList<>();
        NumerosUtils.multiplicarLista(vacia, 5);
        System.out.println("Vacia: " + vacia);

        // 2. Filtro
        ArrayList<String> palabras = new ArrayList<>(Arrays.asList("taco", "hola", "adios", "te"));
        System.out.println("\nAntes: " + palabras);
        CadenasUtils.filtrarCadenas(palabras, 't', 3);
        System.out.println("Despues: " + palabras);
        System.out.println("Contiene taco: " + CadenasUtils.contieneTaco(palabras));

        // 3. Mayúsculas
        System.out.println("\nMayusculas: " + CadenasUtils.aMayusculas(palabras));

        // 4. Cuadrados únicos
        ArrayList<Integer> listaDup = new ArrayList<>(Arrays.asList(2, 2, 3, 4));
        System.out.println("\nCuadrados unicos: " + NumerosUtils.cuadradosUnicos(listaDup));

        // 5. Mapa longitudes
        System.out.println("\nMapa longitudes: " + CadenasUtils.mapaLongitudes(palabras));

        // 6. Inventario
        HashMap<String, Double> inventario = new HashMap<>();
        inventario.put("Laptop", 1000.0);
        inventario.put("Mouse", 200.0);
        System.out.println("\nInventario con descuento:");
        CadenasUtils.imprimirConDescuento(inventario);

        // 7. Frecuencias
        ArrayList<String> repetidas = new ArrayList<>(Arrays.asList("a", "b", "a", "c", "b", "a"));
        HashMap<String, Integer> freq = CadenasUtils.contarFrecuencias(repetidas);
        System.out.println("\nFrecuencias: " + freq);

        // 8. Clasificador
        System.out.println("Menores a 3: " + CadenasUtils.clasificar(freq, 3));

        // 9. Deduplicación
        String frase = "Hola hola mundo mundo java";
        System.out.println("\nDeduplicado: " + CadenasUtils.deduplicar(frase, 4));

        // 10. Tope de frecuencias
        System.out.println("\nAntes tope: " + freq);
        NumerosUtils.limitarFrecuencias(freq, 2);
        System.out.println("Despues tope: " + freq);
        
    }
    
}
