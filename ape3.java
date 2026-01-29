import java.util.Scanner;

public class ape3 {

    public static void ingresarmatriz(int matriz1[][], int matriz2[][], Scanner scan) {
        System.out.println("Ingrese la primera matriz:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<3; j++) {
                System.out.printf("Ingrese el elemento [%d][%d]: ", i, j);
                matriz1[i][j] = scan.nextInt();
            }
        }
        System.out.println("\nIngrese la segunda matriz:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<3; j++) {
                System.out.printf("Ingrese el elemento [%d][%d]: ", i, j);
                matriz2[i][j] = scan.nextInt();
            }
        }
    }
    public static void resultados(int matriz1[][], int matriz2[][], Scanner scan) {

        System.out.println("Eliga un operador para realizar una operacion:");
        System.out.println("1) Suma");
        System.out.println("2) Resta");
        System.out.println("3) Multiplicacion");
        System.out.print("Seleccione una opcion: ");
        
        int opcion = scan.nextInt();

        switch (opcion) {
            case 1:
                sumarmatriz(matriz1, matriz2);
                break;
            case 2:
                restarmatriz(matriz1, matriz2);
                break;
            case 3:
                multiplicarmatriz(matriz1, matriz2);
                break;
            default:
                System.out.println("Opcion no valida");
                break;
        }
    }

    private static void sumarmatriz(int matriz1[][], int matriz2[][]) {
        int matriz3[][] = new int[2][3];
        System.out.println("La suma de las matrices es:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<3; j++) {
                matriz3[i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }
        mostrarResultados(matriz3);
    }

    private static void restarmatriz(int matriz1[][], int matriz2[][]) {
        int matriz3[][] = new int[2][3];
        System.out.println("La resta de las matrices es:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<3; j++) {
                matriz3[i][j] = matriz1[i][j] - matriz2[i][j];
            }
        }
        mostrarResultados(matriz3);
    }

    private static void multiplicarmatriz(int matriz1[][], int matriz2[][]) {
        int matriz3[][] = new int[2][3];
        System.out.println("La multiplicación de las matrices es:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<3; j++) {
                matriz3[i][j] = matriz1[i][j] * matriz2[i][j];
            }
        }
        mostrarResultados(matriz3);
    }

    public static void mostrarResultados(int matriz3[][]) {
        for (int i=0; i<2; i++) {
            System.out.println(" ");
            for(int j=0; j<3; j++) {
                System.out.print(matriz3[i][j] + " ");
            }
        }
    }
    public static void main(String[] args) {
        
        int[][] matriz1;
        int[][] matriz2;

        matriz1 = new int[2][3];
        matriz2 = new int[2][3];

        System.out.println("Operaciones con matrices de 2x3\n");

        Scanner scan = new Scanner(System.in);

        ingresarmatriz(matriz1, matriz2, scan);
        resultados(matriz1, matriz2, scan);

        scan.close();
    }
}
