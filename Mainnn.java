import java.util.Scanner;

public class Mainnn {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderManager manager = new OrderManager();

        while (true) {
            System.out.println("\n============== MENU ==============");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn hàng");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.println("==================================");
            System.out.print("Lựa chọn của bạn: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số tương ứng với menu chức năng!");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Nhập ID sản phẩm: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhập tên sản phẩm: ");
                        String name = scanner.nextLine();
                        System.out.print("Nhập giá sản phẩm: ");
                        double price = Double.parseDouble(scanner.nextLine());

                        Product product = new Product(id, name, price);
                        manager.addProduct(product);
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID phải là số nguyên và Giá phải là định dạng số thực!");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Nhập ID sản phẩm cần xóa: ");
                        int deleteId = Integer.parseInt(scanner.nextLine());
                        manager.deleteProduct(deleteId);
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID sản phẩm nhập vào phải là một con số!");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    manager.displayProducts();
                    break;

                case 4:
                    try {
                        System.out.print("Nhập mã định danh chuỗi của đơn hàng (Mã định danh Map, VD: DH01): ");
                        String key = scanner.nextLine().trim();
                        System.out.print("Nhập ID số của đơn hàng (int id): ");
                        int orderId = Integer.parseInt(scanner.nextLine());

                        Order order = new Order(orderId);
                        manager.createOrder(key, order);
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID đơn hàng phải là số nguyên!");
                    }
                    break;

                case 5:
                    try {
                        System.out.print("Nhập mã đơn hàng muốn thêm sản phẩm: ");
                        String keyOrder = scanner.nextLine().trim();
                        System.out.print("Nhập ID sản phẩm muốn thêm: ");
                        int prodId = Integer.parseInt(scanner.nextLine());

                        manager.addProductToOrder(keyOrder, prodId);
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID sản phẩm phải là một số nguyên!");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    try {
                        System.out.print("Nhập mã đơn hàng muốn hiển thị hóa đơn: ");
                        String viewKey = scanner.nextLine().trim();
                        manager.displayOrderDetails(viewKey);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng hệ thống quản lý cửa hàng!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại các số từ (0-6).");
            }
        }
    }
}