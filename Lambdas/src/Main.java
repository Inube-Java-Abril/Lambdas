import java.util.*;
import java.util.function.*;
/**
 * Explicación y ejemplos de Lambdas en Java 21
 *
 * Una Lambda es una forma corta de implementar una interfaz funcional
 * (una interfaz que solo tiene un método abstracto).
 *
 * Sintaxis:
 * (parametros) -> expresion
 * (parametros) -> { bloque de codigo }
 *///TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
 /*
        =====================================================
        1. EJEMPLO BASICO
        =====================================================
        */

        // Antes de Java 8 (clase anónima)
        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hola desde clase anonima");
            }
        };

        // Con Lambda
        Runnable r2 = () -> System.out.println("Hola desde lambda");

        r1.run();
        r2.run();


        /*
        =====================================================
        2. LAMBDA CON PARAMETROS
        =====================================================
        */

        Operacion suma = (a, b) -> a + b;

        int resultado = suma.aplicar(5, 3);
        System.out.println("Suma: " + resultado);


        /*
        =====================================================
        3. LAMBDA CON BLOQUE DE CODIGO
        =====================================================
        */

        Operacion multiplicacion = (a, b) -> {
            int res = a * b;
            return res;
        };

        System.out.println("Multiplicacion: " + multiplicacion.aplicar(4, 6));


        /*
        =====================================================
        4. USO CON LISTAS
        =====================================================
        */

        List<String> nombres = List.of("Ana", "Luis", "Pedro", "Carlos");

        nombres.forEach(nombre -> System.out.println(nombre));


        /*
        =====================================================
        5. LAMBDAS CON STREAMS
        =====================================================
        */

        List<Integer> numeros = List.of(1,2,3,4,5,6,7,8);

        numeros.stream()
                .filter(n -> n % 2 == 0)
                .forEach(n -> System.out.println("Par: " + n));


        /*
        =====================================================
        6. TRANSFORMAR DATOS
        =====================================================
        */

        List<String> resultadoMayusculas =
                nombres.stream()
                        .map(n -> n.toUpperCase())
                        .toList();

        System.out.println(resultadoMayusculas);


        /*
        =====================================================
        7. ORDENAR LISTAS
        =====================================================
        */

        List<String> frutas = new ArrayList<>();

        frutas.add("Manzana");
        frutas.add("Pera");
        frutas.add("Naranja");
        frutas.add("Banana");

        frutas.sort((a, b) -> a.compareTo(b));

        System.out.println(frutas);


        /*
        =====================================================
        8. INTERFACES FUNCIONALES COMUNES
        =====================================================
        */

        // Predicate -> retorna boolean
        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("10 es par? " + esPar.test(10));


        // Function -> transforma un valor
        Function<Integer, String> convertir = n -> "Numero: " + n;
        System.out.println(convertir.apply(5));


        // Consumer -> consume un valor
        Consumer<String> imprimir = s -> System.out.println("Hola " + s);
        imprimir.accept("Oscar");


        // Supplier -> genera un valor
        Supplier<Double> random = () -> Math.random();
        System.out.println("Random: " + random.get());


        /*
        =====================================================
        9. LAMBDA MAS COMPLEJA
        =====================================================
        */

        List<Integer> lista = List.of(5,10,15,20,25,30);

        int sumaTotal = lista.stream()
                .filter(n -> n > 10)
                .map(n -> n * 2)
                .reduce(0, (a, b) -> a + b);

        System.out.println("Resultado complejo: " + sumaTotal);


        /*
        =====================================================
        10. METODO REFERENCIA (FORMA AUN MAS CORTA)
        =====================================================
        */

        nombres.forEach(System.out::println);

    }
    @FunctionalInterface
    interface Operacion {

        int aplicar(int a, int b);

    }
}