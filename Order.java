public class Order {
    private int orderId;
    private String customerName;
    private int tableNumber;
    private int itemCount;
    private long orderTime;

public Order( int orderId, String customerName, int tableNumber, int itemCount) {
    this.orderId = orderId;
    this.customerName = customerName;
    this.tableNumber = tableNumber;     // constructora gönderdiğmiz değerler (sağ kısım)
    this.itemCount = itemCount;
    this.orderTime = System.currentTimeMillis();
}

public int getOrderId() {
    return orderId;
}
public String getCustomerName () {
    return customerName;
}
public int getTableNumber() {
    return tableNumber;                      // Getter metodu kullandık gerekli veriler dönderiyor
                                              //  verileri sadece okuyoruz bu kısımda
}
public int getItemCount() {
    return itemCount;
}
public long getOrderTime() {
    return orderTime;
}


}





