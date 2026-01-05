/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Manage;

/**
 * Lớp tạo đối tượng Account để xử lý
 * 
 * @version J1.S.P0070  23 Oct 2023
 * @author Son Vu
 */
public class Account {

    /**Tường (hoặc thuộc tính) riêng tư accountNumber để lưu số tài khoản.*/
    private String accountNumber;
    
    /** Trường (hoặc thuộc tính) riêng tư password để lưu mật khẩu.*/
    private String password;

    /**
     * Hàm tạo mặc định không có tham số. Khởi tạo một đối tượng Account mà
     * không cần cung cấp thông tin tài khoản và mật khẩu ban đầu.
     */
    public Account() {
    }

    /**
     * Hàm tạo với tham số. Khởi tạo một đối tượng Account với thông tin tài
     * khoản và mật khẩu được cung cấp.
     *
     * @param accountNumber Số tài khoản của người dùng.
     * @param password Mật khẩu của người dùng.
     */
    public Account(String accountNumber, String password) {
        this.accountNumber = accountNumber;
        this.password = password;
    }

    /**
     * Phương thức getter để lấy số tài khoản.
     *
     * @return Số tài khoản của người dùng.
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Phương thức setter để đặt số tài khoản.
     *
     * @param accountNumber Số tài khoản mới để đặt.
     */
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    /**
     * Phương thức getter để lấy mật khẩu.
     *
     * @return Mật khẩu của người dùng.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Phương thức setter để đặt mật khẩu.
     *
     * @param password Mật khẩu mới để đặt.
     */
    public void setPassword(String password) {
        this.password = password;
    }
}
