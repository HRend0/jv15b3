import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private List<Product> products;

    public Order(int orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>();
    }

    public int getOrderId() { return orderId; }
    public List<Product> getProducts() { return products; }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", số lượng sản phẩm=" + products.size() +
                ", tổng tiền=" + String.format("%,.0f", calculateTotal()) + "đ" +
                '}';
    }
}