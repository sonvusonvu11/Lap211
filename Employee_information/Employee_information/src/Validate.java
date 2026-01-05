
import java.util.Scanner;

/**
 * Lớp quản lý input
 * 
 * @version J1.S.P0101  12 Oct 2023
 * @author Son Vu
 */
public class Validate {
    
    /**
     * khai báo biến sc để nhập
     */
    private Scanner sc = new Scanner(System.in);
    
    /**
     * Phương thức để kiểm tra và nhận một số thực từ người dùng.
     */
    public double checkDouble() {
        while (true) {
            try {
                double result = Double.parseDouble(sc.nextLine());
                if (result <= 0) {
                    throw new NumberFormatException();
                }
                return result;
            } catch (NumberFormatException e) {
                System.out.println(Resource.INPUT_DOUBLE);
            }
        }
    }

    /**
     * Phương thức để kiểm tra và nhận một số nguyên từ người dùng.
     */
    public int checkInt() {

        while (true) {
            try {
                int result = Integer.parseInt(sc.nextLine());
                if (result <= 0) {
                    throw new NumberFormatException();
                }

                return result;
            } catch (NumberFormatException e) {
                System.out.println(Resource.INPUT_INTEGER);
            }
        }
    }

    public Validate() {
    }

    /**
     * Phương thức nhập chuỗi
     * @return result
     */
    public String inputString() {
        String result = "";
        while (true) {            
            result = sc.nextLine().trim();
            if(result.isEmpty())
                System.out.println(Resource.EMPTY);
            else
                return result;
            
        }
    }
}
