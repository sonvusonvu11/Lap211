
/**
 * Lớp tạo thủ kho
 * 
 * @version J1.S.P0105  12 Oct 2023
 * @author Son Vu
 */
public class StoreKeeper {

    /**
     * biến để khai báo tên thủ kho
     */
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public StoreKeeper(String name) {
        this.name = name;
    }

    public void showStoreKeeper() {
        System.out.println("Ten thu kho: " + name);
    }

}
