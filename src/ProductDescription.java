public class ProductDescription {
    private int itemId;
    private int price;
    private String description;

    public ProductDescription(int itemId, int price, String description) {
        this.itemId = itemId;
        this.price = price;
        this.description = description;
    }

    public int getItemId() {
        return itemId;
    }

    public int getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }
}
