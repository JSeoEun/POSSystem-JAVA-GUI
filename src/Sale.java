import java.util.ArrayList;
import java.util.List;

public class Sale {
    private List<SalesLineItem> lineItems;

    public Sale() {
        lineItems = new ArrayList<>();
    }

    public void makeLineItem(ProductDescription desc, int quantity) {
        SalesLineItem item = new SalesLineItem(desc, quantity);
        lineItems.add(item);
    }

    public int getTotal() {
        int total = 0;
        for (SalesLineItem li : lineItems) {
            total += li.getSubtotal();
        }
        return total;
    }
}
