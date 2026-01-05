
/**
 * Lớp quản lý sản phẩm
 *
 * @version J1.S.P0105  12 Oct 2023
 * @author Son Vu
 */
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class Manager {

    //khai báo danh danh sách thủ kho
    private List<StoreKeeper> listStoreKeepers = new ArrayList<>();

    //khai báo danh sách sản phẩm
    private List<Product> listProducts = new ArrayList<>();

    Input input = new Input();

    public List<StoreKeeper> getListStoreKeepers() {
        return listStoreKeepers;
    }

    public void setListStoreKeepers(List<StoreKeeper> listStoreKeepers) {
        this.listStoreKeepers = listStoreKeepers;
    }

    /**
     * Phương thức để thêm thủ kho mới.
     */
    public void addStoreKeeper() {
        System.out.println(Resource.INPUT_THUKHO);
        String storeKeeper = input.checkString();

        listStoreKeepers.add(new StoreKeeper(storeKeeper));

        System.out.println(Resource.SUCESS);
    }

    /**
     * Phương thức để in danh sách thủ kho.
     */
    public void printStoreKeeperList() {

        if (listStoreKeepers.isEmpty()) {
            System.out.println(Resource.NOT_FOUNDTK);
        }
        for (StoreKeeper x : listStoreKeepers) {
            x.showStoreKeeper();
        }
    }

    /**
     * Phương thức kiểm tra sự tồn tại của thủ kho dựa trên tên.
     *
     * @param name
     * @param đưa vào tên thủ kho
     * @return StoreKeeper
     */
    public String checkStoreKeeper(String name) {
        if (listStoreKeepers.isEmpty()) {
            System.out.println(Resource.NOT_FOUNDTK);
        } else {
            //nếu có id trước đó rồi thì sẽ return 1 đối tượng Employee
            for (int i = 0; i < listStoreKeepers.size(); i++) {
                if (listStoreKeepers.get(i).getName().equalsIgnoreCase(name)) {
                    return listStoreKeepers.get(i).getName();
                }

            }
        }
        //nếu đi hết danh sách mà không tìm thấy id thì return null
        return null;
    }

    /**
     * Phương thức để thêm sản phẩm mới.
     *
     * @param product
     */
    public void addProduct(Product product) {

        //add vào product list
        listProducts.add(product);
        System.out.println(Resource.SUCESS);
    }

    /**
     * Phương thức để in danh sách sản phẩm.
     */
    void printProductList() {
        if (listProducts.isEmpty()) {
            System.out.println(Resource.EMPTY);
        } else {
            for (int i = 0; i < listProducts.size(); i++) {
                listProducts.get(i).showProduct();
            }
        }
    }

    /**
     * Phương thức so sánh hai ngày.
     *
     * @param đưa vào 2 ngày để sánh
     */
    public boolean date1CompareDate2(Date date1, Date date2) {
        int compareDate = date1.compareTo(date2);

        if (compareDate <= 0) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Phương thức kiểm ID có tồn tại chưa Hàm trả về đối tượng sản phẩm
     *
     * @param id
     * @param đưa vào id
     * @return po
     */
    public Product checkId(String id) {

        for (int i = 0; i < listProducts.size(); i++) {
            if (listProducts.get(i).getId().equalsIgnoreCase(id)) {
                return listProducts.get(i);
            }
        }
        return null;
    }

    /**
     * Phương thức để cập nhật thông tin sản phẩm.
     *
     * @param id của sản phẩm
     * @param product truyền vào từ main
     */
    public void updatePruduct(String id, Product product) {

        // Cập nhật thông tin sản phẩm
        checkId(id).setName(product.getName());

        checkId(id).setLocation(product.getLocation());

        checkId(id).setPrice(product.getPrice());

        checkId(id).setExpiryDate(product.getExpiryDate());

        checkId(id).setDateOfManufacture(product.getDateOfManufacture());

        checkId(id).setCategory(product.getCategory());

        checkId(id).setStoreKeeper(product.getStoreKeeper());

        //nhập ngày nhận( ngày nhận trước ngày hết hạn, sau ngày sản xuất)
        checkId(id).setReceiptDate(product.getReceiptDate());

        //in ra thông tin 
        checkId(id).showProduct();

    }

    /**
     * Phương thức để tìm kiếm sản phẩm.
     */
    public void searchProduct() {
        int option = 0;
        String inputToSearch;
        boolean check = false;
        while (option != 5) {

            if (option > 5) {
                System.out.print(Resource.MENU_SAI);
            } else {
                System.out.println(Resource.MENU);
                System.out.println(Resource.SEARCH_MENU);
                System.out.println(Resource.SEARCH_TEN);
                System.out.println(Resource.SEARCH_DM);
                System.out.println(Resource.SEARCH_THUKHO);
                System.out.println(Resource.SEARCH_SX);
                System.out.println(Resource.MENU_EEXIT);
                System.out.println(Resource.INPUT_NHAP);

                option = input.checkInt();

                switch (option) {

                    //tìm kiếm theo tên
                    case 1:
                        System.out.println(Resource.SEARCH_TEN);
                        System.out.print(Resource.INPUT_NAME);
                        inputToSearch = input.checkString();
                        for (int i = 0; i < listProducts.size(); i++) {
                            if (listProducts.get(i).getName().equalsIgnoreCase(inputToSearch)) {
                                listProducts.get(i).showProduct();
                                check = true;
                            }
                        }
                        if (!check) {
                            System.out.println(Resource.NOT_FOUND);
                        }
                        break;

                    //tìm kiếm theo danh mục    
                    case 2:
                        System.out.println(Resource.SEARCH_DM);
                        System.out.print(Resource.INPUT_DANHMUC);
                        inputToSearch = input.checkString();
                        for (int i = 0; i < listProducts.size(); i++) {
                            if (listProducts.get(i).getCategory().equalsIgnoreCase(inputToSearch)) {
                                listProducts.get(i).showProduct();
                                check = true;
                            }
                        }
                        if (!check) {
                            System.out.println(Resource.NOT_FOUND);
                        }
                        break;

                    //tìm kiếm theo thủ kho    
                    case 3:
                        System.out.println(Resource.SEARCH_THUKHO);
                        System.out.print(Resource.INPUT_THUKHO);
                        inputToSearch = input.checkString();
                        for (int i = 0; i < listStoreKeepers.size(); i++) {
                            if (listProducts.get(i).getStoreKeeper().equalsIgnoreCase(inputToSearch)) {
                                listProducts.get(i).showProduct();
                                check = true;
                            }
                        }
                        if (!check) {
                            System.out.println(Resource.NOT_FOUND);
                        }
                        break;

                    //tìm kiếm theo ngày sản xuất    
                    case 4:
                        System.out.println(Resource.SEARCH_SX);
                        System.out.print(Resource.INPUT_SANXUAT);
                        Date d = input.checkDate();
                        for (int i = 0; i < listProducts.size(); i++) {
                            if (listProducts.get(i).getDateOfManufacture().equals(d)) {
                                listProducts.get(i).showProduct();
                                check = true;
                                break;
                            }
                        }
                        if (!check) {
                            System.out.println(Resource.NOT_FOUND);
                        }
                        break;

                    //thoát    
                    case 5:
                        System.out.println(Resource.MENU_BYE);
                        break;

                }
            }
        }

    }

    /**
     * Phương thức để sắp xếp danh sách sản phẩm theo ngày hết hạn.
     */
    public void sortByExpiryDate() {

        System.out.println("Sap xep theo ngay het han: ");
        for (int i = 0; i < listProducts.size(); i++) {
            for (int j = 0; j < listProducts.size() - i - 1; j++) {
                if (listProducts.get(j).getExpiryDate().compareTo(listProducts.get(j + 1).getExpiryDate()) >= 0) {
                    Product tmp = listProducts.get(j);
                    listProducts.set(j, listProducts.get(j + 1));
                    listProducts.set((j + 1), tmp);
                }
            }
        }
    }

    /**
     * Phương thức để sắp xếp danh sách sản phẩm theo ngày sản xuất.
     */
    public void sortByDOManufacture() {
        System.out.println("Danh sach san pham sap xep theo ngay san xuat: ");
        for (int i = 0; i < listProducts.size() - 1; i++) {
            for (int j = 0; j < listProducts.size() - i - 1; j++) {
                if (listProducts.get(j).getDateOfManufacture().compareTo(listProducts.get(j + 1).getDateOfManufacture()) >= 0) {
                    Product p = listProducts.get(j);
                    listProducts.set(j, listProducts.get(j + 1));
                    listProducts.set(j + 1, p);

                }
            }
        }
    }

    /**
     * Phương thức để để đưa 1 vài sản phẩm có sẵn vào trong productList
     */
    public void product() {
        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

        try {

            listProducts.add(new Product("se111", "banh", "Lao Cai",
                    999, df.parse("6/6/2005"), df.parse("1/4/2003"), "do ngot",
                    "Vinamilk", df.parse("2/6/2004")));

            listProducts.add(new Product("se112", "sua", "Lao Cai",
                    799, df.parse("10/6/2005"), df.parse("9/8/2003"), "do uong",
                    "Vinamilk", df.parse("6/6/2004")));

            listProducts.add(new Product("se115", "coca", "Lao Cai",
                    999, df.parse("17/12/2005"), df.parse("8/6/2003"), "do ngot",
                    "Win", df.parse("3/3/2004")));
        } catch (Exception e) {
        }
    }

    /**
     * Phương thức để để đưa 1 vài thủ kho có sẵn vào trong storeKeppertList
     */
    public void storeKeeper() {

        listStoreKeepers.add(new StoreKeeper("Vinamilk"));
        listStoreKeepers.add(new StoreKeeper("Winmart"));
        listStoreKeepers.add(new StoreKeeper("Big C"));

    }

}
