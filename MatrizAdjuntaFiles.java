import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class MatrizAdjuntaFiles{

    // Copiar matriz
    private double[][] copyMatrix(double[][] matrix){
        int n = matrix.length;
        double[][] copy = new double[n][n];
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                copy[i][j] = matrix[i][j];
            }
        }
        return copy;
    }

    // Obtener submatriz (eliminando fila row y columna col)
    private double[][] getSubmatrix(double[][] matrix, int row, int col){
        int n = matrix.length;
        double[][] submatrix = new double[n - 1][n - 1];
        int subi = 0;
        
        for (int i = 0; i < n; i++){
            if (i == row) continue;
            int subj = 0;
            for (int j = 0; j < n; j++){
                if (j == col) continue;
                submatrix[subi][subj] = matrix[i][j];
                subj++;
            }
            subi++;
        }
        
        return submatrix;
    }

    // Transponer matriz
    private double[][] transposeMatrix(double[][] matrix){
        int n = matrix.length;
        double[][] transpose = new double[n][n];
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                transpose[i][j] = matrix[j][i];
            }
        }
        return transpose;
    }

    // Calcular determinante recursivamente
    public double calculateDeterminant(double[][] matrix){
        int n = matrix.length;
        
        // Caso base: matriz 1×1
        if (n == 1){
            return matrix[0][0];
        }
        
        // Caso base: matriz 2×2
        if (n == 2){
            return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
        }
        
        // Caso recursivo: expansión por cofactores (primera fila)
        double det = 0;
        for (int j = 0; j < n; j++){
            double[][] submatrix = getSubmatrix(matrix, 0, j);
            double cofactor = Math.pow(-1, j) * matrix[0][j] * calculateDeterminant(submatrix);
            det += cofactor;
        }
        
        return det;
    }

    // Calcular cofactor de un elemento específico
    public double calculateCofactor(double[][] matrix, int row, int col){
        double[][] submatrix = getSubmatrix(matrix, row, col);
        double minor = calculateDeterminant(submatrix);
        double cofactor = Math.pow(-1, row + col) * minor;
        return cofactor;
    }

    // Calcular matriz de cofactores
    public double[][] calculateCofactorMatrix(double[][] matrix){
        int n = matrix.length;
        double[][] cofactorMatrix = new double[n][n];
        
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                cofactorMatrix[i][j] = calculateCofactor(matrix, i, j);
            }
        }
        
        return cofactorMatrix;
    }

    // Calcular matriz adjunta (transpuesta de la matriz de cofactores)
    public double[][] calculateAdjointMatrix(double[][] matrix){
        int n = matrix.length;
        
        // Verificar que sea cuadrada
        if (n != matrix[0].length){
            System.out.println("Error: La matriz debe ser cuadrada.");
            return null;
        }
        
        // Caso especial: matriz 1×1
        if (n == 1){
            double[][] adjoint = new double[1][1];
            adjoint[0][0] = 1;
            return adjoint;
        }
        
        // Calcular matriz de cofactores
        double[][] cofactorMatrix = calculateCofactorMatrix(matrix);
        
        // Transponer la matriz de cofactores para obtener la adjunta
        double[][] adjointMatrix = transposeMatrix(cofactorMatrix);
        
        return adjointMatrix;
    }

    // Verificar propiedad: A × adj(A) = det(A) × I
    public double[][] verifyAdjointProperty(double[][] matrix, double[][] adjoint){
        int n = matrix.length;
        double[][] result = new double[n][n];
        
        // Multiplicar A × adj(A)
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                result[i][j] = 0;
                for (int k = 0; k < n; k++){
                    result[i][j] += matrix[i][k] * adjoint[k][j];
                }
            }
        }
        
        return result;
    }

    // Contar líneas de un archivo
    int countFileLines(String fileName){
        File file;
        FileReader reader;
        BufferedReader bufer;
        int numLines = 0;

        try{
            file = new File("C:\\Archivos\\" + fileName);
            reader = new FileReader(file);
            bufer = new BufferedReader(reader);
            while ( (bufer.readLine()) != null ){
                numLines++;
            }
            reader.close();
        }catch( Exception e ) {
            System.out.println("Error al leer el archivo: " + e.toString());
        }
        return numLines;
    }

    // Leer matriz desde archivo
    public double[][] readMatrixFromFile(String fileName){
        File file;
        FileReader reader;
        BufferedReader bufer;
        String linea;
        double[][] matrix = null;
        
        try{
            file = new File("C:\\Archivos\\" + fileName);
            reader = new FileReader(file);
            bufer = new BufferedReader(reader);
            
            // Primera línea: tamaño de la matriz
            linea = bufer.readLine();
            int n = Integer.parseInt(linea.trim());
            matrix = new double[n][n];
            
            // Leer cada fila de la matriz
            for (int i = 0; i < n; i++){
                linea = bufer.readLine();
                String[] valores = linea.trim().split("\\s+");
                for (int j = 0; j < n; j++){
                    matrix[i][j] = Double.parseDouble(valores[j]);
                }
            }
            
            reader.close();
        } catch(Exception e){
            System.out.println("Error al leer el archivo: " + e.toString());
        }
        
        return matrix;
    }

    // Escribir matriz en archivo
    public void writeMatrixToFile(String fileName, double[][] matrix, String titulo){
        FileWriter file;
        PrintWriter writer;
        
        try{
            file = new FileWriter("c:\\Archivos\\" + fileName);
            writer = new PrintWriter(file);
            writer.println(titulo);
            writer.println("========================================");
            
            int n = matrix.length;
            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    writer.printf("%.4f\t", matrix[i][j]);
                }
                writer.println();
            }
            file.close();
        } catch(Exception e){
            System.out.println("Error al crear el archivo: " + e.toString());
        }
    }

    // Escribir reporte completo
    public void writeCompleteReport(String fileName, double[][] original, 
    double[][] cofactor, double[][] adjoint, 
    double det, double[][] verification){
        FileWriter file;
        PrintWriter writer;
        
        try{
            file = new FileWriter("c:\\Archivos\\" + fileName);
            writer = new PrintWriter(file);
            int n = original.length;
            writer.println("       REPORTE DE MATRIZ ADJUNTA");
            writer.println("=============================================\n");
            
            writer.println("--- MATRIZ ORIGINAL ---");
            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    writer.printf("%.4f\t", original[i][j]);
                }
                writer.println();
            }
            
            writer.println("\n--- DETERMINANTE ---");
            writer.printf("det(A) = %.6f\n", det);
            
            writer.println("\n--- MATRIZ DE COFACTORES ---");
            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    writer.printf("%.4f\t", cofactor[i][j]);
                }
                writer.println();
            }
            
            writer.println("\n--- MATRIZ ADJUNTA (Transpuesta de Cofactores) ---");
            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    writer.printf("%.4f\t", adjoint[i][j]);
                }
                writer.println();
            }
            
            writer.println("\n--- VERIFICACIÓN: A × adj(A) ---");
            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    writer.printf("%.4f\t", verification[i][j]);
                }
                writer.println();
            }
            writer.println("\n(Debe ser det(A) × I)");
            writer.printf("det(A) = %.6f\n", det);
            
            writer.println("\n=============================================");
            file.close();
        } catch(Exception e){
            System.out.println("Error al crear el archivo: " + e.toString());
        }
    }

    // Mostrar matriz en consola
    public void displayMatrix(double[][] matrix, String titulo){
        System.out.println("\n" + titulo);
        int n = matrix.length;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                System.out.printf("%.4f\t", matrix[i][j]);
            }
            System.out.println();
        }
    }

}