import java.util.HashMap;
import java.util.Map;

public class ProductCatalog {
    private Map<Integer, ProductDescription> descriptions;

    public ProductCatalog() {
        descriptions = new HashMap<>();
        loadProdSpecs();
    }

    private void loadProdSpecs() {
        descriptions.put(100, new ProductDescription(100, 100, "새우깡"));
        descriptions.put(200, new ProductDescription(200, 200, "홈런볼"));
        descriptions.put(300, new ProductDescription(300, 300, "콘칲"));
        descriptions.put(400, new ProductDescription(400, 400, "초코파이"));
        descriptions.put(500, new ProductDescription(500, 500, "크림까르보불닭"));
    }

    public ProductDescription getProductDescription(int itemId) {
        return descriptions.get(itemId);
    }
}
