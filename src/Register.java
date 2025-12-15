public class Register {

    private ProductCatalog catalog;   // 상품 정보
    private Sale currentSale;         // 판매 중
    private Payment payment;          // 고객이 낸 돈

    public Register(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    // 1. makeNewSale()
    public void makeNewSale() {
        currentSale = new Sale();
        payment = null;
    }

    // 현재 판매가 진행 중인지 확인
    public boolean hasSale() {
        return currentSale != null;
    }

    // 2. enterItem()
    public String enterItem(int itemId, int qty) {
        if (currentSale == null) {
            throw new IllegalStateException("먼저 makeNewSale()을 눌러서 판매를 시작하세요.");
        }

        ProductDescription desc = catalog.getProductDescription(itemId);
        if (desc == null) {
            throw new IllegalArgumentException("존재하지 않는 상품 ID 입니다: " + itemId);
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("수량은 1 이상이어야 합니다.");
        }

        currentSale.makeLineItem(desc, qty);
        return desc.getDescription();
    }

    // 현재까지 합계 금액
    public int getCurrentTotal() {
        if (currentSale == null) return 0;
        return currentSale.getTotal();
    }

    // 3. endSale() : 판매 종료
    public void endSale() {
    }

    // 4. makePayment() 
    public int makePayment(int amount) {
        if (currentSale == null) {
            throw new IllegalStateException("판매가 시작되지 않았습니다.");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("지불 금액은 0 이상이어야 합니다.");
        }

        payment = new Payment(amount);
        int change = amount - currentSale.getTotal();   // 거스름돈
        return change;
    }
}

