public class cart {
    private int cart_id;
    private int user_id;
    private int product_id;
    private int quantity;

    public cart(int user_id, int product_id, int quantity) {
        this.user_id = user_id;
        this.product_id = product_id;
        this.quantity = quantity;
    }

    public cart(int cart_id, int user_id, int product_id, int quantity) {
        this.cart_id = cart_id;
        this.user_id = user_id;
        this.product_id = product_id;
        this.quantity = quantity;
    }

    public int getCart_id() {
        return cart_id;
    }

    public int getUser_ID() {
        return user_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public String toString() {
        return "Cart_id : " + cart_id +
                "| User_ID : " + user_id +
                "| Product_id : " + product_id +
                "| Quantity: " + quantity;
    }
}
