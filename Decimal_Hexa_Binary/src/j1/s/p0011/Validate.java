/**
 * Lớp quản lí cơ số đầu vào
 * 
 * @version J1.S.P0011  16 Oct 2023
 * @author Son Vu
 */
package j1.s.p0011;

import java.util.Scanner;


public class Validate {

    private Scanner sc = new Scanner(System.in);

    /**
     * Lấy giá trị cơ số từ người dùng.
     *
     * @param message     Thông báo để yêu cầu người dùng nhập giá trị cơ số.
     * @param errorMessage Thông báo lỗi nếu giá trị cơ số không hợp lệ.
     * @return Giá trị cơ số hợp lệ (2, 10 hoặc 16).
     */
    public int getBase(String msg, String err){
        while (true) {   
            System.out.print(msg);
            int base = checkInputInt();
        if(base == 2 || base == 16 || base == 10)
            return base;
        else
            System.out.println(err);
        }
    }
    
    /**
     * Lấy giá trị đầu vào từ người dùng dựa trên cơ số đã chọn.
     *
     * @param message     Thông báo để yêu cầu người dùng nhập giá trị đầu vào.
     * @param errorMessage Thông báo lỗi nếu giá trị đầu vào không hợp lệ.
     * @param base        Cơ số đã chọn (2, 10 hoặc 16).
     * @return Giá trị đầu vào hợp lệ.
     */
    public String getValue(String msg, String err, int base){
        while (true) {            
            System.out.print(msg);
            String value = checkInputString();
            switch(base){
                case 2:
                    if(value.matches(Resource.MATCHES1))
                        return value;
                    break;
                case 10:
                    if(value.matches(Resource.MATCHES2))
                        return value;
                    break;
                case 16:
                    if(value.matches(Resource.MATCHES3))
                        return value;
                    break;
            }
            System.out.println(err);
        }
    }
    
    /**
     * Kiểm tra và trả về một số nguyên dương từ người dùng.
     *
     * @return Số nguyên dương hợp lệ.
     */
    public int checkInputInt() {
        while (true) {
            try {
                int n = Integer.parseInt(sc.nextLine());
                if (n < 0) {
                    throw new NumberFormatException();
                }
                return n;
            } catch (Exception e) {
                System.out.print("Please input unsign integer: ");
            }
        }
    }
    
    /**
     * Kiểm tra và trả về một chuỗi không trống từ người dùng.
     *
     * @return Chuỗi không trống hợp lệ.
     */
    public String checkInputString() {
        String result = "";
        while (true) {
            result = sc.nextLine();
            if (result.isEmpty()) 
                System.out.println("No emolty");
             else 
                return result;
        }
        
    }
}
    