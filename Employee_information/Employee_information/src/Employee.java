
/**
 * Lớp tạo nhân viên.
 *
 * @version J1.S.P0101  2 Oct 2023
 * @author Son Vu
 */
public class Employee {

    /**
     * khai báo id nhân viên.
     */
    private String id;

    /**
     * Tên lót của nhân viên  (first name)
     */
    private String firstName;

    /**
     * Tên của nhân viên (last name)
     */
    private String lastName;

    /**
     * Số điện thoại của nhân viên 
     */
    private String phone;

    /**
     * Địa chỉ email của nhân viên 
     */
    private String email;

    /**
     * Địa chỉ của nhân viên 
     */
    private String address;

    /**
     * Ngày tháng năm sinh của nhân viên  (Date of Birth)
     */
    private String DOB;

    /**
     * Giới tính của nhân viên 
     */
    private String sex;

    /**
     * Lương của nhân viên 
     */
    private double salary;

    /**
     * Đơn vị công tác của nhân viên 
     */
    private String agency;

    public Employee(String id, String fName, String lName, String phone, String email, String address, String DOB, String sex, double salary, String agency) {
        this.id = id;
        this.firstName = fName;
        this.lastName = lName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.DOB = DOB;
        this.sex = sex;
        this.salary = salary;
        this.agency = agency;
    }

    public Employee() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getfirstName() {
        return firstName;
    }

    public void setfirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getlastName() {
        return lastName;
    }

    public void setlastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDOB() {
        return DOB;
    }

    public void setDOB(String DOB) {
        this.DOB = DOB;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getAgency() {
        return agency;
    }

    public void setAgency(String agency) {
        this.agency = agency;
    }

    //hàm để in thông tin nhân viên
    public void showProfile() {
        System.out.printf("|%8s|%15s|%15s|%11s|%25s|%15s|%8s|%4s|%10f|%15s|\n",
                id, firstName, lastName, phone, email, address, DOB, sex, salary, agency);
    }

}
