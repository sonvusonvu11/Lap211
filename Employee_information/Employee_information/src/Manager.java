
import java.util.*;

/**
 * Lớp quản lý nhân viên.
 *
 * @version J1.S.P0101 2 Oct 2023
 * @author Son Vu
 */
public class Manager {

    /**
     * khai báo class để nhập dữ liệu
     */
    private Validate validate = new Validate();

    /**
     * khai báo danh sách employees để quản lý nhân viên
     */
    private List<Employee> listEmployees = new ArrayList<>();

    /**
     * Phương thức để thêm một nhân viên mới vào danh sách.
     *
     * @param employee
     */
    public void addEmployees(Employee employee) {

        //add vào danh sách Empoyees(E)
        listEmployees.add(employee);
        System.out.println(Resource.SUCESS);

    }

    /**
     * Phương thức để in ra danh sách nhân viên.
     */
    public void printList() {
        if (listEmployees.isEmpty()) {
            System.out.println(Resource.NO_LIST);
        } else {
            //in ra từng nhân viên trong danh sách 
            for (int i = 0; i < listEmployees.size(); i++) {
                listEmployees.get(i).showProfile();
            }
        }

    }

    /**
     * Phương thức để kiểm tra ID có tồn tại chưa
     *
     * @param id đưa vào id
     */
    public Employee checkId(String id) {

        if (listEmployees.isEmpty()) {
            return null;
        }

        //nếu có id trước đó rồi thì sẽ return 1 đối tượng Employee
        for (int i = 0; i < listEmployees.size(); i++) {
            if (listEmployees.get(i).getId().equalsIgnoreCase(id)) {
                return listEmployees.get(i);
            }
        }

        //nếu đi hết danh sách mà không tìm thấy id thì return null
        return null;
    }

    /**
     * Phương thức để loại bỏ một nhân viên khỏi danh sách dựa trên ID.
     *
     * @param id đưa vào id
     */
    public void removeEmployees(String id) {

        //khai báo biến check
        boolean check = true;
        if (listEmployees.isEmpty()) {
            System.out.println(Resource.NO_LIST);
        } else {

            //nếu tìm id thấy thì xóa
            for (int i = 0; i < listEmployees.size(); i++) {
                if (listEmployees.get(i).getId().equalsIgnoreCase(id)) {

                    listEmployees.remove(i);
                    check = false;
                }
            }
        }

        //nếu không tìm thấy id thì báo Not found
        if (check == true) {
            System.out.println(Resource.NOT_FOUND);
        } else {
            printList();
        }

    }

    /**
     * Phương thức để tìm kiếm nhân viên theo tên.
     */
    public void searchEmployees() {
        String name = validate.inputString().toUpperCase();

        //khai báo biến check
        boolean check = false;

        //for cả danh sách nếu trả đúng tên thì in nếu không thì báo not found
        for (int i = 0; i < listEmployees.size(); i++) {
            if (listEmployees.get(i).getfirstName().toUpperCase().contains(name.toUpperCase())) {
                check = true;
                listEmployees.get(i).showProfile();
            } else if (listEmployees.get(i).getfirstName().toUpperCase().contains(name.toUpperCase())) {
                check = true;
                listEmployees.get(i).showProfile();
            }

        }

        if (check == false) {
            System.out.println(Resource.NOT_FOUND);
        }

    }

    /**
     * Phương thức để sắp xếp danh sách nhân viên theo lương.
     */
    public void sortEmployees() {

        //đổi vị trí của các nhân viên trong danh sách
        for (int i = 0; i < listEmployees.size() - 1; i++) {
            for (int j = 0; j < listEmployees.size() - i - 1; j++) {
                if (listEmployees.get(j).getSalary() > listEmployees.get(j + 1).getSalary()) {
                    Employee e = listEmployees.get(j);
                    listEmployees.set(j, listEmployees.get(j + 1));
                    listEmployees.set((j + 1), e);

                }
            }
        }
        //đổi xong thì in danh sách
        printList();
    }

    /**
     * Phương thức để cập nhật thông tin của nhân viên.
     *
     * @param id của nhân viên
     * @param employee để set
     */
    public void updateEmployees(String id, Employee employee) {

        // Cập nhật thông tin của nhân viên có id tương ứng trong danh sách
        checkId(id).setfirstName(employee.getfirstName());
        checkId(id).setlastName(employee.getlastName());
        checkId(id).setPhone(employee.getPhone());
        checkId(id).setEmail(employee.getEmail());
        checkId(id).setAddress(employee.getAddress());
        checkId(id).setDOB(employee.getDOB());
        checkId(id).setSex(employee.getSex());
        checkId(id).setSalary(employee.getSalary());
        checkId(id).setAgency(employee.getAgency());

        // In ra thông báo thành công
        System.out.println(Resource.SUCESS);

        // Hiển thị hồ sơ của nhân viên sau khi đã được cập nhật
        checkId(id).showProfile();

    }

    /**
     * Phương thức để thêm những nhân viên
     */
    public void employees() {

        listEmployees.add(new Employee(Resource.SE111, Resource.SON,
                Resource.VU, Resource.PHONE, Resource.EMAIL, Resource.ADDRESS,
                Resource.BIRTHDATE, Resource.SEX, Resource.SALARY, Resource.AGENCY));

        listEmployees.add(new Employee(Resource.SE112, Resource.HUY, Resource.DO,
                Resource.NUMBER2, Resource.EMAIL2, Resource.ADDRESS,
                Resource.BIRTHDATE, Resource.SEX, Resource.SALARY2, Resource.AGENCY));

        listEmployees.add(new Employee(Resource.SE115, Resource.HIEU, Resource.NG,
                Resource.NUMBER3, Resource.EMAIL3, Resource.ADDRESS, Resource.BIRTHDATE,
                Resource.SEX, Resource.SALARY3, Resource.AGENCY));

    }

}
