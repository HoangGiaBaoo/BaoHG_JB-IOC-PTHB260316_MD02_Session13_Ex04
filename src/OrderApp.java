import java.util.Scanner;

public class OrderApp {
    static OrderManager mgr = new OrderManager();
    static Scanner sc = new Scanner(System.in);
    static int nextId = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("*************** MENU QUẢN LÝ ĐƠN HÀNG ***************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn:\n");
            int choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1 -> {
                    String code = readNonEmpty("Nhập mã đơn hàng:\n");
                    System.out.print("Nhập tên khách hàng:\n");
                    String customer = sc.nextLine().trim();
                    mgr.add(new Order(nextId++, code, customer));
                    System.out.println("Đơn hàng đã được thêm thành công.");
                }
                case 2 -> {
                    mgr.display();
                    System.out.print("Nhập mã đơn hàng cần sửa:\n");
                    String code = sc.nextLine().trim();
                    int idx = mgr.findByCode(code);
                    if (idx == -1) { System.out.println("Không tìm thấy đơn hàng!"); break; }
                    System.out.print("Nhập tên khách hàng mới:\n");
                    String customer = sc.nextLine().trim();
                    Order old = mgr.list.get(idx);
                    mgr.update(idx, new Order(old.id, old.code, customer));
                    System.out.println("Đơn hàng đã được sửa thành công.");
                }
                case 3 -> {
                    mgr.display();
                    System.out.print("Nhập mã đơn hàng cần xóa:\n");
                    String code = sc.nextLine().trim();
                    int idx = mgr.findByCode(code);
                    if (idx == -1) { System.out.println("Không tìm thấy đơn hàng!"); break; }
                    mgr.delete(idx);
                    System.out.println("Đơn hàng đã được xóa thành công.");
                }
                case 4 -> mgr.display();
                case 5 -> { return; }
            }
        }
    }

    static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Vui lòng ko để trống !");
        }
    }
}
