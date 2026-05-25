import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderManager {
    private List<Product> productList = new ArrayList<>();
    private Map<String, Order> orderMap = new HashMap<>();

    public void addProduct(Product product) {
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Lỗi: Giá sản phẩm phải lớn hơn 0đ!");
        }
        productList.add(product);
        System.out.println("Thêm sản phẩm thành công.");
    }

    public void deleteProduct(int id) throws Exception {
        Product toRemove = null;
        for (Product p : productList) {
            if (p.getId() == id) {
                toRemove = p;
                break;
            }
        }
        if (toRemove == null) {
            throw new Exception("Lỗi: Sản phẩm có ID " + id + " không tồn tại để xóa!");
        }
        productList.remove(toRemove);
        System.out.println("Xóa sản phẩm thành công.");
    }

    public void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        System.out.println("--- Danh sách sản phẩm hiện có ---");
        for (Product p : productList) {
            System.out.println(p);
        }
    }

    public Product findProductById(int id) {
        for (Product p : productList) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void createOrder(String orderKey, Order order) {
        if (orderMap.containsKey(orderKey)) {
            System.out.println("Lỗi: Mã đơn hàng này đã tồn tại trên hệ thống!");
            return;
        }
        orderMap.put(orderKey, order);
        System.out.println("Tạo đơn hàng thành công với mã: " + orderKey);
    }

    public void addProductToOrder(String orderKey, int productId) throws Exception {
        if (!orderMap.containsKey(orderKey)) {
            throw new Exception("Lỗi: Mã đơn hàng '" + orderKey + "' không tồn tại!");
        }
        Product product = findProductById(productId);
        if (product == null) {
            throw new Exception("Lỗi: Không tìm thấy sản phẩm có ID " + productId + " để thêm!");
        }
        orderMap.get(orderKey).addProduct(product);
        System.out.println("Đã thêm sản phẩm [" + product.getName() + "] vào đơn hàng [" + orderKey + "].");
    }

    public void displayOrderDetails(String orderKey) throws Exception {
        if (!orderMap.containsKey(orderKey)) {
            throw new Exception("Lỗi: Truy cập đơn hàng thất bại. Không tồn tại đơn hàng '" + orderKey + "'!");
        }
        Order order = orderMap.get(orderKey);
        System.out.println("\n--- THÔNG TIN CHI TIẾT ĐƠN HÀNG: " + orderKey + " ---");
        if (order.getProducts().isEmpty()) {
            System.out.println("Đơn hàng chưa có sản phẩm nào.");
        } else {
            for (Product p : order.getProducts()) {
                System.out.println("  + " + p.getName() + " - " + String.format("%,.0f", p.getPrice()) + "đ");
            }
        }
        System.out.println("=> Tổng số tiền đơn hàng: " + String.format("%,.0f", order.calculateTotal()) + "đ");
    }
}