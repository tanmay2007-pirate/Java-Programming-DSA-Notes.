import java.util.*;

public class Matrix1 {

    public static void printMatrix(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int[][] addMatrix(int a[][], int b[][]) {
        int rows = a.length;
        int cols = a[0].length;

        int result[][] = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }

        return result;
    }

    public static int[][] multiplyMatrix(int a[][], int b[][]) {
        int rows = a.length;
        int cols = b[0].length;
        int common = a[0].length;

        int result[][] = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < common; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns of first matrix: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        int a[][] = new int[r1][c1];

        System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter rows and columns of second matrix: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        int b[][] = new int[r2][c2];

        System.out.println("Enter elements of second matrix:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nFirst Matrix:");
        printMatrix(a);

        System.out.println("\nSecond Matrix:");
        printMatrix(b);

        if (r1 == r2 && c1 == c2) {
            int sum[][] = addMatrix(a, b);

            System.out.println("\nAddition of Matrices:");
            printMatrix(sum);
        } else {
            System.out.println("\nMatrix addition is not possible.");
        }

        if (c1 == r2) {
            int product[][] = multiplyMatrix(a, b);

            System.out.println("\nMultiplication of Matrices:");
            printMatrix(product);
        } else {
            System.out.println("\nMatrix multiplication is not possible.");
        }

        sc.close();
    }
}