/**
 * Lớp để tính toán và chuyển đổi hệ cơ số
 * 
 * @version J1.S.P0011  16 Oct 2023
 * @author Son Vu
 */
package j1.s.p0011;

    
public class Convert {
    
    /**
     * Chuyển đổi một số hệ cơ số khác (dưới dạng chuỗi) thành hệ cơ số 10.
     *
     * @param other Chuỗi biểu diễn số hệ cơ số khác.
     * @param base  Cơ số của số đang biểu diễn (2, 10 hoặc 16).
     * @return Số hệ cơ số 10 tương ứng với chuỗi đầu vào.
     */
    public int otherTodec(String other, int base){
        int result = 0;
        String HEX = Resource.HEX;
        int others = other.length();
        for (int i = 0; i < others; i++) {
            result += HEX.indexOf(other.toUpperCase().charAt(i)) 
                    * Math.pow(base, other.length() - 1 - i);
            
            
            
        }
        return result;
    }
    
    /**
     * Chuyển đổi một số hệ cơ số 10 thành hệ cơ số khác.
     *
     * @param dec   Số hệ cơ số 10.
     * @param base  Cơ số mục tiêu (2, 10 hoặc 16).
     * @return Chuỗi biểu diễn số hệ cơ số mục tiêu tương ứng với số đầu vào.
     */
    public String decToOther(int dec, int base){
        String result = "";
        String HEX = Resource.HEX;
        while (dec > 0) {            
            result = HEX.charAt(dec % base) + result;
            dec /= base;
        }
        return result;
    }
}
