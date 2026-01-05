/**
 * Lớp quản lí main
 * @version J1.S.P0011  16 Oct 2023
 * @author Son Vu
 */
package j1.s.p0011;

public class Main {

    public static void main(String[] args) {
        Validate validate = new Validate();
        Convert convert = new Convert();

        while (true) {
            // Hiển thị thông báo cho người dùng
            System.out.println(Resource.FORM);

            // Nhận và kiểm tra giá trị cơ số đầu vào
            int inBase = validate.getBase(Resource.SUCESS_INBASE, Resource.ERR_BASE);

            // Nhận và kiểm tra giá trị đầu vào theo cơ số đã chọn
            String value = validate.getValue(Resource.SUCESS_VALUE,
                    Resource.ERR_VALUE, inBase);
            
             // Nhận và kiểm tra giá trị cơ số đầu ra
            int outBase = validate.getBase(Resource.ENTER_OUTBASE, Resource.ERR_BASE);

            System.out.println(Resource.CHANGE);
            System.out.println(Resource.OUTPUT);

            if (inBase == 10) {
                // Nếu cơ số đầu vào là 10, chuyển đổi trực tiếp và in kết quả
                System.out.println(convert.decToOther(Integer.parseInt(value), outBase));
            } else {
                // Nếu cơ số đầu vào không phải 10, chuyển đổi đầu vào thành cơ số 10, sau đó chuyển đổi thành cơ số đầu ra và in kết quả
                int decTmp = convert.otherTodec(value, inBase);
                System.out.println(convert.decToOther(decTmp, outBase));
            }
            break;

        }

    }
    
}
