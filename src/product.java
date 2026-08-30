public class product {
    private int product_id;
    private String product_name;
    private int product_price;
    private int quantity;

    public product(String product_name, int product_price, int quantity) {
        this.product_name = product_name;
        this.product_price = product_price;
        this.quantity = quantity;

    }

    public product(int product_id, String product_name, int product_price, int quantity) {
        this.product_id = product_id;
        this.product_name = product_name;
        this.product_price = product_price;
        this.quantity = quantity;
    }

    public int getProductid() {
        return product_id;
    }

    public String getProductname() {
        return product_name;
    }

    public int getProductprice() {
        return product_price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String toString() {
        return "Product_id = " + product_id +
                "| Product_name = " + product_name +
                "| Product_price = " + product_price +
                "| Quantity = " + quantity;
    }

}
