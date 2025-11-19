package Oving6;

public class Matrise {
    private final int[][] matrix;
    private int length;

    public Matrise(int[][] matrix) {
        this.matrix = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                this.matrix[i][j] = matrix[i][j];
            }
        }
    }
    public void print() {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(this.matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    public Matrise add(Matrise matrixB){
        if ((this.matrix.length != matrixB.matrix.length) || (this.matrix[0].length != matrixB.matrix[0].length)){
            return null;
        }

        int[][] resultatAdd = new int[this.matrix.length][this.matrix[0].length];

        for (int i = 0; i < this.matrix.length; i++) {
            for (int j = 0; j < this.matrix[i].length; j++) {
                resultatAdd[i][j] = this.matrix[i][j] +  matrixB.matrix[i][j];
            }
        }
        return new Matrise(resultatAdd);
    }

    public Matrise multiply(Matrise matrixB){
        if (this.matrix[0].length != matrixB.matrix.length){
            return null;
        }
        int[][] resultatMulti = new int[this.matrix.length][matrixB.matrix[0].length];

        for (int i = 0; i < this.matrix.length; i++) {
            for (int j = 0; j < matrixB.matrix[0].length; j++) {
                int sum = 0;
                for (int k = 0; k < this.matrix[0].length; k++) {
                    sum += this.matrix[i][k] * matrixB.matrix[k][j];

                }
                resultatMulti[i][j] = sum;
            }
        }
        return new Matrise(resultatMulti);
    }
    public Matrise transpose(){;

        int[][] resultatTranspose = new int[this.matrix[0].length][this.matrix.length];
        for (int i = 0; i < this.matrix.length; i++) {
            for (int j = 0; j < this.matrix[0].length; j++) {
                resultatTranspose[j][i] = this.matrix[i][j];
            }
        }
        return new Matrise(resultatTranspose);
    }
}