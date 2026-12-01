import java.util.*;

public class OnlineStore {

    private final String shopName;
    private final Set<ProductOffer> offers;

    public OnlineStore(String shopName){
        this.shopName = shopName;
        this.offers = new HashSet<>();
    }

    public void addProduct(Product product, double price){
        ProductOffer productOffer = new ProductOffer(product, price);
        offers.add(productOffer);
    }

    public Double getPrice(Product product){
        for (ProductOffer item: offers) {
            if (item.getProduct().equals(product))
                return item.getPrice();
        }
        return null;
    }

    public String getShopName(){
        return this.shopName;
    }

    public Set<ProductOffer> getOffers(){
        return this.offers;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof OnlineStore that)) return false;
        return Objects.equals(shopName, that.shopName);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(shopName);
    }
}
