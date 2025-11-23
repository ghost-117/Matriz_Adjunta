import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TestingMatrizAdjunta{

    public static void printMatrix(double[][] matrix, String titulo){
        System.out.println("\n" + titulo);
        System.out.println("----------------------------");
        int n = matrix.length;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                System.out.printf("%.4f\t", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) throws IOException{
        MatrizAdjuntaFiles maf = new MatrizAdjuntaFiles();
        BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
        String fileName;
        double[][] matrix;
        double[][] cofactor;
        double[][] adjoint;
        double det;

        System.out.println("=============================================");
        System.out.println("     MATRIZ ADJUNTA (Cofactores)   ");
        
        // Leer matriz desde archivo
        System.out.print("\nIngresa el nombre del archivo con la matriz: ");
        fileName = bufer.readLine();
        matrix = maf.readMatrixFromFile(fileName);
        
        if (matrix == null){
            System.out.println("Error al cargar la matriz.");
            return;
        }
        
        // Mostrar matriz original
        printMatrix(matrix, "*** MATRIZ ORIGINAL ***");
        
        // Calcular determinante
        System.out.println("\n>>> Calculando determinante...");
        det = maf.calculateDeterminant(matrix);
        System.out.println("Determinante: " + String.format("%.6f", det));
    }
}