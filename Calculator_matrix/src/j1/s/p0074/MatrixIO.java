/**
 * Lớp quản lí main
 *
 * @version J1.S.P0011  19 Oct 2023
 * @author Son Vu
 */
package j1.s.p0074;

import java.util.*;

/**
 *
 * @author Admin
 */
public class MatrixIO {

    /**
     * Biến để nhập dữ liệu
     */
    Scanner sc = new Scanner(System.in);

    /**
     * Kiểm tra và trả về một số nguyên nằm trong khoảng [min, max].
     *
     * @param min Giá trị nhỏ nhất có thể chấp nhận.
     * @param max Giá trị lớn nhất có thể chấp nhận.
     * @return Số nguyên hợp lệ trong khoảng đã cho.
     */
    public int checkLimit(int min, int max) {
        // Vòng lặp vô hạn để yêu cầu người dùng nhập một lựa chọn (choice)
        while (true) {
            // Đọc một số nguyên từ người dùng và lưu vào biến 'choice'
            int choice = checkInputInt();

            // Kiểm tra xem lựa chọn (choice) có nằm ngoài phạm vi cho phép (min đến max) hay không
            if (choice < min || choice > max) {
                // Nếu lựa chọn không hợp lệ, in ra thông báo lỗi (Resource.MENU_CHOICE)
                System.out.println(Resource.MENU_CHOICE);
            } else {
                // Nếu lựa chọn hợp lệ, thoát khỏi vòng lặp và trả về giá trị 'choice'
                return choice;
            }
        }
    }

    /**
     * Kiểm tra và trả về một số nguyên từ người dùng.
     *
     * @return Số nguyên hợp lệ.
     */
    public int checkInputInt() {
        while (true) {
            try {
                int number = Integer.parseInt(sc.nextLine());
                return number;
            } catch (Exception e) {

                System.out.println(Resource.ERR);
            }
        }
    }

    /**
     * Nhận một số nguyên từ người dùng dựa trên thông báo đã cho.
     *
     * @param msg Thông báo để yêu cầu người dùng nhập số nguyên.
     * @return Số nguyên đã nhập.
     */
    public int getNumber(String msg) {
        System.out.print(msg);
        int number = checkInputInt();
        return number;
    }

    /**
     * Nhập ma trận từ người dùng dựa trên số hàng và số cột đã cho.
     *
     * @param row Số hàng của ma trận.
     * @param col Số cột của ma trận.
     * @return Ma trận được nhập từ người dùng.
     */
    public int[][] getMatrix(int row, int col) {
        int matrix[][] = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                matrix[i][j] = getNumber(Resource.MATRIX_ENTER + Resource.MATRIX_M + (i + 1) + Resource.MATRIX_D + Resource.MATRIX_M + (j + 1) + Resource.MATRIX_D + ": ");

            }
        }
        return matrix;
    }

    /**
     * In ma trận ra màn hình.
     *
     * @param matrix Ma trận cần in.
     * @param row Số hàng của ma trận.
     * @param col Số cột của ma trận.
     */
    public void printMatrix(int matrix[][], int row, int col) {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(Resource.MATRIX_M + matrix[i][j] + Resource.MATRIX_D);
            }
            System.out.println();
        }
    }

    /**
     * Kiểm tra xem hai số nguyên có bằng nhau hay không.
     *
     * @param number1 Số nguyên thứ nhất.
     * @param number2 Số nguyên thứ hai.
     * @return True nếu hai số bằng nhau, False nếu khác nhau.
     */
    public boolean checkEqual(int number1, int number2) {
        if (number1 == number2) {
            return true;
        }
        return false;
    }

    /**
     * Hàm kiểm tra xem số cột và số hàng có hợp lệ để tính toán hay ko
     *
     * @param numberToEqual Giá trị cần kiểm tra.
     * @param msg Thông báo để yêu cầu người dùng nhập số nguyên.
     * @param err Thông báo lỗi nếu số nguyên không bằng giá trị cần kiểm tra.
     * @return Số nguyên hợp lệ bằng với giá trị đã cho.
     */
    public int getNumberToRowAndCol(int numberToEqual, String msg, String err) {
        // Khai báo một vòng lặp vô hạn để thực hiện việc nhập số và kiểm tra
        while (true) {
            System.out.print(msg);

            // Đọc một số nguyên từ người dùng và lưu vào biến 'number'
            int number = checkInputInt();

            //Kiểm tra xem số 'number'có bằng với số 'numberToEqual'hay không
            if (checkEqual(number, numberToEqual)) {
                // Nếu bằng nhau, thoát khỏi vòng lặp và trả về giá trị 'number'
                return number;
            } else {
                // Nếu không bằng, in ra thông báo lỗi 
                System.out.println(err);
            }
        }
    }

}
