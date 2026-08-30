import java.time.LocalDate;

public class orders {
    private int order_id;
    private int user_id;
    private int product_id;
    private int quantity;
    private int total_price;
    private LocalDate order_date;

    public orders(int user_id, int product_id, int quantity, int total_price, LocalDate order_date) {
        this.user_id = user_id;
        this.product_id = product_id;
        this.quantity = quantity;
        this.total_price = total_price;
        this.order_date = order_date;
    }

    public orders(int order_id, int user_id, int product_id, int quantity, int total_price, LocalDate order_date) {
        this.order_date = order_date;
        this.user_id = user_id;
        this.product_id = product_id;
        this.quantity = quantity;
        this.total_price = total_price;
        this.order_date = order_date;
    }

    public int getorder_id() {
        return order_id;
    }

    public int getUser_ID() {
        return user_id;
    }

    public int getProductID() {
        return product_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getTotal_price() {
        return total_price;
    }

    public LocalDate getOrder_date() {
        return order_date;
    }

    public String toString() {
        return "Order_ID: " + order_id +
                "| User_ID: " + user_id +
                "| Product_id: " + product_id +
                "| Quantity: " + quantity +
                "| Total_Price: " + total_price +
                "| Order_Date: " + order_date;
    }
}
