/**
 * Lớp quản lí main
 * 
 * @version J1.S.P0011  19 Oct 2023
 * @author Son Vu
 */
package j1.s.p0074;

/**
 *
 * @author Admin
 */
public class Main {
    public static void main(String[] args) {
        // Tạo đối tượng của lớp Caculator để thực hiện các phép tính ma trận
        Caculator caculator = new Caculator();
        
        // Tạo đối tượng của lớp Validate để kiểm tra và nhập dữ liệu
        MatrixIO matrixIO = new MatrixIO();
        
        int choice = 1;
        while (choice != 0) {            
            // Hiển thị menu chương trình
        System.out.println(Resource.MENU);
        System.out.println(Resource.MENU_ADD);
        System.out.println(Resource.MENU_SUB);
        System.out.println(Resource.MENU_MULTI);
        System.out.println(Resource.MENU_QUIT);
        System.out.print(Resource.MENU_INPUTCHOICE);
        
        // Nhận và kiểm tra lựa chọn của người dùng, đảm bảo nó nằm trong khoảng [1, 4]
        choice = matrixIO.checkLimit(1, 4);
        
        // Dựa vào lựa chọn của người dùng, thực hiện các phép tính hoặc thoát khỏi chương trình
        switch (choice){
            case 1:
                // Thực hiện phép cộng hai ma trận
                caculator.addMatrix();
                break;
            case 2:
                // Thực hiện phép trừ hai ma trận
                caculator.subMatrix();
                break;
            case 3:
                // Thực hiện phép nhân hai ma trận
                caculator.multiMatrix();
                break;
            case 4:
                // Hiển thị thông báo và thoát khỏi chương trình
                System.out.println(Resource.MENU_BYE);
        }
        }
    }

}
