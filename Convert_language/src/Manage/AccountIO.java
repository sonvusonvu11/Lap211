/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Manage;

import java.util.Scanner;

/**
 * Lớp để nhập dữ liệu và trả về dữ liệu
 * 
 * @version J1.S.P0070  23 Oct 2023
 * @author Son Vu
 */
public class AccountIO {

    /**
     * Kiểm tra xem chuỗi có phải là một số tài khoản với đúng 10 chữ số không.
     * \\d : matches 0 - 9 {10}: enough 10 times *
     */
    public static final String REGEX_ACCOUNT_NUMBER = "\\d{10}";

    /**
     * Kiểm tra xem mật khẩu phải có ít nhất một chữ số và một chữ cái, và nó
     * phải nằm trong khoảng từ 8 đến 31 ký tự. ?= : Matches with a pattern
     * before a string. .* : Matches character zero or more times.
     *
     * {8,31} : A pattern matches between 8 -> 31 times.
     */
    public static final String REGEX_PASSWORD = "(?=.*\\d.*)(?=.*[a-zA-Z].*).{8,31}";

    /**
     * Kiểm tra xem chuỗi có chứa ít nhất một ký tự chữ cái hoặc số (a-z, A-Z,
     * 0-9) hay không.
     *
     * [a-zA-Z0-9] : Matches a - z, A - Z,0-9
     */
    public static final String REGEX_CAPTCHA = "(.*[a-zA-Z0-9])";

    Scanner sc = new Scanner(System.in);

    /**
     * Phương thức getInt yêu cầu người dùng nhập một số nguyên và kiểm tra nó
     * trong khoảng cho trước.
     *
     * @param message Thông báo hiển thị cho người dùng.
     * @param error Thông báo lỗi hiển thị nếu dữ liệu nhập không hợp lệ.
     * @param min Giá trị tối thiểu cho phép.
     * @param max Giá trị tối đa cho phép.
     * @return Số nguyên hợp lệ do người dùng nhập.
     */
    public int getInt(String message, String error, int min, int max) {
        int input;
        while (true) {

            System.out.println(message);
            try {
                input = Integer.parseInt(sc.nextLine());
                if (input < min || input > max) {
                    System.out.printf(Resource.MESSAGE03, min, max);
                } else {
                    return input;
                }
            } catch (Exception e) {
                System.out.println(error);
            }
        }

    }

    /**
     * Phương thức getString yêu cầu người dùng nhập một chuỗi và kiểm tra nó
     * dựa trên biểu thức chính quy cho trước.
     *
     * @param message Thông báo hiển thị cho người dùng.
     * @param error Thông báo lỗi hiển thị nếu dữ liệu nhập không hợp lệ.
     * @param regex Biểu thức chính quy dùng để kiểm tra dữ liệu nhập.
     * @return Chuỗi hợp lệ do người dùng nhập.
     */
    public String getString(String message, String error, String regex) {
        while (true) {
            System.out.print(message);
            try {
                String input = sc.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println(Resource.MESSAGE04);
                } else {
                    if (input.matches(regex)) {
                        return input;
                    }
                    System.out.println(error);
                }
            } catch (Exception e) {
            }
        }
    }
}
