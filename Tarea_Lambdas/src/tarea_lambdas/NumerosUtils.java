package tarea_lambdas;

import java.util.*;
import java.util.stream.Collectors;


public class NumerosUtils {
    
    // 1. Multiplicador
    public static void multiplicarLista(ArrayList<Integer> lista, int factor) {
        if (lista == null) return;
        lista.replaceAll(n -> n * factor);
    }

    // 4. Cuadrados únicos de pares
    public static HashSet<Integer> cuadradosUnicos(ArrayList<Integer> lista) {
        if (lista == null) return new HashSet<>();

        return lista.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toCollection(HashSet::new));
    }

    // 10. Tope de frecuencias
    public static void limitarFrecuencias(HashMap<String, Integer> mapa, int max) {
        if (mapa == null) return;

        mapa.replaceAll((k, v) -> v > max ? max : v);
    }
    
}
