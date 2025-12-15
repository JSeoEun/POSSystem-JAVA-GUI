public class SalesLineItem {
    private ProductDescription product;
    private int quantity;

    public SalesLineItem(ProductDescription product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public ProductDescription getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getSubtotal() {
        return product.getPrice() * quantity;
    }
}

