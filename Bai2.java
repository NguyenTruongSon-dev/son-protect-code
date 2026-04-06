import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- NHAP MA TRAN A ---");
        System.out.print("Nhap so dong: ");
        int r1 = sc.nextInt();
        System.out.print("Nhap so cot: ");
        int c1 = sc.nextInt();
        int[][] A = nhapMaTran(sc, r1, c1);

        System.out.println("\nMa tran A:");
        inMaTran(A);

        System.out.println("\n--- CONG 2 MA TRAN ---");
        System.out.println("Nhap ma tran B cung kich thuoc voi A đe cong:");
        int[][] B = nhapMaTran(sc, r1, c1);
        int[][] tong = congMaTran(A, B);
        System.out.println("Ket qua A + B:");
        inMaTran(tong);

        // d. Nhân 2 ma trận
        System.out.println("\n--- NHAN 2 MA TRAN ---");
        System.out.println("Nhap kich thuoc cho ma tran C đe nhan với A (Kich thuoc: " + c1 + " x p)");
        System.out.print("Nhap so cot cua ma tran C: ");
        int c2 = sc.nextInt();
        int[][] C = nhapMaTran(sc, c1, c2); 
        
        int[][] tich = nhanMaTran(A, C);
        System.out.println("Kết quả A * C:");
        inMaTran(tich);
        
        sc.close();
    }

    public static int[][] nhapMaTran(Scanner sc, int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Phần tử [" + i + "][" + j + "]: ");
                matrix[i][j] = sc.nextInt();
            }
        }
        return matrix;
    }

    public static void inMaTran(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static int[][] congMaTran(int[][] A, int[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = A[i][j] + B[i][j];
            }
        }
        return result;
    }

    public static int[][] nhanMaTran(int[][] A, int[][] B) {
        int r1 = A.length;
        int c1 = A[0].length;
        int c2 = B[0].length;
        int[][] result = new int[r1][c2];

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return result;
    }
}