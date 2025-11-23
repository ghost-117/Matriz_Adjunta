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
        System.out.println("----------------------------");
    }

    public static void main(String[] args) throws IOException{
        MatrizAdjuntaFiles maf = new MatrizAdjuntaFiles();
        BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
        String fileName;
        String fileNameOut;
        double[][] matrix;
        double[][] cofactor;
        double[][] adjoint;
        double[][] verification;
        double det;
        String opcion;

        System.out.println("=============================================");
        System.out.println("    MATRIZ ADJUNTA (Cofactores)   ");
        
        // Leer matriz desde archivo
        System.out.print("\nIngresa el nombre del archivo con la matriz: ");
        fileName = bufer.readLine();
        matrix = maf.readMatrixFromFile(fileName);
        
        if (matrix == null){
            System.out.println("Error al cargar la matriz.");
            return;
        }
        
        // Mostrar matriz original
        printMatrix(matrix, "* MATRIZ ORIGINAL *");
        
        // Calcular determinante
        System.out.println("\n>>> Calculando determinante...");
        det = maf.calculateDeterminant(matrix);
        System.out.println("Determinante: " + String.format("%.6f", det));
        
        // Calcular matriz de cofactores
        System.out.println("\n>>> Calculando matriz de cofactores...");
        cofactor = maf.calculateCofactorMatrix(matrix);
        printMatrix(cofactor, "* MATRIZ DE COFACTORES *");
        
        // Calcular matriz adjunta
        System.out.println("\n>>> Calculando matriz adjunta (transpuesta de cofactores)...");
        adjoint = maf.calculateAdjointMatrix(matrix);
        printMatrix(adjoint, "* MATRIZ ADJUNTA *");
        
        // Verificar propiedad: A × adj(A) = det(A) × I
        System.out.println("\n>>> Verificando: A × adj(A) = det(A) × I ...");
        verification = maf.verifyAdjointProperty(matrix, adjoint);
        printMatrix(verification, "*** VERIFICACIÓN: A × adj(A) ***");
        System.out.println("\n(Debe ser det(A) × I, donde det(A) = " + String.format("%.6f", det) + ")");
        
        // Mostrar relación con matriz inversa
        if (Math.abs(det) > 1e-10){
            System.out.println("\n--- NOTA ---");
            System.out.println("La matriz inversa se puede calcular como:");
            System.out.println("A⁻¹ = adj(A) / det(A)");
            System.out.println("A⁻¹ = adj(A) / " + String.format("%.6f", det));
        } else {
            System.out.println("\n✗ La matriz NO es invertible (det = 0)");
        }
        
        // Guardar reporte completo
        System.out.print("\n¿Deseas guardar el reporte completo? (s/n): ");
        opcion = bufer.readLine();
        
        if (opcion.equalsIgnoreCase("s")){
            System.out.print("Nombre del archivo de salida: ");
            fileNameOut = bufer.readLine();
            maf.writeCompleteReport(fileNameOut, matrix, cofactor, adjoint, det, verification);
            System.out.println("\n Reporte guardado exitosamente!");
            System.out.println("Ubicación: C:\\Archivos\\" + fileNameOut);
        }
        
        // Opción de guardar solo la adjunta
        System.out.print("\n¿Deseas guardar solo la matriz adjunta? (s/n): ");
        opcion = bufer.readLine();
        
        if (opcion.equalsIgnoreCase("s")){
            System.out.print("Nombre del archivo: ");
            fileNameOut = bufer.readLine();
            maf.writeMatrixToFile(fileNameOut, adjoint, "MATRIZ ADJUNTA");
            System.out.println("\n✓ Matriz adjunta guardada!");
            System.out.println("Ubicación: C:\\Archivos\\" + fileNameOut);
        }
        
        System.out.println("\n=============================================");
    }
}