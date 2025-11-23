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

}