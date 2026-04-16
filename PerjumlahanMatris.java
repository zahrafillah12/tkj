public class PerjumlahanMatris {
    public static void main(String[] args) {
        // int maktrikA[][]= new int[2][3];
        int matriksA[][] = { { 1, 2, 3 }, { 4, 5, 6 } };
        int matriksB[][] = { { 7, 8, 9 }, { 10, 11, 12 } };
        int matriksC[][] = new int[2][3];

        // System.out.println(maktrikA[0][1]);
        // angka 0 fokus ke kurung pertama dan dan komentar ke dua 1 jadi tetep fokus ke
        // 0 karena komentar pertama 0
        for (int i = 0; i < matriksA.length; i++) {
            for (int j = 0; j < matriksA[i].length; j++) {
                matriksC[i][j] = matriksA[i][j] + matriksB[i][j];
            }
        }

        System.out.println("perjumlahan Matriks A+B");
        for (int i = 0; i < matriksC.length; i++) {
            for (int j = 0; j < matriksC[i].length; j++) {
                System.out.print(matriksC[i][j] + ",");
            }
            System.out.println();

        }
    }
}