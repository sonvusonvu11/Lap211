/**
 * Lớp tính toán ma trận
 *
 * @version J1.S.P0011  19 Oct 2023
 * @author Son Vu
 */
package j1.s.p0074;

public class Caculator {

    MatrixIO matrixIO = new MatrixIO();

    /**
     * Hàm Thực hiện phép cộng hai ma trận và hiển thị kết quả.
     */
    public void addMatrix() {

        // Nhập số dòng của ma trận 1
        int row1 = matrixIO.getNumber(Resource.MATRIX_ENTERROW1);

        // Nhập số cột của ma trận 1
        int col1 = matrixIO.getNumber(Resource.MATRIX_ENTERCOL1);

        // Nhận ma trận 1 từ người dùng
        int matrix1[][] = matrixIO.getMatrix(row1, col1);

        // Nhập số dòng của ma trận 2 với ràng buộc số dòng bằng ma trận 1
        int row2 = matrixIO.getNumberToRowAndCol(row1, Resource.MATRIX_ENTERROW2, Resource.MATRIX_ROW2EQUAL);

        // Nhập số cột của ma trận 2 với ràng buộc số cột bằng ma trận 1
        int col2 = matrixIO.getNumberToRowAndCol(col1, Resource.MATRIX_ETERCOL2, Resource.MATRIX_COL2EQUAL);

        // Nhận ma trận 2 từ người dùng
        int matrix2[][] = matrixIO.getMatrix(row2, col2);

        // Tạo ma trận kết quả với cùng số dòng và cột như ma trận 2
        int result[][] = new int[row2][col2];

        // Tính tổng hai ma trận
        for (int i = 0; i < row2; i++) {
            for (int j = 0; j < col2; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }

        // In ra ma trận 1
        matrixIO.printMatrix(matrix1, row2, col2);
        System.out.println(Resource.MATRIX_ADD); // In ra thông điệp "MATRIX_ADD"

        // In ra ma trận 2
        matrixIO.printMatrix(matrix2, row2, col2);
        System.out.println(Resource.MATRIX_EQUAL); // In ra thông điệp "MATRIX_EQUAL"

        // In ra ma trận kết quả
        matrixIO.printMatrix(result, row2, col2);

    }

    /**
     * Thực hiện phép trừ hai ma trận và hiển thị kết quả.
     */
    public void subMatrix() {
        // Nhập số dòng của ma trận 1
        int row1 = matrixIO.getNumber(Resource.MATRIX_ENTERROW1);

        // Nhập số cột của ma trận 1
        int col1 = matrixIO.getNumber(Resource.MATRIX_ENTERCOL1);

        // Nhận ma trận 1 từ người dùng
        int matrix1[][] = matrixIO.getMatrix(row1, col1);

        // Nhập số dòng của ma trận 2 với ràng buộc số dòng bằng ma trận 1
        int row2 = matrixIO.getNumberToRowAndCol(row1, Resource.MATRIX_ENTERROW2, Resource.MATRIX_ROW2EQUAL);

        // Nhập số cột của ma trận 2 với ràng buộc số cột bằng ma trận 1
        int col2 = matrixIO.getNumberToRowAndCol(col1, Resource.MATRIX_ETERCOL2, Resource.MATRIX_COL2EQUAL);

        // Nhận ma trận 2 từ người dùng
        int matrix2[][] = matrixIO.getMatrix(row2, col2);

        // Tạo ma trận kết quả với cùng số dòng và cột như ma trận 2
        int result[][] = new int[row2][col2];

        // Trừ ma trận 2 từ ma trận 1 để tạo ma trận kết quả
        for (int i = 0; i < row2; i++) {
            for (int j = 0; j < col2; j++) {
                result[i][j] = matrix1[i][j] - matrix2[i][j];
            }
        }

        // In ra ma trận 1
        matrixIO.printMatrix(matrix1, row2, col2);
        System.out.println(Resource.MATRIX_SUB); // In ra thông điệp "MATRIX_SUB"

        // In ra ma trận 2
        matrixIO.printMatrix(matrix2, row2, col2);
        System.out.println(Resource.MATRIX_EQUAL); // In ra thông điệp "MATRIX_EQUAL"

        // In ra ma trận kết quả
        matrixIO.printMatrix(result, row2, col2);

    }

    /**
     * Thực hiện phép nhân hai ma trận và hiển thị kết quả.
     */
    public void multiMatrix() {
        // Nhập số dòng của ma trận 1
        int row1 = matrixIO.getNumber(Resource.MATRIX_ENTERROW1);

        // Nhập số cột của ma trận 1
        int col1 = matrixIO.getNumber(Resource.MATRIX_ENTERCOL1);

        // Nhận ma trận 1 từ người dùng
        int matrix1[][] = matrixIO.getMatrix(row1, col1);

        // Nhập số dòng của ma trận 2 với ràng buộc số dòng bằng số cột của ma trận 1
        int row2 = matrixIO.getNumberToRowAndCol(col1, Resource.MATRIX_ENTERROW2, Resource.MATRIX_MULTIEQUAL);

        // Nhập số cột của ma trận 2
        int col2 = matrixIO.getNumber(Resource.MATRIX_ETERCOL2);

        // Nhận ma trận 2 từ người dùng
        int matrix2[][] = matrixIO.getMatrix(row2, col2);

        // Tạo ma trận kết quả với số dòng của ma trận 1 và số cột của ma trận 2
        int result[][] = new int[row1][col2];

        // Lặp qua từng hàng của ma trận 1
        for (int i = 0; i < row1; i++) {
            // Lặp qua từng cột của ma trận 2
            for (int j = 0; j < col2; j++) {
                //Tính tổng tích các phần tử tương ứng trong ma trận 1 và ma trận 2
                for (int k = 0; k < row2; k++) {
                    result[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }

        // In ra ma trận 1
        matrixIO.printMatrix(matrix1, row1, col1);
        System.out.println(Resource.MATRIX_MULTI); 
        
        // In ra ma trận 2
        matrixIO.printMatrix(matrix2, row2, col2);
        System.out.println(Resource.MATRIX_EQUAL); 

        // In ra ma trận kết quả
        matrixIO.printMatrix(result, row1, col2);

    }

}
