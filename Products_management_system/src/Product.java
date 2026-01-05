/**
 * Lớp tạo sản phẩm
 * 
 *
 * @version J1.S.P0105  12 Oct 2023
 * @author Son Vu
 */
import java.text.SimpleDateFormat;
import java.util.Date;

public class Product {

    /**
     * biến để khai báo id sản phẩm
     */
    private String id;

    /**
     * biến để khai báo tên san pham
     */
    private String name;

    /**
     * biến để khai báo xuất xứ sản phẩm
     */
    private String location;

    /**
     * biến để khai báo giá sản phẩm
     */
    private double price;

    /**
     * biến để khai báo ngày sản phẩm hết hạn
     */
    private Date expiryDate;

    /**
     * biến để khai báo giá ngày sản xuất của sản phẩm
     */
    private Date dateOfManufacture;

    /**
     * biến để khai báo danh mục sản phẩm
     */
    private String category;

    /**
     * biến để khai báo thủ kho
     */
    private String storeKeeper;

    /**
     * biến để khai báo ngày nhận sản phẩm
     */
    private Date receiptDate;

    public Product() {
    }

    public Product(String id, String name, String location, double price, Date expiryDate, Date dateOfManufacture, String category, String storeKeeper, Date receiptDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.price = price;
        this.expiryDate = expiryDate;
        this.dateOfManufacture = dateOfManufacture;
        this.category = category;
        this.storeKeeper = storeKeeper;
        this.receiptDate = receiptDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Date getDateOfManufacture() {
        return dateOfManufacture;
    }

    public void setDateOfManufacture(Date dateOfManufacture) {
        this.dateOfManufacture = dateOfManufacture;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStoreKeeper() {
        return storeKeeper;
    }

    public void setStoreKeeper(String storeKeeper) {
        this.storeKeeper = storeKeeper;
    }

    public Date getReceiptDate() {
        return receiptDate;
    }

    public void setReceiptDate(Date receiptDate) {
        this.receiptDate = receiptDate;
    }

    /**
     * hàm để in sản phẩm
     */
    public void showProduct() {
        try {
            SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

            String formattedExpiryDate = df.format(expiryDate);
            String formattedDateOfManufacture = df.format(dateOfManufacture);
            String formattedReceiptDate = df.format(receiptDate);

            System.out.printf("|%8s|%10s|%9s|%10f|%10s|%8s|%15s|%10s|%10s|\n",
                    id, name, location, price, formattedExpiryDate, formattedDateOfManufacture,
                    category, storeKeeper, formattedReceiptDate);
        } catch (Exception e) {
        }
    }

}
