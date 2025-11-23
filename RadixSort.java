import java.nio.file.Files;
import java.util.List;

public class RadixSort {

    // Obtiene el mayor número del arreglo
    private static int obtenerMaximo(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    // Realiza el conteo por dígito

    List<String> lineas = Files.readAllLines(archivoEntrada);
    
        // Contar ocurrencias
        for (int i = 0; i < n; i++) {
            int digito = (arr[i] / exp) % 10;
            conteo[digito]++;
        }

        // Transformar conteo para obtener posiciones
        

        // Construir arreglo ordenado
        for (int i = n - 1; i >= 0; i--) {
            int digito = (arr[i] / exp) % 10;
            salida[conteo[digito] - 1] = arr[i];
            conteo[digito]--;
        }

        // Copiar a arreglo original
        for (int i = 0; i < n; i++) {
            arr[i] = salida[i];
        }
    }

    // Método principal de RadixSort
    public static void radixSort(int[] arr) {
        int max = obtenerMaximo(arr);

        // Ordena por cada dígito (1, 10, 100…)
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    // Main para probar el algoritmo
    public static void main(String[] args) {
        int[] datos = {170, 45, 75, 90, 802, 24, 2, 66};

        System.out.println("Arreglo original:");
        for (int num : datos) {
            System.out.print(num + " ");
        }

        radixSort(datos);

        System.out.println("\nArreglo ordenado con RadixSort:");
        for (int num : datos) {
            System.out.print(num + " ");
        }
    }
}
