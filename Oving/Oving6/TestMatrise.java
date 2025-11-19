package Oving6;

import java.util.Scanner;
public class TestMatrise {
    public static void main(String[] args) {
        int[][] matrise = {
                {2, 3, 1},
                {1, 4, 3}
        };

        Matrise finalMatrise = new Matrise(matrise);
        System.out.println("Matrix: ");
        finalMatrise.print();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows of the matrix B: ");
        int row = sc.nextInt();
        System.out.println("Enter the number of columns of the matrix B: ");
        int col = sc.nextInt();

        int[][] matriseB = new int[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.println("Enter the value of " + (i + 1) + "x" + (j + 1) + ": ");
                matriseB[i][j] = sc.nextInt();
            }
        }

        Matrise matrixB = new Matrise(matriseB);

        Matrise resultatAdd = finalMatrise.add(matrixB);
        if (resultatAdd != null) {
            System.out.println("Matrix added successfully: ");
            resultatAdd.print();
        } else {
            System.out.println("Addition failed.");
        }

        Matrise resultatMulty = finalMatrise.multiply(matrixB);
        if (resultatMulty != null) {
            System.out.println("Matrix multiplied successfully: ");
            resultatMulty.print();
        } else {
            System.out.println("Multiplication failed.");
        }

        Matrise transpose = finalMatrise.transpose();
        if (transpose != null) {
            System.out.println("Matrix transposed successfully: ");
            transpose.print();
        } else {
            System.out.println("Transposed Matrix failed.");
        }
    }
}
