package tarea_lambdas;

import java.util.*;
import java.util.stream.Collectors;
import java.util.Arrays;

public class CadenasUtils {
    
    // 2. Filtro selectivo
    public static void filtrarCadenas(ArrayList<String> lista, char letra, int minLength) {
        if (lista == null) return;

        lista.removeIf(s -> s == null ||
                s.toLowerCase().startsWith(String.valueOf(letra).toLowerCase()) ||
                s.length() < minLength);
    }

    // Función extra: contiene "taco"
    public static boolean contieneTaco(ArrayList<String> lista) {
        if (lista == null) return false;

        return lista.stream()
                .anyMatch(s -> s != null && s.toLowerCase().contains("taco"));
    }

    // 3. Mayúsculas con Stream
    public static ArrayList<String> aMayusculas(ArrayList<String> lista) {
        if (lista == null) return new ArrayList<>();

        return lista.stream()
                .filter(Objects::nonNull)
                .map(String::toUpperCase)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // 5. Mapa de longitudes
    public static HashMap<String, Integer> mapaLongitudes(ArrayList<String> lista) {
        if (lista == null) return new HashMap<>();

        return lista.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toMap(
                        s -> s,
                        s -> s.length(),
                        (a, b) -> a, // por si hay duplicados
                        HashMap::new
                ));
    }

    // 6. Modificador de inventario
    public static void imprimirConDescuento(HashMap<String, Double> inventario) {
        if (inventario == null) return;

        inventario.forEach((producto, precio) -> {
            double descuento = precio * 0.9;
            System.out.println(producto + " -> $" + descuento);
        });
    }

    // 7. Contador de frecuencias
    public static HashMap<String, Integer> contarFrecuencias(ArrayList<String> lista) {
        HashMap<String, Integer> mapa = new HashMap<>();
        if (lista == null) return mapa;

        lista.forEach(palabra -> {
            if (palabra != null) {
                mapa.merge(palabra, 1, Integer::sum);
            }
        });

        return mapa;
    }

    // 8. Clasificador
    public static ArrayList<String> clasificar(HashMap<String, Integer> mapa, int limite) {
        if (mapa == null) return new ArrayList<>();

        return mapa.entrySet().stream()
                .filter(e -> e.getValue() < limite)
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // 9. Deduplicación
    public static HashSet<String> deduplicar(String frase, int minLength) {
        if (frase == null) return new HashSet<>();

        return Arrays.stream(frase.split("\\s+"))
                .filter(p -> p.length() >= minLength)
                .map(String::toLowerCase)
                .collect(Collectors.toCollection(HashSet::new));
    }
    
}
