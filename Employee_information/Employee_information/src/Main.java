
import java.util.Scanner;

/**
 * Lớp quản lý main.
 *
 * @version J1.S.P0101 2 Oct 2023
 * @author Son Vu
 */
public class Main {

     /**
     * khai báo class để quản lý dữ liệu
     */
    static Manager manager = new Manager();

    /**
     * khai báo class để quản lý dữ liệu
     */
    static Validate validate = new Validate();
    
    //gọi những employees có sẵn
       

    
    public static void main(String[] args) {
        

        
        //khai náo biến để nhập 
        int option = 0;

        manager.employees();
        
        // Hiển thị menu và xử lý lựa chọn của người dùng.
        while (option != 6) {

            System.out.println(Resource.MENU);

            System.out.println(Resource.ADD_E);
            System.out.println(Resource.UPDATE);
            System.out.println(Resource.REMOVE);
            System.out.println(Resource.SEARCH);
            System.out.println(Resource.SORT);
            System.out.println(Resource.EXIT);
            System.out.print(Resource.CHOOSE);
            option = validate.checkInt();
            Employee employee = new Employee();
            if (option > 6) {
                System.out.println(Resource.PLEASE_INPUT);
            } else {
                switch (option) {

                    //thêm 1 nhân viên mới
                    case 1:

                        employee = createEmployee();
                        manager.addEmployees(employee);
                        manager.printList();
                        break;

                    //update 1 nhân viên    
                    case 2:

                        System.out.print(Resource.INPUT_ID);
                        String id = validate.inputString();
                        update(id);
                        break;

                    //xóa 1 nhân viên    
                    case 3:
                        System.out.print(Resource.TO_REMOVE);
                        manager.removeEmployees(validate.inputString());
                        break;

                    //tìm kiếm nhân viên theo tên    
                    case 4:
                        System.out.print(Resource.TO_SEARCH);
                        manager.searchEmployees();
                        break;

                    //sắp xếp danh sách theo lương
                    case 5:
                        System.out.println(Resource.SORTBY_SALARY);
                        manager.sortEmployees();
                        break;
                    case 6:
                        System.out.println(Resource.BYE);
                        break;

                }
            }

        }

    }

   

    private static Employee createEmployee() {

        //khai báo id nhân viên
        String id;

        // Tên lót của nhân viên (first name)
        String fistName;

        // Tên (last name) của nhân viên 
        String lastName;

        // Số điện thoại của nhân viên 
        String phone;

        // Địa chỉ email của nhân viên 
        String email;

        // Địa chỉ của nhân viên 
        String address;

        // Ngày tháng năm sinh của nhân viên (Date of Birth)
        String DOB;

        // Giới tính của nhân viên 
        String sex;

        // Lương của nhân viên 
        double salary;

        // Đơn vị công tác của nhân viên 
        String agency;

        //check xem ID có bị trùng không
        while (true) {
            System.out.print(Resource.INPUT_ID);
            //nếu id mà khác null chứng tỏ chưa có id
            id = validate.inputString();
            if (manager.checkId(id) == null) {
                break;
            } else {
                //nếu có id trùng thì sẽ nhập lại 
                System.out.println(Resource.ID_UPLY);
            }
        }

        //nhập first name  của nhân viên 
        System.out.print(Resource.INPUT_FNAME);
        fistName = validate.inputString();

        //nhập last name của nhân viên 
        System.out.print(Resource.INPUT_LNAME);
        lastName = validate.inputString();

        //nhập số điện thoại của nhân viên 
        System.out.print(Resource.INPUT_PHONE);
        phone = validate.inputString();

        //nhập email của nhân viên 
        System.out.print(Resource.INPUT_EMAIL);
        email = validate.inputString();

        //nhập địa chỉ của nhân viên 
        System.out.print(Resource.INPUT_ADDRESS);
        address = validate.inputString();

        //nhập ngày sinh của nhân viên 
        System.out.print(Resource.INPUT_DOB);
        DOB = validate.inputString();

        //nhập giới tính của nhân viên 
        System.out.print(Resource.INPUT_SEX);
        sex = validate.inputString();

        //nhập lương của nhân viên 
        System.out.print(Resource.INPUT_SALARY);
        salary = validate.checkDouble();

        //nhập đơn vị công tác của nhân viên 
        System.out.print(Resource.INPUT_AGENCY);
        agency = validate.inputString();

        Employee employee = new Employee(id, fistName, lastName, phone, email, address, DOB, sex, salary, agency);
        return employee;
    }

    private static void update(String id) {
        if (manager.checkId(id) != null) {
           Employee employee = updateEmployee(id);
            manager.updateEmployees(id, employee);
        } else {
            System.out.println(Resource.NOT_FOUNDID);
        }
    }

    private static Employee updateEmployee(String id) {

        System.out.print(Resource.INPUT_FNAME);
        String firstName = validate.inputString();

        System.out.print(Resource.INPUT_LNAME);
        String lastName = validate.inputString();

        System.out.print(Resource.INPUT_PHONE);
        String phone = validate.inputString();

        System.out.print(Resource.INPUT_EMAIL);
        String email = validate.inputString();

        System.out.print(Resource.INPUT_ADDRESS);
        String address = validate.inputString();

        System.out.print(Resource.INPUT_DOB);
        String dayOfBirth = validate.inputString();

        System.out.print(Resource.INPUT_SEX);
        String sex = validate.inputString();

        System.out.print(Resource.INPUT_SALARY);
        double salary = validate.checkDouble();

        System.out.print(Resource.INPUT_AGENCY);
        String agency = validate.inputString();

        System.out.println(Resource.SUCESS);
        Employee employee = new Employee(id, firstName, lastName, phone, email, address, dayOfBirth, sex, salary, agency);
        return employee;

    }

}
