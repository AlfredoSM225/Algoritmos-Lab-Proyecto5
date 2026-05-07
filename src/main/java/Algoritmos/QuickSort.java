package Algoritmos;

public class QuickSort {

    public QuickSort() {
    }

    private static void quickSort(int[] A, int ini, int fin) {
        int izq = ini;
        int der = fin;
        int pos = ini;
        boolean band = true;

        while (band) {
            band = false;

            while (A[pos] <= A[der] && pos != der) {
                der--;
            }

            if (pos != der) {
                int aux = A[pos];
                A[pos] = A[der];
                A[der] = aux;
                pos = der;

                while (A[pos] >= A[izq] && pos != izq) {
                    izq++;
                }

                if (pos != izq) {
                    band = true;
                    aux = A[pos];
                    A[pos] = A[izq];
                    A[izq] = aux;
                    pos = izq;
                }
            }
        }

        if ((pos - 1) > ini) {
            quickSort(A, ini, pos - 1);
        }
        if (fin > (pos + 1)) {
            quickSort(A, pos + 1, fin);
        }
    }
}
