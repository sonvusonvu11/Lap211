/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Manage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.ResourceBundle;

/**
 * Lớp quản lý Account và quản lý điều kiện đăng nhập 
 *
 * @version J1.S.P0070 23 Oct 2023
 * @author Son Vu
 */
public class ManageAccount {

    private List<Account> accountList = new ArrayList<>();

    AccountIO accountIO = new AccountIO();

    /**
     * Đăng nhập bằng tiếng Việt.
     */
    void loginByVi() {
        Locale localeVi = new Locale("Vi");
        loginFunction(localeVi);
    }

    /**
     * Đăng nhập bằng tiếng Anh.
     */
    void loginByEn() {
        Locale localeEn = new Locale("En");
        loginFunction(localeEn);
    }

    /**
     * Phương thức chung cho quá trình đăng nhập, chấp nhận một đối tượng Locale
     * để xác định ngôn ngữ.
     */
    private void loginFunction(Locale locale) {
        ResourceBundle bundle = ResourceBundle.getBundle("Language/message", locale);
        String accountNumber = accountIO.getString(bundle.getString("messageAccountNumber"),
                bundle.getString("messageAccountNumberError"),
                accountIO.REGEX_ACCOUNT_NUMBER);

        String password = accountIO.getString(bundle.getString("messageAccountPassword"),
                bundle.getString("messageAccountPasswordError"),
                accountIO.REGEX_PASSWORD);

        handleCaptcha(bundle.getString("messageCaptcha"),
                bundle.getString("messageCaptchaInput"),
                bundle.getString("messageCaptchaError"));

        boolean isAccountExits = checkAccountExist(accountList, accountNumber, password);
        if (isAccountExits) {
            System.out.println(bundle.getString("messageLoginSucess"));
        } else {
            System.out.println(bundle.getString("messageAccountError"));
        }

    }

    /**
     * Xử lý quá trình nhập captcha và kiểm tra tính hợp lệ của nó.
     */
    private void handleCaptcha(String msgCaptcha, String msgCaptchaInput, String msgCaptchaError) {
        String captcha = generateCaptcha();
        System.out.print(msgCaptcha);
        System.out.println(captcha);

        while (true) {
            String inputCaptcha = accountIO.getString(msgCaptchaInput, msgCaptchaError, accountIO.REGEX_CAPTCHA);
            if (captcha.equals(inputCaptcha)) {
                break;
            } else {
                System.out.println(msgCaptchaError);
            }
        }

    }

    /**
     * Tạo captcha ngẫu nhiên.
     */
    private String generateCaptcha() {
        Random random = new Random();

        String captcha = "";

        int baseCondition = 62;

        int number = 0;
        int base;

        for (int i = 0; i < 6; i++) {
            base = Math.abs(random.nextInt()) % baseCondition;
            if (base < 26) {
                number = base + 65;
            } else if (base < 52) {
                number = base + 71;
            } else {
                number = base - 4;
            }
            char character = (char) number;
            captcha += character;
        }
        return captcha;
    }

    /**
     * Kiểm tra xem tài khoản có tồn tại trong danh sách tài khoản hay không.
     */
    private boolean checkAccountExist(List<Account> acountList, String accountNumber, String password) {
        for (Account account : acountList) {
            if (account.getAccountNumber().equals(accountNumber)
                    && account.getPassword().equals(password)) {
                return true;
            }
        }

        return false;
    }
}
