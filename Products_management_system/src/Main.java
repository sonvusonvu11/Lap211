
import java.util.Date;

/**
 * Lớp quản lý main
 *
 * @version J1.S.P0105 12 Oct 2023
 * @author Son Vu
 */
public class Main {

    static Input input = new Input();

    static Manager manager = new Manager();

    public static void main(String[] args) {

        Product product = new Product();

        //biến để lựa chọn chức năng
        int option = 0;
        manager.product();
        manager.storeKeeper();
        while (option != 6) {
            System.out.println(Resource.MENU);

            System.out.println(Resource.MENU_ADD);
            System.out.println(Resource.MENU_PRODUCT);
            System.out.println(Resource.MENU_UPDATE);
            System.out.println(Resource.MENU_SEARCH);
            System.out.println(Resource.MENU_SORT);
            System.out.println(Resource.MENU_EXIT);
            System.out.print(Resource.INPUT_NHAP);
            option = input.checkInt();
            if (option == 6) {
                System.out.print(Resource.MENU_SAI);
            } else {
                switch (option) {
                    //thêm sản phẩm
                    case 2:

                        manager.printProductList();

                        product = createProduct();
                        manager.addProduct(product);
                        manager.printProductList();

                        break;

                    //thêm thủ kho    
                    case 1:
                        manager.printStoreKeeperList();
                        manager.addStoreKeeper();
                        manager.printStoreKeeperList();
                        break;

                    //cập nhân thông tin sản phẩm
                    case 3:
                        System.out.print(Resource.INPUT_ID);
                        String id = input.checkString();
                        update(id);
                        break;

                    //tìm kiếm sản phẩm theo nhiều cách    
                    case 4:
                        manager.searchProduct();
                        break;

                    //sắp xếp sản phẩm theo ngày hết hạn và ngày sản xuất    
                    case 5:

                        manager.sortByExpiryDate();
                        manager.printProductList();
                        System.out.println("");
                        manager.sortByDOManufacture();
                        manager.printProductList();
                        System.out.println("");
                        break;
                    case 6:
                        System.out.println(Resource.MENU_BYE);
                }
            }
        }

    }

    private static Product createProduct() {

        String id;

        /**
         * biến để khai báo tên san pham
         */
        String name;

        /**
         * biến để khai báo xuất xứ sản phẩm
         */
        String location;

        /**
         * biến để khai báo giá sản phẩm
         */
        double price;

        /**
         * biến để khai báo ngày sản phẩm hết hạn
         */
        Date expiryDate;

        /**
         * biến để khai báo giá ngày sản xuất của sản phẩm
         */
        Date dateOfManufacture;

        /**
         * biến để khai báo danh mục sản phẩm
         */
        String category;

        /**
         * biến để khai báo thủ kho
         */
        String storeKeeper;

        /**
         * biến để liệukhai báo ngày nhận sản phẩm
         */
        Date receiptDate;

        //nhập id
        System.out.print(Resource.INPUT_ID);
        while (true) {

            id = input.checkString();
            //nếu id mà khác null chứng tỏ chưa có id
            if (manager.checkId(id) == null) {

                break;
                //nếu có id trùng thì sẽ nhập lại 
            } else {
                System.out.println(Resource.OUT_ID);
            }
        }

        //nhập tên 
        System.out.print(Resource.INPUT_NAME);
        name = input.checkString();

        //nhập xuất xứ
        System.out.print(Resource.INPUT_XUATXU);
        location = input.checkString();

        //nhập giá
        System.out.print(Resource.INPUT_GIA);
        price = input.checkDouble();

        //nhập ngày hết han
        System.out.print(Resource.INPUT_HETHAN);
        expiryDate = input.checkDate();

        //nhập ngày sản xuất( ngày sản xuất trước ngày hết hạn)
        System.out.print(Resource.INPUT_SANXUAT);
        while (true) {
            dateOfManufacture = input.checkDate();
            if (manager.date1CompareDate2(dateOfManufacture, expiryDate)) {
                break;
            } else {
                System.out.println(Resource.CHECK_SANXUAT);
            }
        }

        //nhập danh mục
        System.out.print(Resource.INPUT_DANHMUC);
        category = input.checkString();

        //nhập thủ kho
        manager.getListStoreKeepers();
        while (true) {
            manager.printStoreKeeperList();
            System.out.println(Resource.INPUT_THUKHO);
            storeKeeper = input.checkString();
            if (manager.getListStoreKeepers().isEmpty()) {
                break;
            } else { //nếu nhập đúng thủ kho thì break;
                if (manager.checkStoreKeeper(storeKeeper) != null) {
                    break;
                } else {
                    //nếu không thì sẽ dừng lệnh để nhập lại
                    System.out.println(Resource.NOT_FOUNDTK);;

                }
            }
        }

        //nhập ngày nhận( ngày nhận trước ngày hết hạn, sau ngày sản xuất)
        System.out.print(Resource.INPUT_NGAYNHAN);
        while (true) {
            receiptDate = input.checkDate();
            if (manager.date1CompareDate2(receiptDate, expiryDate)
                    && manager.date1CompareDate2(dateOfManufacture, receiptDate)) {
                break;
            } else {
                System.out.println(Resource.CHECK_NHAP);
            }
        }

        Product prouct = new Product(id, name, location, price, expiryDate, dateOfManufacture, category, storeKeeper, receiptDate);
        return prouct;

    }

    /**
     * Phương thức để check id của sản phẩm xem có trùng
     */
    private static void update(String id) {
        if (manager.checkId(id) != null) {
            Product product = updateProduct(id);
            manager.updatePruduct(id, product);
        } else {
            System.out.println(Resource.NOTFOUND_ID);
        }
    }

    /**
     * Phương thức để check cập nhật sản phẩm
     */
    private static Product updateProduct(String id) {

        manager.checkId(id).showProduct();

        System.out.print(Resource.INPUT_NAME);
        String name = input.checkString();

        System.out.print(Resource.INPUT_XUATXU);
        String location = input.checkString();

        System.out.print(Resource.INPUT_GIA);
        double price = input.checkDouble();

        System.out.print(Resource.INPUT_HETHAN);

        Date expiryDate = input.checkDate();

        //nhập ngày sản xuất( ngày sản xuất trước ngày hết hạn)
        Date dateOfManufacture;
        System.out.print(Resource.INPUT_SANXUAT);
        while (true) {
            dateOfManufacture = input.checkDate();
            if (manager.date1CompareDate2(dateOfManufacture, expiryDate) == true) {
                
                break;
            } else {
                System.out.println(Resource.CHECK_SANXUAT);
            }
        }

        System.out.print(Resource.INPUT_DANHMUC);
        String category = input.checkString();

        String storeKeeper;
        while (true) {
            manager.printStoreKeeperList();
            System.out.println(Resource.INPUT_THUKHO);
            storeKeeper = input.checkString();

            if (manager.checkStoreKeeper(storeKeeper) != null) {
                //nếu nhập đúng thủ kho thì break;
                break;
            } else {
                //nếu không thì sẽ dừng lệnh để nhập lại
                System.out.println(Resource.NOT_FOUNDTK);

            }

        }

        Date receiptDate;
        System.out.print(Resource.INPUT_NGAYNHAN);
        //nhập ngày nhận( ngày nhận trước ngày hết hạn, sau ngày sản xuất)
        while (true) {
            receiptDate = input.checkDate();

            if (manager.date1CompareDate2(receiptDate, expiryDate)
                    && manager.date1CompareDate2(dateOfManufacture, receiptDate)) {
                break;
            } else {
                System.out.print(Resource.CHECK_NHAP);
            }
        }

        System.out.println(Resource.SUCESS);
        Product product = new Product(id, name, location, price, expiryDate, dateOfManufacture, category, storeKeeper, receiptDate);
        return product;

    }

}
