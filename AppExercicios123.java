package bench;

import java.util.Arrays;

public class AppExercicios123 {
    public static void main(String[] args) {
        int[] ex1 = {74, 20, 74, 87, 81, 16, 25, 99, 44, 58};
        int[] ex2 = {44, 43, 42, 41, 40, 39, 38};
        int[] ex3 = {31, 32, 33, 34, 99, 98, 97, 96};

        run("Exercício 1", ex1);
        run("Exercício 2", ex2);
        run("Exercício 3", ex3);
    }

    private static void run(String titulo, int[] original) {
        int[] a = Arrays.copyOf(original, original.length);
        QuickSort.sort(a);
        System.out.println("==== " + titulo + " ====");
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Ordenado: " + Arrays.toString(a));
        System.out.println();
    }
}
