import java.util.ArrayList;

public class OrderManager implements Manage<Order> {
    ArrayList<Order> list = new ArrayList<>();

    public void add(Order item)               { list.add(item); }
    public void update(int index, Order item) { list.set(index, item); }
    public void delete(int index)             { list.remove(index); }
    public void display() {
        for (int i = 0; i < list.size(); i++)
            System.out.println((i+1) + ". Mã đơn hàng: " + list.get(i).code + ", Tên khách hàng: " + list.get(i).customerName);
    }

    public int findByCode(String code) {
        for (int i = 0; i < list.size(); i++)
            if (list.get(i).code.equalsIgnoreCase(code)) return i;
        return -1;
    }
}