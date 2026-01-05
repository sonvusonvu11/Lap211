
package j1.s.p0103;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 *Lớp này dùng để so sánh ngày tháng năm và đưa ra thứ tự của từng ngày tháng năm
 * @version 12/10/2023/
 * @author DELL
 */
public class CompareDate {

    
    private static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        // TODO code application logic here
        
        inputDate();
    }
    
    /**
     * Hàm dùng để kiểm tra khoảng trắng của đầu vào.
     * @return Chuỗi không rỗng.
     */
    public static String checkIsEmpty(){
        String string;
        while(true){
            string = sc.nextLine().trim();
            if(!string.isEmpty()){
                break;
            }
                System.err.println(Resours.checkMesseges);
        }
        return string;
    }
    
    /**
     * Kiểm tra xem một chuỗi ngày tháng có hợp lệ hay không.
     * 
     * @param dateString Chuỗi ngày tháng cần kiểm tra.
     * @return Trả về true nếu chuỗi ngày tháng hợp lệ, ngược lại trả về false.
     */
    
    public static boolean isVaildDate(String dateString){
        SimpleDateFormat dateFormat = new SimpleDateFormat(Resours.messeges_1);
       
        /**
         * Đặt chế độ linh hoạt của đối tượng SimpleDateFormat thành false,
        đưa ra ngoại lệ nếu ngày tháng không hợp lệ. 
        */ 
        dateFormat.setLenient(false);
        
        try {
            /**
            Sử dụng đối tượng SimpleDateFormat để chuyển đổi chuỗi dateString 
            thành đối tượng Date trả về true và ngược lại. */
             Date date = dateFormat.parse(dateString);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
    
    
    /**
     * Nhập vào 2 ngày tháng năm.
     * Và so sánh đưa ra kết quả sau khi so sánh của date1 và date2.
     */
    public static void inputDate(){
        
        System.out.print(Resours.messeges_2);
        String stringDate1 = checkIsEmpty();
        
        System.out.print(Resours.messgess_3);
        String stringDate2 = checkIsEmpty();
        
        /* Định dạng chuỗi ngày tháng.*/
        SimpleDateFormat date = new SimpleDateFormat(Resours.messeges_1);

        
        /** Dùng isVailDate để nhận biết 1 trong 2 hoặc cả 2 stringDate 
        lỗi hoặc không tồn tại.
        */
        if( (!isVaildDate(stringDate1)) || (!isVaildDate(stringDate2)) ){
            System.out.println(Resours.messgess_4);
            System.err.println(Resours.messgess_5);
            return;
        }
        
        try {
            /** Chuyển đổi 2 stringDate thành đối tượng Date bằng cách sử dụng
            đối tượng date chuyển đổi */
            Date date1 = date.parse(stringDate1);
            Date date2 = date.parse(stringDate2);
            
            /* So sánh 2 date nhập vào bằng compareTo */
            int compare = date1.compareTo(date2);
            System.out.println(Resours.messgess_4);
            
            if( compare < 0){
                System.out.println(Resours.messgess_6);
            }else if(compare == 0){
                System.out.println(Resours.messgess_7);
            }else{
                System.out.println(Resours.messgess_8);
            }
        } catch (ParseException e) {
            
            System.err.println(Resours.messgess_9);
        }
    }
}
