
public class InsertionSort {
    public static void ordenarArreglo(int[] numeros) {
        for (int i = 1; i < numeros.length; i++) {
            int numeroActual = numeros[i];
            int j = i - 1;
            while (j >= 0 && numeros[j] > numeroActual) {
                numeros[j + 1] = numeros[j];
                j--;
            }
            numeros[j + 1] = numeroActual;
        }
    }
    public static void mostrarArreglo(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] numeros = {905, 210, 550, 102, 443};
        System.out.println("Arreglo original:");
        mostrarArreglo(numeros);
        ordenarArreglo(numeros);
        System.out.println("Arreglo ordenado:");
        mostrarArreglo(numeros);
    }
}
