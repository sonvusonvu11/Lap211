
/**
 * Lớp quản lý đầu vào
 *
 *
 * @version J1.S.P0105  12 Oct 2023
 * @author Son Vu
 */
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.*;

public class Input {

    /**
     * biến để nhập dữ liệu
     */
    private Scanner sc = new Scanner(System.in);

    /**
     * Phương thức để check chuỗi trống
     */
    public String checkString() {
        //biến tạm để khởi 
        String result = "";
        while (true) {
            result = sc.nextLine();
            if (!result.isEmpty()) {
                return result;
            }
        }
    }

    /**
     * Phương thức để check số nguyên
     */
    public int checkInt() {
        //biến tạm để khởi 
        int result = 0;
        while (true) {
            try {
                result = Integer.parseInt(sc.nextLine());
                if (result <= 0) {
                    throw new NumberFormatException();
                }
                return result;
            } catch (Exception e) {
                System.out.print("Nhap so nguyen duong: ");
            }
        }
    }

    /**
     * Phương thức để check số thực
     */
    public double checkDouble() {
        //biến tạm để khởi 
        double result = 0;
        while (true) {
            try {
                result = Double.parseDouble(sc.nextLine());
                if (result <= 0) {
                    throw new NumberFormatException();
                }
                return result;
            } catch (Exception e) {
                System.out.print("Nhap so duong: ");
            }
        }
    }

    /**
     * Phương thức để check format của ngày
     */
    public Date checkDate() {
        SimpleDateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy");
        while (true) {
            try {
                String inputString = checkString();
                Date date = inputFormat.parse(inputString);
                inputString = inputFormat.format(date);
                return inputFormat.parse(inputString);

            } catch (Exception e) {

                System.out.println("Nhap dung form dd/MM/yyyy");
            }
        }
    }
}
