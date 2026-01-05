
package Manage;

/**
 * Lớp đại diện để vào chương trình đăng nhập hệ thống
 * 
 * @version J1.S.P0070  23 Oct 2023
 * @author Son Vu
 */
public class Main {
    public static void main(String[] args) {
        ManageAccount ma = new ManageAccount();
        
        AccountIO validate = new AccountIO();
        
        while (true) {            
            showMenu();
            int choice = validate.getInt(Resource.MESSAGE01, Resource.MESSAGE02, 1, 3);
            switch(choice){
                case 1: 
                    ma.loginByVi();
                    break;
                case 2:
                    ma.loginByEn();
                    break;
                case 3:
                    System.out.println("bye");
            }
        }
    }
    
    
    public static void showMenu(){
        System.out.println(Resource.MENU);
        System.out.println(Resource.MENU_VN);
        System.out.println(Resource.MENU_EN);
        System.out.println(Resource.MENU_EXIT);
    }
}
