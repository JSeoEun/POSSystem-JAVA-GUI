public class Store {
    private Register register;
    private ProductCatalog productCatalog;

    public Store() {
        productCatalog = new ProductCatalog();
        register = new Register(productCatalog);
    }

    public Register getRegister() {
        return register;
    }
}
