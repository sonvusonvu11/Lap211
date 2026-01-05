/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package j1.s.p0071;

import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * Class Chứa phương thức nhập của quản lý tác vụ
 *
 * Code: J1.S.P0071 
 * Author: Son Vu 
 * Version: 1.0
 */
public class TaskIO {

    Scanner sc = new Scanner(System.in);

    public TaskIO() {
    }

    /**
     * Nhập ngày lựa chọn từ bàn phím trong khoảng từ min đến max
     *
     * @return lua chon cua nguoi dung
     */
    public int inputchoice() {
        int result;
        while (true) {
            try {
                result = Integer.parseInt(sc.nextLine().trim());
                if (result < 1 || result > 4) {
                    System.err.println(Resource.iomsgChoice);
                } else {
                    return result;
                }
            } catch (NumberFormatException e) {
                System.err.println(Resource.iomsgChoiceCondition);
            }
        }
    }

    /**
     * Nhập một số loại số nguyên từ bàn phím
     *
     * @return mot so kieu nguyen
     */
    public int inputInt() {
        int result;
        while (true) {
            try {
                result = Integer.parseInt(sc.nextLine().trim());
                return result;
            } catch (NumberFormatException e) {
                System.err.println(Resource.iomsgInt);
            }
        }
    }

    /**
     * Nhập dữ liệu kiểu chuỗi từ bàn phím
     *
     * @return kieu du lieu String 
     */
    public String inputString() {
        String result;
        while (true) {
            result = sc.nextLine();
            if (result.isEmpty()) {
                System.err.println(Resource.iomsgString);
            } else {
                return result;
            }
        }
    }

    /**
     * Thời gian nhập công việc của task từ bàn phím
     *
     * @return From time 
     */
    public double inputFromTime() {
        double result;
        while (true) {
            try {
                result = Double.parseDouble(sc.nextLine().trim());
                if (result < 8.0 || result > 17) {
                    System.err.println(Resource.iomsgTimeFrom);
                } else {
                    return result;
                }
            } catch (NumberFormatException e) {
                System.err.println(Resource.iomsgTimeFromCondition);
            }
        }
    }

    /**
     * Nhập công việc theo thời gian thực hiện task
     *
     * @param fromtime thoi gian ke tu khi task bat dau
     * @return result ket qua lam viec
     */
    public double inputToTime(double fromtime) {
        double result;
        while (true) {
            try {
                result = Double.parseDouble(sc.nextLine().trim());
                if (result < (fromtime + 0.5) || result > 17.5) {
                    System.err.println(Resource.iomsgTimeTo + (fromtime + 0.5) + " to " + Resource.max_time);
                } else {
                    return result;
                }
            } catch (NumberFormatException e) {
                System.err.println(Resource.iomsgTimeToCondition + (fromtime + 0.5) + " to " + Resource.max_time);
            }
        }
    }

    /**
     * Ngày nhập của task từ bàn phím
     *
     * @return kết quả là ngày thực hiện task
     */
    public String inputdate() {
        String result;
        while (true) {
            result = sc.nextLine();
            if (result.isEmpty()) {
                System.err.println(Resource.iomsgString);
            } else {
                if (!result.matches(Resource.datematch)) {
                    System.err.println(Resource.wrongformat);
                } else {
                    SimpleDateFormat dateFormat = new SimpleDateFormat(Resource.dateformat);
                    dateFormat.setLenient(false);
                    try {
                        Date currentDate = new Date();
                        Date inputDate = dateFormat.parse(result);
                        currentDate = dateFormat.parse(dateFormat.format(currentDate));
                        if (inputDate.after(currentDate)) {
                            return result;
                        } else {
                            System.err.println(Resource.datecondition);
                        }
                    } catch (Exception e) {
                        System.err.println(Resource.dateparse);
                    }
                }
            }
        }
    }
}
