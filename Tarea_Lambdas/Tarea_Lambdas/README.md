# Utilidades de Colecciones en Java

## Descripción
Proyecto que implementa métodos estáticos usando lambdas y streams para manipular listas, sets y mapas.

## Métodos
1. Multiplicador

	Multiplica cada elemento de una lista de enteros por un factor dado usando replaceAll() y una expresión lambda.

2. Filtro Selectivo

	Elimina de una lista de cadenas aquellas que comienzan con una letra específica o cuya longitud es menor a un valor dado. 
	Incluye una función para verificar si alguna cadena contiene la palabra "taco".

3. Conversor de Mayúsculas

	Convierte todas las palabras de una lista a mayúsculas utilizando stream(), map() y collect().

4. Cuadrados Únicos

	Genera un HashSet con los cuadrados de los números pares únicos de una lista, eliminando duplicados mediante filter() y map().

5. Mapa de Longitudes

	Crea un HashMap donde cada palabra es la clave y su longitud es el valor, usando Collectors.toMap().

6. Modificador de Inventario

	Imprime un catálogo de productos aplicando un descuento del 10% a cada precio usando forEach() con una lambda tipo Bi-Consumer.

7. Contador de Frecuencias

	Construye un mapa que cuenta cuántas veces aparece cada palabra en una lista usando merge().

8. Clasificador de Palabras

	Filtra un mapa de frecuencias y devuelve un ArrayList con las palabras cuya frecuencia es menor a un valor dado.

9. Deduplicación de Palabras

	Procesa una frase para obtener un HashSet de palabras únicas en minúsculas, filtrando por longitud mínima.

10. Tope de Frecuencias

	Limita los valores de un mapa de frecuencias a un máximo definido utilizando replaceAll().


## Compilación
javac *.java

## Ejecución
java Main

## Ejemplo de salida
Antes: [1, 2, 3, 4] 
Después: [3, 6, 9, 12] 

Antes: [taco, hola, adios, te] 
Después: [hola, adios] F

recuencias: {a=3, b=2, c=1} 
Después tope: {a=2, b=2, c=1}
